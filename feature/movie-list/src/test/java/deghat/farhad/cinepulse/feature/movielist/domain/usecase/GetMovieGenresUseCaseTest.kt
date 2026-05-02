package deghat.farhad.cinepulse.feature.movielist.domain.usecase

import deghat.farhad.cinepulse.feature.movielist.domain.model.MovieGenre
import deghat.farhad.cinepulse.feature.movielist.domain.model.TrendingMovie
import deghat.farhad.cinepulse.feature.movielist.domain.repository.MovieListRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetMovieGenresUseCaseTest {
    @Test
    fun `returns genres from repository`() = runTest {
        val genres = listOf(
            MovieGenre(id = 28, name = "Action"),
            MovieGenre(id = 35, name = "Comedy")
        )
        val useCase = GetMovieGenresUseCase(
            movieListRepository = FakeMovieListRepository(genres)
        )

        val result = useCase()

        assertEquals(genres, result)
    }

    private class FakeMovieListRepository(
        private val genres: List<MovieGenre>
    ) : MovieListRepository {
        override suspend fun getMovieGenres(): List<MovieGenre> = genres

        override suspend fun getWeeklyTrendingTop100(): List<TrendingMovie> = emptyList()
    }
}
