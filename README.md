# Android Versions

Mobile App Development 1 • Assignment 2

A Java app for browsing 12 Android releases from Donut to Oreo. Each card shows a local dessert illustration, the code name and the version range. Tap a card to see a Toast with the selected release.

The list starts with the oldest version. Tap **Newest first** to reverse it, **Sort A–Z** to order by name and **Oldest first** to restore the timeline. The alphabetical and oldest-first lists happen to match for these releases.

## Run

Extract the archive, open the directory containing settings.gradle in Android Studio, and sync Gradle with JDK 17 and Android SDK 35. Run the app on Android 7.0 (API 24) or later. The first sync requires an internet connection.

## Implementation

- RecyclerView with a vertical LinearLayoutManager and a custom VersionAdapter
- CardView with ConstraintLayout, alternating backgrounds and wider tablet margins
- Local vector illustrations and a saved sort mode across rotation
