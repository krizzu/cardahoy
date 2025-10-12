import App from "./App";

export function meta() {
  return [
    { title: "Cardahoy – Digital Card Wallet & Organizer" },
    {
      content:
        "Cardahoy helps you scan, store, and organize your loyalty, membership, and barcode cards in one beautifully designed digital wallet.",
    },
    {
      name: "keywords",
      content:
        "android card, ios card, ios app, android app, card wallet, digital wallet, loyalty cards, membership cards, barcode scanner, cards, barcode, QR code, QR code organizer",
    },
    { property: "og:title", content: "Cardahoy – Your Digital Card Wallet" },
    {
      property: "og:description",
      content:
        "Easily scan, store, and organize your loyalty and membership cards with Cardahoy.",
    },
    { property: "og:type", content: "website" },
    { property: "og:url", content: "https://cardahoy.kborowy.com" },
    { property: "og:image", content: "https://cardahoy.kborowy.com/assets/og-preview.png" },
    { name: "twitter:card", content: "summary_large_image" },
    { name: "twitter:title", content: "Cardahoy – Digital Card Wallet" },
    {
      name: "twitter:description",
      content: "Manage all your cards in one simple, beautifully designed app.",
    },
  ];
}

export default App;
