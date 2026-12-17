# Inventory App

An Android inventory management app built with Kotlin and Jetpack Compose. It lets users keep a simple, locally stored list of inventory items, including each item's name, price, and quantity.

## Team Members

- **Gaurav Nitin Chaudhari**
- **Sai Varnika PullaReddy**

## Project Description

Inventory App is a lightweight mobile tool for recording and maintaining inventory from an Android device. Users can view their items, add new ones, inspect item details, update item information, and remove items. Room stores the inventory on the device so the data remains available after the app is closed.

## Problem the App Solves

Tracking items with handwritten notes or an unstructured list can make it difficult to find current quantities and prices or keep records up to date. This app provides one organized place to maintain those basic inventory details.

## Main Features

- Display the inventory list and an empty state when there are no items.
- Add items with a name, price, and quantity.
- View an item's details.
- Update existing item information.
- Delete items.
- Persist inventory locally with Room Database.
- Navigate between the home, add-item, item-details, and edit-item screens.
- Use ViewModels and Kotlin Flow to manage and observe application state.

## Technologies Used

- Kotlin
- Android SDK (compile/target SDK 35; minimum SDK 24)
- Jetpack Compose and Material 3
- Navigation Compose
- Room Database
- AndroidX ViewModel and Lifecycle
- Kotlin Flow
- Gradle Kotlin DSL and KSP

## Architecture Overview

The project separates the Compose UI from inventory storage and app logic:

- **UI layer:** Compose screens in `ui/home` and `ui/item` render the home list, item entry, details, and edit flows.
- **State and navigation:** Screen ViewModels expose UI state and handle user actions. `InventoryNavGraph` defines destinations and navigation between screens.
- **Data layer:** `ItemsRepository` provides the inventory access contract; `OfflineItemsRepository` implements it using Room. `ItemDao`, `Item`, and `InventoryDatabase` define database access, the item entity, and the local database.
- **Dependency setup:** `AppDataContainer` creates the repository and database dependencies used by the app.

## Screenshots

| Home | Add Item | Edit Item |
| --- | --- | --- |
| ![Home screen](screenshots/home.png) | ![Add item screen](screenshots/add.png) | ![Edit item screen](screenshots/edit.png) |

The app also includes an item-details screen. Add a capture of that screen as `screenshots/details.png` to include screenshots of every major screen; that image is not present in the repository yet.

## Installation and Run Instructions

1. Install Android Studio with Android SDK 35 and a Java 17 compatible JDK.
2. Clone this repository and open the project folder in Android Studio.
3. Allow Android Studio to sync the Gradle project and download dependencies.
4. Choose an Android device or emulator running Android 7.0 (API 24) or later.
5. Select the `app` run configuration and click **Run**.

Alternatively, from the project root, build the debug APK with `gradlew.bat assembleDebug` on Windows or `./gradlew assembleDebug` on macOS/Linux. The APK is generated under `app/build/outputs/apk/debug/`.

## Team Member Contributions

- **Gaurav Nitin Chaudhari:** Android app structure and navigation; inventory home and item details experience; Room database and repository integration.
- **Sai Varnika PullaReddy:** Add and edit item experiences; ViewModel-backed UI state and input handling; visual consistency, screenshots, and project documentation.

Both team members contributed to reviewing and integrating the final application.

## Project Progress Report

- [Word report](PROJECT_REPORT.docx)
- [Markdown report](PROJECT_REPORT.md)
