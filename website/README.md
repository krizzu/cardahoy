# Cardahoy website


## Development

### Typegen

Generate types for your Cloudflare bindings in `wrangler.json`:

```sh
yarn typegen
```

### Building for Production

Create a production build:

```bash
yarn build
```

### Previewing the Production Build

Preview the production build locally:

```bash
yarn preview
```

### Deployment

Build the app:

```sh
yarn build
```

And deploy it:

```sh
yarn deploy
```

To deploy a preview URL:

```sh
npx wrangler versions upload
```

You can then promote a version to production after verification or roll it out progressively.

```sh
npx wrangler versions deploy
```
