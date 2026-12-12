# Phantom Mobile Lab — Android v1.0

A transparent, local-only cybersecurity awareness simulator built with Kotlin and Jetpack Compose.

## Included modules
- Phishing Awareness (fictional message walkthrough)
- Permission Abuse (educational permission review)
- Malware Behavior (synthetic event trace)
- Network Safety (fictional Wi-Fi profile)

## Privacy and safety
- No Android permissions are declared.
- No hidden services, persistence, surveillance, credential capture, or network probing.
- All scan output is synthetic training content; no device data is collected.

## Build APK
GitHub Actions automatically builds a debug APK on pushes to `main`.
Open the repository's Actions tab, select the latest **Build Phantom Mobile Lab APK** run, and download the `PhantomMobileLab-debug-apk` artifact. Extract it and install `app-debug.apk` on an Android device (Android 8.0 or newer).

## Build locally
Open this folder in Android Studio with JDK 17 and Android SDK Platform 35, then select **Build → Build Bundle(s) / APK(s) → Build APK(s)**.

## Project settings
- Application ID: `com.phantom.mobilelab`
- Min SDK: 26 (Android 8.0)
- Compile / Target SDK: 35
- Version: 1.0
