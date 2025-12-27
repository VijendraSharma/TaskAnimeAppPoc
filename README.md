# Anime Explorer App 🎌

A simple Android application that fetches and displays popular and top-rated anime using the **Jikan API (MyAnimeList)**.
The app is built using **MVVM architecture**, supports **offline-first behavior with Room**, and handles network and API errors gracefully.

---

## Features

### AnimeListActivity
- Fetches top-rated anime from Jikan API
- Displays:
    - Anime Title
    - Number of Episodes
    - MyAnimeList Rating
    - Poster Image
- Cached locally using Room for offline access

### AnimeDetailActivity
- Displays detailed anime information:
    - Title
    - Synopsis / Plot
    - Number of Episodes
    - Rating
- Plays trailer video if available, otherwise displays poster image

---

## API Endpoints

**Jikan API (Unofficial MyAnimeList API)**

- Top Anime  
  https://api.jikan.moe/v4/top/anime

- Anime Details  
  https://api.jikan.moe/v4/anime/{anime_id}

---

## Architecture

The app follows **MVVM (Model–View–ViewModel)** architecture.

UI (Activity / Fragment)  
↓  
ViewModel  
↓  
Repository  
↓  
Remote Data Source (Retrofit) + Local Data Source (Room)

### Why MVVM?
- Clear separation of concerns
- Lifecycle-aware components
- Easy to test and maintain

---

## 🗄 Offline Support & Syncing

- Anime list data is cached locally using Room
- App works without an internet connection
- When online:
    - Data is fetched from API
    - Local database is updated
- When offline:
    - Cached data is displayed

---

## Error Handling

The app gracefully handles:
- No internet connection
- API failures
- Empty cached data
- Network interruptions

UI reflects:
- Loading state
- Error state
- Cached fallback data (if available)

---

## Libraries Used

- Retrofit – API communication
- Gson – JSON parsing
- Room – Local database
- Glide / Coil – Image loading
- ViewModel – Architecture component
- LiveData / StateFlow – Reactive UI updates

---

## Design Constraint Handling

If anime images cannot be displayed due to legal or policy changes:
- Image loading can be disabled at UI level
- Placeholder images or hidden views ensure layout stability
- Core business logic remains unaffected

---

## Assumptions

- Anime list should be accessible offline
- Anime detail screen requires internet connection
- Trailer availability is optional
- Cached data syncs when network becomes available

---

## Known Limitations

- Pagination not implemented
- Limited cast and genre details
- No background sync using WorkManager
- Limited trailer support based on API response

---

## Future Improvements

- Pagination using Paging 3
- Background syncing using WorkManager
- Enhanced trailer playback support
- Improved UI states (shimmer loading, retry buttons)
- Unit tests for ViewModel and Repository

---

## How to Run the Project

1. Clone the repository
2. Open the project in Android Studio
3. Sync Gradle
4. Run on an emulator or physical device

---

## Author

**Vijendra Sharma**  
Android Developer

---

## 📄 License

This project is created for educational and assessment purposes.
