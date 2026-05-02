package deghat.farhad.cinepulse.feature.movielist.data.repository

import deghat.farhad.cinepulse.feature.movielist.data.remote.TmdbMovieGenresApi
import deghat.farhad.cinepulse.feature.movielist.data.remote.TmdbMovieListApi
import deghat.farhad.cinepulse.feature.movielist.data.remote.dto.MovieGenreDto
import deghat.farhad.cinepulse.feature.movielist.data.remote.dto.MovieGenresResponseDto
import deghat.farhad.cinepulse.feature.movielist.data.remote.dto.TrendingMovieDto
import deghat.farhad.cinepulse.feature.movielist.data.remote.dto.TrendingMoviesPageDto
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class MovieListRepositoryImplTest {
    @Test
    fun `returns exactly 100 movies from first five pages`() = runTest {
        val movieApi = FakeTmdbMovieListApi()
        val genresApi = FakeTmdbMovieGenresApi()
        val repository = MovieListRepositoryImpl(movieApi, genresApi)

        val movies = repository.getWeeklyTrendingTop100()

        assertEquals(100, movies.size)
        assertEquals(5, movieApi.requestedPages)
        assertEquals(1, genresApi.requestCount)
        assertEquals(1L, movies.first().id)
        assertEquals(100L, movies.last().id)
    }

    @Test
    fun `uses cache on subsequent movie calls`() = runTest {
        val movieApi = FakeTmdbMovieListApi()
        val genresApi = FakeTmdbMovieGenresApi()
        val repository = MovieListRepositoryImpl(movieApi, genresApi)

        val firstCall = repository.getWeeklyTrendingTop100()
        val secondCall = repository.getWeeklyTrendingTop100()

        assertEquals(100, firstCall.size)
        assertEquals(firstCall, secondCall)
        assertEquals(5, movieApi.requestedPages)
        assertEquals(1, genresApi.requestCount)
    }

    @Test
    fun `reuses cached genres across genre and movie requests`() = runTest {
        val movieApi = FakeTmdbMovieListApi()
        val genresApi = FakeTmdbMovieGenresApi()
        val repository = MovieListRepositoryImpl(movieApi, genresApi)

        val genres = repository.getMovieGenres()
        val movies = repository.getWeeklyTrendingTop100()

        assertEquals(2, genres.size)
        assertEquals(1, genresApi.requestCount)
        assertEquals(listOf("Action"), movies.first().genres.map { genre -> genre.name })
        assertEquals(listOf("Comedy"), movies[1].genres.map { genre -> genre.name })
    }

    private class FakeTmdbMovieListApi : TmdbMovieListApi {
        var requestedPages = 0

        override suspend fun getWeeklyTrendingMovies(
            page: Int,
            language: String
        ): TrendingMoviesPageDto {
            requestedPages += 1

            val startId = ((page - 1) * 20) + 1
            val results = (startId until startId + 20).map { id ->
                TrendingMovieDto(
                    id = id.toLong(),
                    title = "Movie $id",
                    posterPath = "/movie-$id.jpg",
                    genreIds = listOf(if (id % 2 == 0) 35 else 28),
                    popularity = id.toDouble(),
                    releaseDate = "2024-01-${(id % 28) + 1}"
                )
            }

            return TrendingMoviesPageDto(
                page = page,
                results = results,
                totalPages = 500,
                totalResults = 10_000
            )
        }
    }

    private class FakeTmdbMovieGenresApi : TmdbMovieGenresApi {
        var requestCount = 0

        override suspend fun getMovieGenres(
            language: String
        ): MovieGenresResponseDto {
            requestCount += 1

            return MovieGenresResponseDto(
                genres = listOf(
                    MovieGenreDto(id = 28, name = "Action"),
                    MovieGenreDto(id = 35, name = "Comedy")
                )
            )
        }
    }
}
