# Ambassadors Resources Ltd.

- `website/`: React website (Vite)
- `mobile/`: Android app (Kotlin, Jetpack Compose)

## Run the website

```
cd website
npm install
npm run dev
```

## Before going live

Check the business email in `website/src/config.js`.
Enquiries open in the visitor's email app with the message filled in. There is no
server or database, so nothing is stored by the website.

## Deploy (Vercel, Netlify or Cloudflare Pages)

| Setting | Value |
| --- | --- |
| Root directory | `website` |
| Build command | `npm run build` |
| Output directory | `dist` |

## Android app

Open the `mobile` folder in Android Studio and press Run. The words, company
email and list of work areas are in `Content.kt`.

- Test: `gradlew testDebugUnitTest`
- Test build for a phone: `gradlew assembleDebug`
- Google Play build: in Android Studio, Build > Generate Signed App Bundle
