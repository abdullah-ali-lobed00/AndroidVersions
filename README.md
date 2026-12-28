# Android Versions

Mobile App Development 1 • Assignment 2

A Java app for browsing 12 Android releases from Donut to Oreo. Each card shows a local dessert illustration, the code name and the version range. Tap a card to see a Toast and a dialog with the selected release. Press OK to close the dialog.

The list starts with Donut. Tap **Newest first** to put Oreo at the top, then **Oldest first** to restore Donut. The button shows the next action. Each tap returns the list to the top.

## Run

Extract AndroidVersions.zip into a new folder. Open the folder containing settings.gradle in Android Studio. Use the Gradle wrapper (9.1.0) and a JDK such as 21 or 25. Install Android SDK Platform 35 and Build Tools 36.0.0 if prompted. The first sync requires internet access. Select an Android 7.0 (API 24) or later device and click Run.

## Implementation

- RecyclerView with a vertical LinearLayoutManager and a custom VersionAdapter
- CardView with ConstraintLayout, alternating backgrounds and wider tablet margins
- Local vector illustrations and a saved sort mode across rotation
