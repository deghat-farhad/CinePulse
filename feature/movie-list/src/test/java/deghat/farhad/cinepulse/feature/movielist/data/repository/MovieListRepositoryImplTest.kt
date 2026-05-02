package deghat.farhad.cinepulse.feature.movielist.data.repository

import deghat.farhad.cinepulse.feature.movielist.data.remote.TmdbMovieListApi
import deghat.farhad.cinepulse.feature.movielist.data.remote.dto.TrendingMovieDto
import deghat.farhad.cinepulse.feature.movielist.data.remote.dto.TrendingMoviesPageDto
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class MovieListRepositoryImplTest {
    @Test
    fun `returns exactly 100 movies from first five pages`() = runTest {
        val api = FakeTmdbMovieListApi()
        val repository = MovieListRepositoryImpl(api)

        val movies = repository.getWeeklyTrendingTop100()

        assertEquals(100, movies.size)
        assertEquals(5, api.requestedPages)
        assertEquals(1L, movies.first().id)
        assertEquals(100L, movies.last().id)
    }

    @Test
    fun `uses cache on subsequent calls`() = runTest {
        val api = FakeTmdbMovieListApi()
        val repository = MovieListRepositoryImpl(api)

        val firstCall = repository.getWeeklyTrendingTop100()
        val secondCall = repository.getWeeklyTrendingTop100()

        assertEquals(100, firstCall.size)
        assertEquals(firstCall, secondCall)
        assertEquals(5, api.requestedPages)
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
                    genreIds = listOf(page),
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
}
