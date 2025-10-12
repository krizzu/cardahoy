import ComposeApp
import PhotosUI

class ImagePicker: ImagePickerIos, PHPickerViewControllerDelegate {
    private let vc: UIViewController
    private var onImagePick: ((URL?) -> Void)? = nil
    
    init(viewController: UIViewController) {
        self.vc = viewController
    }
  
    func pickImage(onImageSelected: @escaping (URL?) -> Void) {
        var config = PHPickerConfiguration()
        config.filter = .images
        config.selectionLimit = 1
        config.filter = PHPickerFilter.images
        config.preferredAssetRepresentationMode = .current
        
        let picker = PHPickerViewController(configuration: config)
        picker.delegate = self
        self.onImagePick = onImageSelected
        self.vc.present(picker, animated: true)
    }
    
    func picker(_ picker: PHPickerViewController, didFinishPicking results: [PHPickerResult]) {
        
        func close(_ result: URL?) {
            DispatchQueue.main.sync {
                picker.dismiss(animated: true)
            }
            self.onImagePick?(result)
            self.onImagePick = nil
        }
        
        guard let image = results.first else {
            print("nothing selected")
            close(nil)
            return
        }
        
        image.itemProvider.loadFileRepresentation(forTypeIdentifier: UTType.image.identifier) { url, error in
            if error != nil {
                print("error while selecting an image: \(String(describing: error?.localizedDescription))")
                close(nil)
                return
            }
            
            guard let fileUrl = url else {
                print("No url found")
                close(nil)
                return
            }
            
            guard let tempFile = fileUrl.createTempFile() else {
                print("cannot create temp file")
                close(nil)
                return
            }
            
            print("selected image saved")
            close(tempFile)
        }
    }
}

extension URL {
    func createTempFile() -> URL? {
        let destination = URL.temporaryDirectory
            .appending(path: NSUUID().uuidString)
        
        do {
            print("creating temp file")
            try FileManager.default.createDirectory(at: destination, withIntermediateDirectories: true)
            let data = try Data(contentsOf: self)
            let file = destination.appending(path: self.lastPathComponent)
            try data.write(to: file, options: .atomic)
            return file
        } catch {
            print("could not write \(error.localizedDescription)")
            return nil
        }
        
    }
}
