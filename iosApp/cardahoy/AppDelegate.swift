import ComposeApp
import Firebase
import UIKit

class AppDelegate: NSObject, UIApplicationDelegate {
    func application(_ application: UIApplication, didFinishLaunchingWithOptions launchOptions: [UIApplication.LaunchOptionsKey: Any]? = nil) -> Bool {
        #if !DEBUG
            MainViewControllerKt.doInitCrashlytics()
        #endif

        KoinKt.doInitKoin(config: { koin in
            NativeViewFactoryKt.provideNativeViewFactory(koin: koin, factory: NativeViewFactoryProvider.shared)
            NativeServiceFactoryKt.provideNativeServiceFactory(koin: koin, service: NativeServiceFactoryProvider.shared)
        })
        FirebaseApp.configure()
        return true
    }
}
