# Study Planner — Lab 8 + Lecture 10 + Lecture 12

Android Studio project built on the provided working Lab 8 / Lecture 10 Room project.

## Features
- Lab 8: Jetpack Compose Today screen, ViewModel, StateFlow, coroutines
- Lecture 10: Room database, task insertion, checkbox updates, persistence
- Lecture 12: airplane-mode focus banner (BroadcastReceiver), notification permission and channel, daily WorkManager reminder, and 10-second **Remind me** test

## Open
Open the **lab8** folder in Android Studio. Let Gradle Sync finish, then run on an Android 13+ emulator. Requires network access for dependencies.

## Test Lecture 12
1. Allow notification permission when prompted.
2. Turn airplane mode on/off while app is open; focus banner appears/disappears.
3. Add an unfinished task, tap **Remind me**, then swipe the app away using Recents (do not Force Stop). Wait about 10 seconds; Android may defer execution.
4. Daily reminder is scheduled as unique periodic work and may run later depending on system conditions.

## GitHub
To keep the previous StudyPlanner-Lab5 source unchanged, upload this `lab8` folder as a separate subfolder on the `lab8-lecture10` branch (or a new branch for Lecture 12). Do not upload local.properties, .gradle, .idea, build directories, or machine-specific files.

**Note:** Code has been integrated from the supplied project and Lecture 12 guide. A full Gradle build and emulator test have not been run in this environment.
