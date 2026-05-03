package deghat.farhad.cinepulse.feature.movielist.data.repository

import deghat.farhad.cinepulse.core.model.MovieGenre
import deghat.farhad.cinepulse.core.network.mapper.toDomain
import deghat.farhad.cinepulse.feature.movielist.data.remote.TmdbMovieGenresApi
import deghat.farhad.cinepulse.feature.movielist.data.remote.TmdbMovieListApi
import deghat.farhad.cinepulse.feature.movielist.data.mapper.toDomain
import deghat.farhad.cinepulse.feature.movielist.domain.model.TrendingMovie
import deghat.farhad.cinepulse.feature.movielist.domain.repository.MovieListRepository
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

@Singleton
class MovieListRepositoryImpl @Inject constructor(
    private val tmdbMovieListApi: TmdbMovieListApi,
    private val tmdbMovieGenresApi: TmdbMovieGenresApi
) : MovieListRepository {
    private val cacheMutex = Mutex()
    private val genreCacheMutex = Mutex()
    private var cachedMovies: List<TrendingMovie>? = null
    private var cachedGenres: List<MovieGenre>? = null

    override suspend fun getMovieGenres(): List<MovieGenre> {
        cachedGenres?.let { genres ->
            return genres
        }

        return genreCacheMutex.withLock {
            cachedGenres ?: tmdbMovieGenresApi.getMovieGenres().genres
                .map { genre -> genre.toDomain() }
                .also { genres ->
                    cachedGenres = genres
                }
        }
    }

    override suspend fun getWeeklyTrendingTop100(): List<TrendingMovie> {
        cachedMovies?.let { movies ->
            return movies
        }

        return cacheMutex.withLock {
            cachedMovies ?: fetchWeeklyTrendingTop100().also { movies ->
                cachedMovies = movies
            }
        }
    }

    private suspend fun fetchWeeklyTrendingTop100(): List<TrendingMovie> = coroutineScope {
        val genreById = getMovieGenres().associateBy { genre -> genre.id }

        // For this MVP, fetch the first 5 pages concurrently and use the first 100 returned items.
        (1..5)
            .map { page ->
                async {
                    tmdbMovieListApi.getWeeklyTrendingMovies(page = page)
                }
            }
            .awaitAll()
            .flatMap { page -> page.results }
            .take(100)
            .map { movie -> movie.toDomain(genreById) }
    }
}
