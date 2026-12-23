# Android WebView App — Website to Android App Source Code

![Android](https://img.shields.io/badge/Android-WebView-3DDC84?logo=android&logoColor=white)
![Java](https://img.shields.io/badge/Java-8-orange?logo=openjdk&logoColor=white)
![Android Studio](https://img.shields.io/badge/Android%20Studio-Project-3DDC84?logo=androidstudio&logoColor=white)
![Min SDK](https://img.shields.io/badge/Min%20SDK-21-blue)
![Target SDK](https://img.shields.io/badge/Target%20SDK-33-blue)

A native Android WebView application written in **Java** that converts a website into an Android app. The current build opens [Weekmotion Tech](https://tech.weekmotion.com/) and includes a splash screen, pull-to-refresh, loading animation, fullscreen video support, file upload, file download, external-link handling, and an offline page with a small game.

This repository is useful for learning Android WebView development, building a website-to-app project in Android Studio, and understanding how common WebView features are connected in a real project structure.

> **Project status:** Learning and portfolio project. The code is based on an older Android target (SDK 33), so review the security and production checklist below before publishing it to Google Play.

## Live Website

- Website: [https://tech.weekmotion.com/](https://tech.weekmotion.com/)
- Company: **Weekmotion tech**
- Main website: [https://weekmotion.com/](https://weekmotion.com/)

## Features

| Feature | Description |
| --- | --- |
| Splash screen | Branded opening screen with logo, app name, and animation |
| Website in Android app | Loads a configurable website inside a full-screen WebView |
| Pull to refresh | Reloads the current page with a swipe-down gesture |
| Loading animation | Lottie animation while the page is loading |
| Back navigation | Uses WebView history first, then double-press to exit |
| External links | Opens phone, email, WhatsApp, and other app links outside the WebView |
| Fullscreen video | Supports HTML5 fullscreen video playback |
| File upload | Lets websites request images, videos, camera capture, or files |
| File download | Confirms downloads and saves files through Android DownloadManager |
| Offline handling | Shows an offline screen and a T-Rex game when the network is unavailable |
| Error handling | Displays WebView loading errors instead of leaving a blank page |
| Cookies and storage | Supports cookies, third-party cookies, DOM storage, and form data |
| Day and night themes | Includes light and dark Android theme resources |
| Adaptive launcher icon | Includes launcher icons for common Android screen densities |

## Technology Stack

- **Language:** Java 8
- **IDE:** Android Studio
- **Build system:** Gradle 7.5
- **Android Gradle Plugin:** 7.4.2
- **Minimum SDK:** 21 (Android 5.0)
- **Compile SDK:** 33
- **Target SDK:** 33
- **Package name:** `com.weekmotion.webview_pro`
- **AndroidX AppCompat:** 1.6.1
- **Material Components:** 1.8.0
- **ConstraintLayout:** 2.1.4
- **SwipeRefreshLayout:** 1.1.0
- **Lottie:** 3.4.0
- **Offline game:** T-Rex Android library

## Requirements

Before opening the project, install:

1. Android Studio
2. JDK 17
3. Android SDK Platform 33
4. An Android phone or emulator
5. Internet access for the first Gradle sync

## How to Run

### 1. Clone the repository

```bash
git clone https://github.com/shajibsikder/Android-webview-Code.git
```

### 2. Open the project

Open Android Studio, choose **Open**, and select the cloned project folder.

### 3. Sync Gradle

Wait for Android Studio to finish **Gradle Sync**. If Android Studio asks to install SDK Platform 33 or build tools, accept the installation.

### 4. Run the app

Connect an Android phone with USB debugging enabled, or start an emulator. Select the `app` configuration and press **Run**.

### 5. Build an APK

In Android Studio, use:

```text
Build > Build App Bundle(s) / APK(s) > Build APK(s)
```

The debug APK is normally generated at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Customization Guide

### Change the website URL and app name

Edit:

```text
app/src/main/res/values/strings.xml
```

```xml
<string name="app_name">webview app</string>
<string name="Website_Link">https://tech.weekmotion.com/</string>
```

Replace the app name and website address with your own values. Use an HTTPS website whenever possible.

### Change the package name

The current package is:

```text
com.weekmotion.webview_pro
```

To use another package name, update all of these together:

1. Java package declarations and imports
2. Source folders under `app/src/main/java`
3. Test folders under `app/src/test/java` and `app/src/androidTest/java`
4. `namespace` in `app/build.gradle`
5. `applicationId` in `app/build.gradle`

Android Studio's **Refactor > Rename** tool is the safest way to rename packages.

### Change the app icon

Replace the launcher images inside:

```text
app/src/main/res/mipmap-mdpi
app/src/main/res/mipmap-hdpi
app/src/main/res/mipmap-xhdpi
app/src/main/res/mipmap-xxhdpi
app/src/main/res/mipmap-xxxhdpi
```

You can also use Android Studio's **Image Asset** tool to generate adaptive launcher icons.

### Change colors and themes

Theme and color resources are located in:

```text
app/src/main/res/values/colors.xml
app/src/main/res/values/themes.xml
app/src/main/res/values-night/themes.xml
```

### Enable or disable downloads

The download switch is defined in:

```text
app/src/main/java/com/weekmotion/webview_pro/controller/MyControl.java
```

```java
public static boolean isDownloading = true;
```

Set it to `false` if website downloads should be disabled.

## Project Structure

```text
Android-webview-Code/
├── app/
│   ├── build.gradle
│   ├── proguard-rules.pro
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   ├── java/com/weekmotion/webview_pro/
│       │   │   ├── MainActivity.java
│       │   │   ├── SplashScreen.java
│       │   │   ├── controller/
│       │   │   │   ├── MyControl.java
│       │   │   │   └── MyMethods.java
│       │   │   ├── helper/
│       │   │   │   ├── ChromeClient.java
│       │   │   │   ├── HelloWebViewClient.java
│       │   │   │   ├── MyHelper.java
│       │   │   │   └── MyWebDownloader.java
│       │   │   └── network/
│       │   │       └── NetworkStateReceiver.java
│       │   └── res/
│       │       ├── anim/
│       │       ├── drawable/
│       │       ├── font/
│       │       ├── layout/
│       │       ├── mipmap-*/
│       │       ├── raw/
│       │       ├── values/
│       │       ├── values-night/
│       │       └── xml/
│       ├── test/
│       └── androidTest/
├── gradle/wrapper/
├── build.gradle
├── settings.gradle
├── gradle.properties
├── gradlew
├── gradlew.bat
├── .gitignore
└── README.md
```

## How the App Works

1. `SplashScreen` shows the opening screen.
2. `MainActivity` creates and configures the WebView.
3. The website address is loaded from `strings.xml`.
4. `HelloWebViewClient` decides whether a link stays inside the app or opens in another app.
5. `ChromeClient` handles loading progress, fullscreen video, and file selection.
6. `MyWebDownloader` confirms and starts file downloads.
7. `NetworkStateReceiver` and `MyMethods` help detect connection changes.
8. If the device is offline, the app shows the offline layout and game.

## Permissions Used

| Permission | Purpose |
| --- | --- |
| Internet | Load the website |
| Network state | Detect online and offline status |
| Camera | Capture a photo or video for website upload |
| Media access | Select images, audio, or videos for upload |
| Storage access | Support file selection and downloads on older Android versions |

Review every permission before publishing. Remove permissions that your final website does not need, and explain required permissions in your privacy policy and Play Store listing.

## Testing

Run the local unit test from Android Studio or with Gradle:

```bash
./gradlew testDebugUnitTest
```

Build a debug APK:

```bash
./gradlew assembleDebug
```

Build the instrumented-test APK:

```bash
./gradlew assembleDebugAndroidTest
```

Instrumented tests require an Android device or emulator.

## Security and Production Checklist

This project demonstrates WebView features, but a public production release should be reviewed carefully:

- [ ] Update compile and target SDK to the version required by Google Play.
- [ ] Test the project in the current Android Studio version.
- [ ] Disable WebView debugging in release builds.
- [ ] Disable cleartext traffic unless it is absolutely required.
- [ ] Restrict mixed content.
- [ ] Add a trusted-domain allowlist for in-app navigation.
- [ ] Review file and content access settings.
- [ ] Use `FileProvider` for camera capture on modern Android versions.
- [ ] Test login, cookies, file upload, file download, and fullscreen video on a real phone.
- [ ] Remove unused permissions and libraries.
- [ ] Add a privacy policy and terms page.
- [ ] Sign the release build with your own private keystore.
- [ ] Never commit passwords, API keys, keystores, or `local.properties` to GitHub.

## Troubleshooting

### Gradle sync fails

- Confirm that JDK 17 is selected in Android Studio.
- Install Android SDK Platform 33.
- Check your internet connection.
- Use **File > Sync Project with Gradle Files**.

### The website does not load

- Confirm that the URL in `strings.xml` starts with `https://`.
- Open the same URL in a mobile browser.
- Check whether the website blocks WebView user agents or requires special headers.

### File upload does not work

- Test on a real Android phone.
- Check camera and media permissions.
- Confirm that the website uses a standard HTML file input.

### Downloads do not start

- Confirm that `MyControl.isDownloading` is `true`.
- Test with a direct file URL.
- Check Android notification and storage behavior for your Android version.

## Roadmap

- Update the project to a current Android target SDK
- Improve WebView security settings
- Add a trusted-domain allowlist
- Modernize camera upload with `FileProvider`
- Add screenshots and a demo video
- Add automated build checks with GitHub Actions
- Improve accessibility and error recovery

## Developer

**Md. Shajib Sikder**  
Weekmotion tech

- Website: [weekmotion.com](https://weekmotion.com/)
- Project website: [tech.weekmotion.com](https://tech.weekmotion.com/)
- GitHub: [@shajibsikder](https://github.com/shajibsikder)
- WhatsApp: [+8801732763317](https://wa.me/8801732763317)

## Support and Contribution

If this Android WebView source code helps you, consider giving the repository a star. Bug reports, improvement ideas, and pull requests are welcome.

When reporting a problem, include:

- Android version
- Phone or emulator model
- Android Studio version
- Steps to reproduce the issue
- Error message or screenshot

## Third-Party Notices

Third-party libraries and fonts remain under their own licenses and attribution. Review the license of every library, font, image, and code source before commercial use or redistribution.

## Keywords

Android WebView, website to Android app, WebView app source code, Java Android project, Android Studio WebView, splash screen, pull to refresh, file upload, file download, fullscreen video, offline page, Android app development, Weekmotion Tech.
