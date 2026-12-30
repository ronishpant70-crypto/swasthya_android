# Swasthya Android

Swasthya is a Kotlin and Jetpack Compose Android companion to the BMI and weight management proposal. This first version focuses on the BMI calculator and a simple daily calorie tracker.

## Features

- Adult BMI estimate, category, and healthy weight range
- Daily calorie goal, meal entries, remaining calories, and locally saved daily log
- Sign-in, registration, and sign-out backed by a local account repository
- Input validation and a reminder that estimates are not medical advice

## Source layout

App source lives under `app/src/main/java/com/example/swasthya`:

- `model` contains account, BMI result, and calorie log models
- `repository` contains repository contracts and local implementations
- `viewmodel` holds authentication, BMI, and calorie screen state
- `view` contains separate login, registration, dashboard, home, BMI, and calorie screens
- `ui/theme` defines the Swasthya colors, typography, and Material theme
- `utils` contains reusable input validation

The account flow is a local prototype and does not sync with a remote service.

## Open in Android Studio

Open this folder as an existing Android Studio project and let Gradle sync. The app uses Android SDK 35, Kotlin, and Jetpack Compose.
