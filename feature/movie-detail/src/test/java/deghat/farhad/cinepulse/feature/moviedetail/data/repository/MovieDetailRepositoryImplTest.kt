package deghat.farhad.cinepulse.feature.moviedetail.data.repository

import deghat.farhad.cinepulse.core.network.remote.dto.MovieGenreDto
import deghat.farhad.cinepulse.feature.moviedetail.data.remote.TmdbMovieDetailApi
import deghat.farhad.cinepulse.feature.moviedetail.data.remote.dto.MovieDetailDto
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class MovieDetailRepositoryImplTest {
    @Test
    fun `maps movie detail response to domain`() = runTest {
        val api = FakeTmdbMovieDetailApi(
            result = movieDetailDto(
                imdbId = "tt1234567",
                posterPath = "/poster.jpg",
                backdropPath = "/backdrop.jpg",
                budget = 125_000_000L,
                revenue = 310_500_000L
            )
        )
        val repository = MovieDetailRepositoryImpl(api)

        val movieDetail = repository.getMovieDetail(42L)

        assertEquals(42L, api.requestedMovieId)
        assertEquals("en-US", api.requestedLanguage)
        assertEquals("Apex", movieDetail.title)
        assertEquals("https://www.imdb.com/title/tt1234567/", movieDetail.imdbUrl)
        assertEquals("/poster.jpg", movieDetail.imagePath)
        assertEquals(125_000_000L, movieDetail.budget)
        assertEquals(310_500_000L, movieDetail.revenue)
        assertEquals(listOf("Action", "Thriller"), movieDetail.genres.map { it.name })
    }

    @Test
    fun `uses backdrop when poster is missing`() = runTest {
        val api = FakeTmdbMovieDetailApi(
            result = movieDetailDto(
                posterPath = null,
                backdropPath = "/backdrop.jpg"
            )
        )
        val repository = MovieDetailRepositoryImpl(api)

        val movieDetail = repository.getMovieDetail(42L)

        assertEquals("/backdrop.jpg", movieDetail.imagePath)
    }

    @Test
    fun `maps zero budget and revenue to null`() = runTest {
        val api = FakeTmdbMovieDetailApi(
            result = movieDetailDto(
                budget = 0L,
                revenue = 0L
            )
        )
        val repository = MovieDetailRepositoryImpl(api)

        val movieDetail = repository.getMovieDetail(42L)

        assertNull(movieDetail.budget)
        assertNull(movieDetail.revenue)
    }

    private class FakeTmdbMovieDetailApi(
        private val result: MovieDetailDto
    ) : TmdbMovieDetailApi {
        var requestedMovieId: Long? = null
        var requestedLanguage: String? = null

        override suspend fun getMovieDetail(
            movieId: Long,
            language: String
        ): MovieDetailDto {
            requestedMovieId = movieId
            requestedLanguage = language
            return result
        }
    }

    companion object {
        private fun movieDetailDto(
            imdbId: String? = "tt1234567",
            posterPath: String? = "/poster.jpg",
            backdropPath: String? = "/backdrop.jpg",
            budget: Long = 125_000_000L,
            revenue: Long = 310_500_000L
        ): MovieDetailDto = MovieDetailDto(
            id = 42L,
            title = "Apex",
            tagline = "No rules. Just survival.",
            overview = "An action thriller set at the end of the world.",
            budget = budget,
            imdbId = imdbId,
            posterPath = posterPath,
            backdropPath = backdropPath,
            voteAverage = 7.4,
            revenue = revenue,
            runtimeMinutes = 121,
            genres = listOf(
                MovieGenreDto(28, "Action"),
                MovieGenreDto(53, "Thriller")
            ),
            voteCount = 1500,
            status = "Released",
            releaseDate = "2024-08-01"
        )
    }
}
