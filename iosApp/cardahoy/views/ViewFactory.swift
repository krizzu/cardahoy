import ComposeApp
import SwiftUI
import UIKit

class NativeViewFactoryProvider: NativeViewFactory {
    static var shared = NativeViewFactoryProvider()

    func createCameraView(onBarcodeDetected: @escaping (SharedBarcode) -> Void, onError: @escaping (String) -> Void) -> UIViewController {
        UIHostingController(rootView: CameraView(onBarcodeDetected: onBarcodeDetected, onError: onError))
    }
}
