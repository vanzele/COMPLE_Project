# COMPLE

COMPLE is a word ladder game developed for Android, inspired by the popular browser word game, POOPLE. This is for COMP 4630: Mobile App Programming I at the University of Massachusetts Lowell. Players are challenged to transform a randomly selected four-letter word into the target word **CODE**, changing only one letter at a time.

The goal is to complete each puzzle in as few moves as possible while improving vocabulary and problem-solving skills.

## How to Play

1. Select **Play** from the main menu to begin a new puzzle.
2. A random starting word is generated, with **CODE** as the target word.
3. Enter a valid four-letter word that differs from the previous word by exactly one letter.
4. Continue building your word ladder until you reach CODE.
5. View your results, including your total moves and the minimum number of moves required.

For example:

**GAME → CAME → COME → CODE**

You can also view your overall statistics, start a new game, or return to the main menu.

## Features

- Randomized starting words and offline dictionary validation
- Word-by-word gameplay with automatic scrolling
- Move tracking and minimum-move comparisons
- Results screen with replay options
- Statistics tracking, including completed games, perfect games, and best streaks
- Saved game progress using SharedPreferences
- Main Menu, Game, Help, Results, and Statistics screens

## Installation and Running

COMPLE can be run through Android Studio or installed directly on a compatible Android device using an APK file.

### Requirements

- Android Studio
- Android SDK
- Android emulator or physical Android device running Android 7.0 (API 24) or newer

### Run through Android Studio

Clone the repository:

```bash
git clone https://github.com/vanzele/COMPLE_Project.git
```

Open the cloned project in Android Studio and allow Gradle to finish syncing. Select an emulator or connected Android device, then click **Run**.

### Build an APK

To generate an installable APK through Android Studio:

1. Open the project in Android Studio.
2. Select **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
3. Once the build completes, click **Locate** in the notification.
4. Find the generated file at `app/build/outputs/apk/debug/app-debug.apk`.

The APK can then be installed on a compatible Android device.

## Technologies Used

- **Java** — Game logic, validation, and statistics
- **XML** — User interface layouts and resources
- **Android SDK** — Android application development
- **Android Jetpack Navigation** — Navigation between screens
- **SharedPreferences** — Saving game progress and statistics
- **Gradle** — Project builds and dependencies

## Development Team
Developed for **COMP 4630 — Mobile App Programming I, Fall 2026**, at the UMASS Lowell.
- Vanzel Essien
- Jaclyn Pham
- Jayden Danquah
- Rowan Sharwood
