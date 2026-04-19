# Periodic News Notification

An Android application that periodically fetches news from Reddit and notifies the user. Users can save articles directly from the notification to view later in the app.

## Features
- **Periodic Background Polling**: Uses `WorkManager` to fetch news from `/r/worldnews` at regular intervals.
- **Rich Notifications**: Custom notifications with high-resolution images and "Save" actions.
- **Local Persistence**: Saves articles to a local JSON file using `AtomicFile` for thread-safe storage.
- **Modern Android Support**: Handles Android 13+ notification permissions and optimized for API 33+.

## Tech Stack
- **WorkManager**: Background task scheduling.
- **Picasso**: Image loading with custom `User-Agent` interceptors.
- **OkHttp**: Network requests.
- **JSON Parsing**: Custom robust parser for Reddit's complex metadata structure.

## Setup
1. Clone the repository.
2. Open in Android Studio.
3. Build and run on an Android device or emulator (API 26+).
