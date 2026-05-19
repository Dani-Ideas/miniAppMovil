# Proyecto016 - Multi-Storage Android Demo (Merged 016-019)

## Description
This project is a comprehensive demonstration of data persistence in Android. It has been modernized and merged from four distinct tutorials to provide a single interface for managing different types of data storage.

## Features

### 1. File Management (Internal & SD Card)
- **Automatic Loading**: On startup, the app automatically loads `notas.txt` from internal storage.
- **Dynamic Files**: Save and retrieve multiple files using custom names or dates.
- **SD Card Support**: Use the "Usar Tarjeta SD" checkbox to switch between internal and external storage for your text files.
- **Path Handling**: Automatically replaces `/` with `-` to ensure valid filenames.

### 2. SQLite Database (Articles Management)
- **Relational Storage**: Manage an inventory of articles in a local SQLite database named `administracion`.
- **Operations**:
    - **Alta**: Create new article records.
    - **Consulta**: Search by Code or Description.
    - **Baja**: Delete articles by their code.
    - **Modificar**: Update description and price for existing codes.

## Modernization Report
The project has been upgraded from a legacy 2021 structure:
- **Gradle**: 8.5
- **AGP**: 8.2.2
- **Java**: 21
- **Target SDK**: 34
- **Permissions**: Correctly configured for `WRITE_EXTERNAL_STORAGE` and Android 12+ activity exporting.

## UI Mapping
- **Field 1 (et1)**: Filename (for Files) / Code (for Articles).
- **Field 2 (et2)**: Content (for Files) / Description (for Articles).
- **Field 3 (et3)**: Price (exclusive for Articles).

## Requirements
- Android Studio Jellyfish or newer.
- JDK 17/21.
