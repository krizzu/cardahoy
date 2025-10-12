import ComposeApp
import SwiftUI

@main
struct cardahoyApp: App {
    @UIApplicationDelegateAdaptor(AppDelegate.self) var appDelegate

    var body: some Scene {
        WindowGroup {
            MainComposeView()
        }
    }
}
