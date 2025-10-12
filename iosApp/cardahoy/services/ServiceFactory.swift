import ComposeApp
import UIKit

class NativeServiceFactoryProvider: NativeServiceFactory {
    static var shared = NativeServiceFactoryProvider()
    
    func createImagePicker(vc: UIViewController) -> any ImagePickerIos {
        ImagePicker(viewController: vc)
    }
}



