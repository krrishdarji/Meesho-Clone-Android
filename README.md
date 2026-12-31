# Meesho Clone for Android

An independent shopping app prototype built with Kotlin and Jetpack Compose. It explores how to connect a product catalog, customer accounts and shopping lists to Firebase. This project is unaffiliated with Meesho.

## Features

- Sign up and sign in with Firebase Authentication.
- Browse categories and open product details.
- Add products to a personal wishlist or cart backed by Cloud Firestore.
- Explore the checkout screens and order confirmation dialog with sample data.

## Architecture

The Compose screens observe StateFlow in ShoppingAppViewModel. Domain use cases call a repository interface implemented by the Firebase data layer. Hilt provides dependencies.

## Local setup

1. Open this folder in Android Studio with JDK 17 and Android SDK 35.
2. Register an Android app with package name `com.example.shopping` in a Firebase test project. Place its configuration in `app/google-services.json`.
3. Enable email/password authentication and set up Firestore with access rules for the test project. Use the models in `app/src/main/java/com/example/shopping/domain/models` and the collection names in RepoImpl to populate sample products and categories.
4. For the optional Razorpay demo, set `RAZORPAY_TEST_KEY_ID` in your user-level `~/.gradle/gradle.properties`. Keep payment secrets off the device.
5. Sync Gradle and run on an Android 10 or newer device. To build from the command line, use `./gradlew assembleDebug`.

## Demo limitations

The cart checkout button is unfinished. The payment example uses a fixed sample amount and order ID. The confirmation dialog does not persist orders or verify payments. Use test accounts only. Firebase configuration, database contents and server-side security rules are not included.
