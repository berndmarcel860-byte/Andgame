# Andgame

Andgame is a polished Android word-puzzle game concept designed for broad all-age appeal.

## Features
- 5-level progression with increasing difficulty
- Coin economy for rewards and hint spending
- Hint system that reveals letters in exchange for coins
- Rewarded ad flow for bonus coins (Google Mobile Ads test IDs included)
- Modern Jetpack Compose UI with production-ready structure

## UI Preview
![Andgame UI Preview](docs/ui-screenshot.svg)

## Build
```bash
./gradlew test
```

To publish on Google Play, replace the AdMob IDs in `app/src/main/res/values/strings.xml` with your own production IDs and complete signing/release setup.
