# AWAI Mobile App

AWAI is an Android quick-response app built with Kotlin. It helps users manage child and guardian profiles, keep key people/contacts in one place, and get help quickly through an SOS emergency flow. The interface includes bilingual English and te reo Māori text.

## Previews

![Adding a person](previews/preview-1.jpg)

![Updating a child profile](previews/preview-2.jpg)

![Getting help — SOS](previews/preview-3.jpg)

![Updating profile details](previews/preview-4.jpg)

Full project archive (original rar): [AWAI-Mobile-App-Full-Project.rar](AWAI-Mobile-App-Full-Project.rar)

Tutorial video: [previews/awai-tutorial.mp4](previews/awai-tutorial.mp4)

## Features

- Child and guardian profile management
- People/contacts management with relationships and phone numbers
- SOS emergency flow with guided yes/no questions and calling options
- Bilingual English / te reo Māori interface text
- Fragment-based Android UI with view binding

## Tech stack

- Kotlin
- Android SDK (compile/target SDK 35, min SDK 28)
- AndroidX, Material Components, ConstraintLayout
- Gradle (Kotlin DSL)

## How to run

1. Open the project in Android Studio.
2. Let Gradle sync finish.
3. Run the `app` configuration on an emulator or Android device.

## Project structure

```text
app/src/main/java/com/example/awaimobileapp/
  MainActivity.kt, SplashActivity.kt
  model/   People, profile and SOS models
  data/    SOS repository
  ui/      Home, People, Profile and SOS Quiz screens
app/src/main/res/   Layouts, drawables, strings and themes
previews/           Screenshots and tutorial video
```
