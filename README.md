# CinePulse

Android MVP for browsing this week's TMDB trending movies and viewing movie details.

## Setup

Add your TMDB API key to `local.properties`:

```properties
tmdb.api.key=YOUR_TMDB_API_KEY
```

Then run the app normally from Android Studio or with Gradle.

## Tech Stack

- Kotlin
- Jetpack Compose
- MVVM
- Hilt
- Retrofit + OkHttp
- Kotlinx Serialization
- Coil
- JUnit + Compose UI tests

## Project Structure

- `app`: app shell and navigation
- `core:model`: shared pure models
- `core:network`: shared TMDB network setup
- `feature:movie-list`: trending list feature
- `feature:movie-detail`: movie detail feature

Each feature is split into `data`, `domain`, and `presentation`.

## Notes

- The movie list fetches the first 5 TMDB weekly trending pages concurrently and takes the first 100 returned items.
- This is an MVP tradeoff for simplicity and predictable assignment behavior.
- TMDB may repeat movies across pages; this version intentionally does not deduplicate them.

## Testing

The project includes:

- domain/use case unit tests
- repository/data-layer tests
- ViewModel unit tests
- Compose UI tests

## Future Improvements

- stronger offline/local caching strategy
- shared TMDB image URL helper
- more UI polish and broader test coverage
