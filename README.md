# Lab 2 - Android UI Components and Fragments

This repository contains the Lab 2 Android project for Mobile Programming.

## Students

- Phan Huy Kien - 22520709
- Le Hoang Quan - 22521179

## Project Information

- Android package: `com.kien.lab2`
- Language: Java
- Build system: Gradle Kotlin DSL
- Main activity: `MainActivity`
- Report file: `Lab2_PhanHuyKien_22520709_LeHoangQuan_22521179.docx`

## Implemented Features

- RecyclerView task list with add, delete, and completed states.
- Toast and Snackbar feedback.
- AlertDialog confirmation before clearing tasks.
- DatePickerDialog and TimePickerDialog examples.
- DialogFragment with a custom layout.
- Fragment add, replace, back stack navigation, and data passing through the Activity.
- XML animation resources: fade, scale, rotate, and translate.
- Android resource organization through layout, animation, drawable, values, mipmap, and XML resource folders.

## Build and Run

Open the project in Android Studio, sync Gradle, then run the app on an emulator or a USB debugging device.

Command-line build:

```powershell
.\gradlew.bat assembleDebug
```

Install on a connected Android device:

```powershell
adb install -r app\build\outputs\apk\debug\app-debug.apk
adb shell monkey -p com.kien.lab2 -c android.intent.category.LAUNCHER 1
```

## Verification

The project was verified with:

```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat testDebugUnitTest
.\gradlew.bat connectedDebugAndroidTest
```
