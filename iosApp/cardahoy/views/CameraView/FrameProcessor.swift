import AVFoundation
import ComposeApp
import CoreImage
import Vision

class FrameProcessor: NSObject, AVCaptureVideoDataOutputSampleBufferDelegate {
    static let queue = DispatchQueue(label: "frame-processor")
    private var frame = 0
    private let detectionPerFrame = 30
    private let onBarcodeDetected: (SharedBarcode) -> Void

    init(onDetect: @escaping (SharedBarcode) -> Void) {
        self.onBarcodeDetected = onDetect
    }

    func captureOutput(_ output: AVCaptureOutput, didDrop sampleBuffer: CMSampleBuffer, from connection: AVCaptureConnection) {
        print("dropped sample buffer, frame \(frame)")
    }

    func captureOutput(_ output: AVCaptureOutput, didOutput sampleBuffer: CMSampleBuffer, from connection: AVCaptureConnection) {
        frame += 1
        if frame % detectionPerFrame != 0 {
            return
        }
        guard let pixelBuffer = CMSampleBufferGetImageBuffer(sampleBuffer) else {
            return
        }

        let request = VNDetectBarcodesRequest()
        request.symbologies = [
            .code128,
            .code39,
            .ean13,
            .qr,
            .pdf417
        ]

        let ciImage = CIImage(cvPixelBuffer: pixelBuffer)
        let context = CIContext()
        if let cgImage = context.createCGImage(ciImage, from: ciImage.extent) {
            print("created cg image")
            let handler = VNImageRequestHandler(cgImage: cgImage, orientation: .up, options: [:])

            FrameProcessor.queue.async {
                do {
                    print("performing detection")
                    try handler.perform([request])
                    guard let result = request.results else {
                        print("No barcodes detected")
                        return
                    }
                    if result.isEmpty {
                        print("Found nothing!")
                    } else {
                        for detected in result {
                            if let barcode = detected.toBarcode() {
                                print("found barcode \(barcode)")
                                self.onBarcodeDetected(barcode)
                            } else {
                                print("detected barcode, but could not map it")
                            }
                        }
                    }

                } catch {
                    print("Could not detect due to \(error)")
                }
            }
        }
    }
}

private extension VNBarcodeObservation {
    func toBarcode() -> SharedBarcode? {
        guard let value = payloadStringValue else {
            return nil
        }
        guard let type = symbology.toBarcodeType(barcodeValue: value) else {
            return nil
        }
        
        let barcodeDisplayValue = value
        var barcodeValue = value
        
        // special case for upc - we need to keep the value without leading 0
        // because qrrose (drawing library) adds an extra "0" to the front of it
        // https://github.com/alexzhirkevich/qrose/blob/main/qrose-oned/src/commonMain/kotlin/io/github/alexzhirkevich/qrose/oned/CodeUPCAEncoder.kt#L4
        if type == SharedBarcodeType.upcA && value.hasPrefix("0") {
            barcodeValue = String(value[value.index(value.startIndex, offsetBy: 1)...])
        }

        return SharedBarcode(type: type, value: barcodeValue, displayValue: barcodeDisplayValue)
    }
}

private extension VNBarcodeSymbology {
    func toBarcodeType(barcodeValue value: String) -> SharedBarcodeType? {
        switch self {
        case .code128:
            return .code128
        case .code39:
            return .code39
        case .qr:
            return .qrCode
        case .ean13:
            /**
             According to the documentation, "UPC-A is a formal subset of EAN-13. A decoded UPC-A barcode is output as AVMetadataObjectTypeEAN13Code with a leading zero in the stringValue."
             https://developer.apple.com/library/archive/technotes/tn2325/_index.html#//apple_ref/doc/uid/DTS40013824-CH1-IS_UPC_A_SUPPORTED_
             So that means, if prefix is "0", then it is UPC-A
             */
            if (value.hasPrefix("0")) {
                return .upcA
            } else {
                return .ean13
            }
        default:
            return nil
        }
    }
}
