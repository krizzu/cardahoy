import { BadgeCheckIcon } from "lucide-react";
import IosAppStore from "../../../../assets/app-store.png";
import GoogleAppStore from "../../../../assets/google-play.png";
import AppShot from "./assets/app.png";

const IosAppStoreLink = "https://apps.apple.com/app/apple-store/id6749782043?pt=128052262&ct=cardahoy-website&mt=8";
const GooglePlayLink = "https://play.google.com/store/apps/details?id=com.kborowy.cardahoy?utm_source=cardahoy-website";

function App() {
  return (
    <div className="flex flex-1 justify-center items-center p-4 md:px-8 pb-12">
      <div className="container justify-center md:pt-32 md:h-[calc(100vh-100px)] w-full">
        <div className="size-full grid grid-cols-1 gap-y-8 md:gap-y-0 md:grid-cols-2">
          <div className="flex flex-1 flex-col order-2 md:order-1 gap-8 justify-center">
            <div className="flex flex-col gap-4">
              <h2 className="font-bold md:5xl text-4xl">Cardahoy</h2>
              <h3 className="md:text-3xl text-2xl">
                Keep loyalty & membership cards in one place
              </h3>
              <div className="md:max-w-3/4">
                <p className="text-gray-500">
                  The app that keeps all your loyalty, membership, and barcode
                  cards organized in one beautifully simple interface.
                </p>
              </div>
            </div>

            <div className="flex flex-col gap-2">
              {[
                {
                  main: "Quick & Easy Setup",
                  body: "Scan a barcode or select a photos to add cards instantly.",
                },
                {
                  main: "Customizable Cards",
                  body: "Change colors, icons, and names for easy recognition.",
                },
                {
                  main: "Smart Organization",
                  body: "Group cards into collections and mark favorites for fast access.",
                },
              ].map((el) => (
                <div
                  key={el.main}
                  className="flex flex-row gap-x-2 items-start"
                >
                  <BadgeCheckIcon className="size-5" />
                  <div>
                    <p className="text-sm font-bold">{el.main}</p>
                    <p className="text-sm before:">{el.body}</p>
                  </div>
                </div>
              ))}
            </div>
            <div className="flex flex-row gap-x-4 justify-center">
              <a href={IosAppStoreLink} target="_blank">
                <img
                  src={IosAppStore}
                  alt="ios-app-store-icon"
                  className="w-40"
                />
              </a>
              <a href={GooglePlayLink} target="_blank">
                <img
                  src={GoogleAppStore}
                  alt="google-play-store-icon"
                  className="w-40"
                />
              </a>
            </div>
          </div>

          <div className="flex flex-1 order-1 md:order-2 justify-center items-center">
            <img
              src={AppShot}
              className="object-contain md:max-w-3/4 max-w-1/2"
              alt="app-screenshots"
            />
          </div>
        </div>
      </div>
    </div>
  );
}

export default App;
