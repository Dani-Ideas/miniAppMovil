# Proyecto016 - Simple Note Taker

## Description
This project is a simple Android application designed to demonstrate basic file persistence using internal storage. It allows users to input text into an editor and save it to a local file named `notas.txt`. The saved content is automatically reloaded every time the application is opened.

## Features
- **File Persistence**: Uses `openFileInput` and `openFileOutput` for internal storage management.
- **Automatic Loading**: Reads and displays saved notes upon application startup.
- **Modernized Infrastructure**: Updated to support the latest Android development tools.

## Project Update Report
The project was originally based on an older architecture (circa 2021) and was non-functional in modern environments. I have performed a complete modernization of the build system and manifest configuration.

### Issues Fixed
The following issues were identified and resolved to make the project buildable and compatible with current standards:

1.  **Gradle & Java Incompatibility**:
    - *Original Problem*: The project used Gradle 6.5, which is incompatible with Java 21 (major version 65).
    - *Resolution*: Upgraded Gradle to **8.5** and the Android Gradle Plugin (AGP) to **8.2.2**.

2.  **Namespace Requirement**:
    - *Original Problem*: Newer AGP versions require a `namespace` declaration in the `build.gradle` file rather than relying solely on the `package` attribute in the Manifest.
    - *Resolution*: Added `namespace 'com.tutorialesprogramacionya.proyecto016'` to the app-level `build.gradle`.

3.  **Missing `android:exported` Attribute**:
    - *Original Problem*: Apps targeting Android 12 (API level 31) and higher must explicitly specify `android:exported` for any component (like `<activity>`) that uses an `<intent-filter>`.
    - *Resolution*: Added `android:exported="true"` to the `MainActivity` in `AndroidManifest.xml`.

4.  **Outdated SDK Versions**:
    - *Original Problem*: The project targeted API 30, which is below current Google Play requirements and modern testing standards.
    - *Resolution*: Updated `compileSdk` and `targetSdk` to **34**.

5.  **Repository Maintenance**:
    - *Original Problem*: The project relied on `jcenter()`, which is deprecated and often unreliable.
    - *Resolution*: Replaced `jcenter()` with `mavenCentral()` in the build scripts.

## Requirements
- **Android Studio**: Jellyfish | 2023.3.1 or newer.
- **JDK**: 17 or 21.
- **Gradle**: 8.5 (configured via wrapper).

## Usage
1. Type your notes in the provided text field.
2. Tap the "Grabar" (Save) button.
3. The application will save the data and close.
4. Re-open the app to see your saved notes.
