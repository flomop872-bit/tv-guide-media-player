# TV Guide Media Player

A legal and fully-functional Android TV Guide Media Player app that integrates with **iptv-org** for M3U playlists and EPG data.

## Features

✅ **M3U Playlist Integration** - Loads channels from iptv-org public playlists
✅ **EPG Guide** - Displays TV schedule and program information
✅ **Channel Logos** - Shows channel branding and metadata
✅ **Video Playback** - ExoPlayer-based media player
✅ **Channel Browser** - Grid and list views with search
✅ **Favorites** - Save and manage favorite channels
✅ **100% Legal** - Uses only public, authorized streams

## Tech Stack

- **Android API 36** (Target)
- **Kotlin** - Primary language
- **ExoPlayer** - Video playback
- **Retrofit** - HTTP client for API calls
- **Room Database** - Local channel/favorite storage
- **Coroutines** - Async operations
- **Jetpack Compose** - Modern UI

## Project Structure

```
tv-guide-media-player/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/tvguide/
│   │   │   │   ├── MainActivity.kt
│   │   │   │   ├── models/
│   │   │   │   ├── api/
│   │   │   │   ├── database/
│   │   │   │   ├── ui/
│   │   │   │   └── utils/
│   │   │   └── res/
│   │   └── test/
│   ├── build.gradle.kts
│   └── proguard-rules.pro
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## Setup Instructions

### Prerequisites
- Android Studio (latest)
- Android SDK 36+
- JDK 11+
- Gradle 8.0+

### Installation

1. Clone the repository:
```bash
git clone https://github.com/flomop872-bit/tv-guide-media-player.git
cd tv-guide-media-player
```

2. Open in Android Studio

3. Sync Gradle files

4. Build and run on emulator or device:
```bash
./gradlew build
./gradlew installDebug
```

## iptv-org Integration

The app fetches data from:
- **M3U Playlists**: https://github.com/iptv-org/iptv (public channels)
- **EPG Data**: https://github.com/iptv-org/epg (TV schedules)

## Data Sources

- Channels are retrieved from iptv-org's public playlists
- Only legal, public-access channels are included
- EPG data is automatically matched with channels
- Channel logos are extracted from metadata

## Usage

1. **Browse Channels** - Swipe through available channels
2. **View EPG** - Check upcoming programs and schedules
3. **Play Video** - Tap any channel to start playback
4. **Add Favorites** - Long-press to add to favorites
5. **Search** - Find channels by name or category

## Building APK

### Debug APK
```bash
./gradlew assembleDebug
# APK: app/build/outputs/apk/debug/app-debug.apk
```

### Release APK
```bash
./gradlew assembleRelease
# APK: app/build/outputs/apk/release/app-release.apk
```

## Deployment with Termux

### On Termux:
```bash
pkg install openjdk-17 android-tools gradle
cd tv-guide-media-player
./gradlew assembleDebug
adb install app/build/outputs/apk/debug/app-debug.apk
```

## Legal Notice

This app strictly uses **public, legal, and authorized streams** from iptv-org. Users must:
- ✅ Respect channel copyright and broadcast rights
- ✅ Use only for legal purposes
- ✅ Not distribute unauthorized content
- ✅ Comply with local regulations

## License

MIT License

## Author

**flomop872-bit**
