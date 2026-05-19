# Proyecto016 - Dynamic Note Taker (Merged with Proyecto017)

## Description
This project is an enhanced Android application that allows users to manage multiple text notes. It combines the core persistence logic of Proyecto016 with the dynamic file management features of Proyecto017. Users can save and retrieve notes by assigning them a specific name or date.

## Features
- **Dynamic File Management**: Save multiple different notes by specifying a filename or date.
- **Search & Recovery**: Retrieve previously saved notes by entering their name/date.
- **Internal Storage**: Uses private internal storage for secure data persistence.
- **Modernized Infrastructure**: Fully updated to support modern Android versions and build tools.

## Project Update & Merger Report
This repository now contains a merged version of Proyecto016 and Proyecto017, modernized to work with contemporary Android standards.

### Issues Fixed
The following technical hurdles were overcome during the modernization and merger:

1.  **Gradle & Java Incompatibility**:
    - *Original Problem*: The projects used Gradle 6.5, which is incompatible with Java 21.
    - *Resolution*: Upgraded Gradle to **8.5** and AGP to **8.2.2**.

2.  **Namespace & Package Migration**:
    - *Original Problem*: Namespace was missing from `build.gradle`, causing errors in modern AGP.
    - *Resolution*: Defined `namespace 'com.tutorialesprogramacionya.proyecto016'` and removed legacy `package` attributes.

3.  **Android 12+ Compatibility**:
    - *Original Problem*: Missing `android:exported` attribute for the launcher activity.
    - *Resolution*: Added `android:exported="true"` to `MainActivity` in the Manifest.

4.  **Functional Merger (016 + 017)**:
    - *Original Problem*: Proyecto016 only supported a single hardcoded file (`notas.txt`).
    - *Resolution*: Integrated the logic from Proyecto017, allowing the user to specify a filename in `et1`. Added the `recuperar` button and functionality to browse existing files.

### Technical Improvements
- **SDK Update**: Target and Compile SDKs updated to **34**.
- **UI Enhancement**: Adopted a flexible layout that supports entering a filename/date (`et1`) and the note content (`et2`).
- **Dependency Refresh**: Switched to `mavenCentral()` and updated `androidx` libraries.

## Requirements
- **Android Studio**: Jellyfish | 2023.3.1 or newer.
- **JDK**: 17 or 21.
- **Gradle**: 8.5.

## Usage
1. **To Save**: Enter a name or date (e.g., `2023-10-27`) in the top field, write your note in the yellow area, and tap **Grabar**.
2. **To Load**: Enter the name/date of a previously saved note and tap **Recuperar**.
