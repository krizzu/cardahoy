import AVFoundation
import ComposeApp

class CameraSession {
    static let queue = DispatchQueue(label: "camera-session")
    private let frameProcessor: FrameProcessor
    var avSession: AVCaptureSession?

    init(_ processor: FrameProcessor) {
        self.frameProcessor = processor
    }

    static func createSession(onBarcodeDetected: @escaping (SharedBarcode) -> Void, onError: @escaping (String) -> Void) -> CameraSession {
        let captureSession = AVCaptureSession()
        captureSession.beginConfiguration()
        captureSession.sessionPreset = .photo

        func callError(_ error: String) {
            // this needs to be on main thread for Compose
            DispatchQueue.main.async {
                onError(error)
            }
        }

        func callSuccess(_ barcode: SharedBarcode) {
            // this needs to be on main thread for Compose
            DispatchQueue.main.async {
                onBarcodeDetected(barcode)
            }
        }

        let onCapture: (SharedBarcode) -> Void = { barcode in
            captureSession.stopRunning()
            callSuccess(barcode)
        }
        let processor = FrameProcessor(onDetect: onCapture)
        let cameraSession = CameraSession(processor)

        guard let videoDevice = AVCaptureDevice.default(for: .video) else {
            print("No default video device")
            callError("No default video device")
            return cameraSession
        }
        guard let videoInput = try? AVCaptureDeviceInput(device: videoDevice) else {
            print("No video input found")
            callError("No video input found")
            return cameraSession
        }

        if captureSession.canAddInput(videoInput) {
            captureSession.addInput(videoInput)
        } else {
            print("cannot add video input")
            callError("cannot add video input")
            return cameraSession
        }

        let videoOutput = AVCaptureVideoDataOutput()
        if captureSession.canAddOutput(videoOutput) {
            videoOutput.setSampleBufferDelegate(cameraSession.frameProcessor, queue: CameraSession.queue)
            videoOutput.alwaysDiscardsLateVideoFrames = true
            videoOutput.videoSettings = [kCVPixelBufferPixelFormatTypeKey as String: Int(kCVPixelFormatType_32BGRA)]
            captureSession.addOutput(videoOutput)
        } else {
            print("cannot add video output")
            callError("cannot add video output")
            return cameraSession
        }

        print("session created")
        captureSession.commitConfiguration()
        cameraSession.avSession = captureSession
        return cameraSession
    }
}
