import AVFoundation
import ComposeApp
import SwiftUI
import Vision

private struct CameraViewUI: UIViewControllerRepresentable {
    private let session: AVCaptureSession

    init(session: AVCaptureSession) {
        self.session = session
    }

    func makeUIViewController(context: Context) -> UIViewController {
        let viewController = UIViewController()

        let previewLayer = AVCaptureVideoPreviewLayer(session: session)
        previewLayer.frame = viewController.view.bounds
        previewLayer.videoGravity = .resizeAspectFill
        viewController.view.layer.addSublayer(previewLayer)

        CameraSession.queue.async {
            self.session.startRunning()
            print("Session running: \(self.session.isRunning)")
        }

        return viewController
    }

    func updateUIViewController(_ uiViewController: UIViewController, context: Context) {
        if let layer = uiViewController.view.layer.sublayers?.first as? AVCaptureVideoPreviewLayer {
            layer.frame = uiViewController.view.bounds
        }
    }
}

struct CameraView: View {
    @State private var session: CameraSession

    init(onBarcodeDetected: @escaping (SharedBarcode) -> Void, onError: @escaping (String) -> Void) {
        self.session = CameraSession.createSession(onBarcodeDetected: onBarcodeDetected, onError: onError)
    }

    var body: some View {
        Group {
            if let session = session.avSession {
                CameraViewUI(session: session)
            } else {
                ZStack {
                    Color.black
                    Text("No camera session")
                        .foregroundStyle(.white)
                }
            }
        }
        .onDisappear {
            session.avSession?.stopRunning()
        }
    }
}
