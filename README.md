# Android WebView App – Java Android Studio Project

A feature-rich **Android WebView application built with Java and Android Studio**. This project demonstrates how to integrate a website into a native Android application with additional features such as splash screen, pull-to-refresh, file upload, file download, fullscreen video playback, external app handling, and offline support.

Designed as a reusable **Android WebView source code project**, it can be customized to load your own website and serve as a starting point for Android application development.

![Android](https://img.shields.io/badge/Platform-Android-3DDC84?logo=android&logoColor=white)
![Java](https://img.shields.io/badge/Language-Java-orange?logo=openjdk&logoColor=white)
![Android Studio](https://img.shields.io/badge/IDE-Android%20Studio-3DDC84?logo=androidstudio&logoColor=white)
![Min SDK](https://img.shields.io/badge/Min%20SDK-21-blue)
![Target SDK](https://img.shields.io/badge/Target%20SDK-33-blue)
![Gradle](https://img.shields.io/badge/Gradle-7.5-02303A?logo=gradle&logoColor=white)

---

## Overview

This project is a Java-based Android application that uses Android WebView to display web content inside a native mobile application.

Instead of developing every screen separately with native Android UI components, developers can integrate an existing responsive website and extend it with Android functionality.

The project includes a structured Java codebase with separate components for WebView navigation, Chrome client handling, downloads, network monitoring, and application controls.

**Project Highlights:**

- Native Android application development using Java.
- Android WebView integration and customization.
- WebView navigation and browser event handling.
- File upload and download management.
- Fullscreen HTML5 video support.
- Network connectivity monitoring.
- Offline screen and offline game integration.
- Android UI resources, themes, and splash screen.

## Key Features

| Feature | Description |
|---|---|
| Android WebView | Loads website content inside a native Android application. |
| Splash Screen | Displays a branded startup screen. |
| Pull to Refresh | Reloads the current webpage using swipe gestures. |
| Lottie Animation | Displays loading animations during webpage loading. |
| Back Navigation | Supports WebView history and double-press exit handling. |
| External App Integration | Handles phone, email, WhatsApp, and external links. |
| Fullscreen Video | Supports fullscreen HTML5 video playback. |
| File Upload | Supports website file inputs and media selection. |
| File Download | Handles downloads using Android DownloadManager. |
| Offline Support | Displays an offline screen when network connectivity is unavailable. |
| Offline Game | Includes a T-Rex game for offline interaction. |
| Network Detection | Monitors internet connectivity changes. |
| Error Handling | Handles webpage loading errors. |
| Cookie Management | Supports cookies and third-party cookie configuration. |
| DOM Storage | Supports website local storage and related functionality. |
| Dark Mode | Includes light and night theme resources. |
| Adaptive Icons | Includes Android launcher icon resources. |

## Technology Stack

| Technology | Version / Details |
|---|---|
| Programming Language | Java 8 |
| Development Environment | Android Studio |
| Build System | Gradle 7.5 |
| Android Gradle Plugin | 7.4.2 |
| Minimum SDK | API 21 (Android 5.0) |
| Compile SDK | API 33 |
| Target SDK | API 33 |
| Package Name | `com.weekmotion.webview_pro` |
| AndroidX AppCompat | 1.6.1 |
| Material Components | 1.8.0 |
| ConstraintLayout | 2.1.4 |
| SwipeRefreshLayout | 1.1.0 |
| Lottie | 3.4.0 |
| Offline Game | T-Rex Android Library |

## Getting Started

### Prerequisites

Install the following tools before opening the project:

- Android Studio
- JDK 17
- Android SDK Platform 33
- Android emulator or physical Android device
- Internet connection for Gradle dependency synchronization

### 1. Clone the Repository

```bash
git clone https://github.com/shajibsikder/java-webview-app.git
```

### 2. Open the Project

Open Android Studio, choose **Open**, and select the cloned project folder. If Android Studio asks, choose **Trust Project**.

### 3. Sync the Project

Wait for Gradle sync to finish. The first sync needs an internet connection to download the dependencies. If Android Studio offers to upgrade the Android Gradle Plugin, finish the first sync and build before accepting any upgrade.

### 4. Build the Project

From the **Build** menu, choose **Make Project**. Fix any error shown in the Build window before running the app.

### 5. Run the App

Connect an Android phone with USB debugging enabled, or start an emulator. Then press the green **Run** button in Android Studio. The app opens `https://tech.weekmotion.com/` by default.

## Customization

### Change the Website URL

In Android Studio, use **Edit > Find > Find in Files** and search for:

```text
https://tech.weekmotion.com/
```

Replace that address with your own website address, then sync and run the project again.

### Change the App Name and Icon

- App name: edit the `app_name` value in `app/src/main/res/values/strings.xml`.
- App icon: replace the launcher icon resources under `app/src/main/res/mipmap-*`, or use **File > New > Image Asset** in Android Studio.

### Change the Package Name

The current package name is `com.weekmotion.webview_pro`. To use your own package name, update `namespace` and `applicationId` in `app/build.gradle`, then rename the Java package folders to match. Use Android Studio's refactor tools so every reference is updated together.

## Project Structure

```text
java-webview-app/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/weekmotion/webview_pro/   # Java source code
│   │   │   ├── res/                               # Layouts, themes, icons, strings
│   │   │   └── AndroidManifest.xml                # App manifest and permissions
│   │   ├── test/                                  # Unit tests
│   │   └── androidTest/                           # Instrumented tests
│   ├── build.gradle                               # App-level Gradle configuration
│   └── proguard-rules.pro                         # Release build rules
├── gradle/wrapper/                                # Gradle wrapper
├── build.gradle                                   # Project-level Gradle configuration
├── settings.gradle                                # Project settings
├── gradle.properties                              # Gradle properties
├── gradlew                                        # Gradle wrapper script (Linux/macOS)
├── gradlew.bat                                    # Gradle wrapper script (Windows)
└── README.md                                      # Project documentation
```

## Permissions

The app declares the permissions it needs in `AndroidManifest.xml`, including internet access and network-state access for loading web content and detecting connectivity. File upload and camera features ask for the related runtime permissions when they are used.

## Notes

- This project targets API 33. Before publishing to Google Play, update the compile and target SDK to the version Google Play currently requires and test the app again.
- Review the WebView settings, external-link handling, and file-upload flow for your own website before releasing the app to users.

## Developer

- **Developer:** Md. Shajib Sikder
- **Company:** Weekmotion tech
- **Website:** [weekmotion.com](https://weekmotion.com)
- **WhatsApp:** +8801732763317

## Keywords

Android WebView, Java Android app, Android Studio project, WebView source code, website to Android app, splash screen, pull to refresh, fullscreen video, file upload, file download, offline support.
