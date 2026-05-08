# Andgame

Andgame is now a **graphics-forward hypercasual Android game** built with Jetpack Compose.

## Game Concept: Neon Lane Rush
A fast one-tap reflex game where players must tap the glowing lane before missing too many times.

## Features
- Hypercasual lane-tap gameplay with instant feedback
- Neon-styled UI and animated target pulse for stronger visuals
- Progressive level scaling based on score
- Coin rewards tied to performance and combo streaks
- Revive boost mechanic (spend coins to restore hearts)
- Rewarded ad flow for bonus coins (Google Mobile Ads test IDs included)
- Endless replay loop with best-score tracking

## UI Preview
![Andgame Hypercasual UI](docs/ui-screenshot.svg)

## Build
```bash
./gradlew testDebugUnitTest
```

To publish on Google Play, replace AdMob IDs in `app/src/main/res/values/strings.xml` and complete your app signing + release pipeline.
