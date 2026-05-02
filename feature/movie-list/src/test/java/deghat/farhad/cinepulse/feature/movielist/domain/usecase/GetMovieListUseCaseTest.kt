package deghat.farhad.cinepulse.feature.movielist.domain.usecase

import deghat.farhad.cinepulse.feature.movielist.domain.model.MovieListQuery
import deghat.farhad.cinepulse.feature.movielist.domain.model.MovieListSortField
import deghat.farhad.cinepulse.feature.movielist.domain.model.SortDirection
import deghat.farhad.cinepulse.feature.movielist.domain.model.TrendingMovie
import deghat.farhad.cinepulse.feature.movielist.domain.repository.MovieListRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetMovieListUseCaseTest {
    private val movies = listOf(
        TrendingMovie(
            id = 1L,
            title = "Zulu",
            posterPath = null,
            genreIds = listOf(1, 3),
            popularity = 40.0,
            releaseDate = "2024-01-10"
        ),
        TrendingMovie(
            id = 2L,
            title = "Alpha",
            posterPath = null,
            genreIds = listOf(2),
            popularity = 90.0,
            releaseDate = "2023-05-01"
        ),
        TrendingMovie(
            id = 3L,
            title = "Bravo",
            posterPath = null,
            genreIds = listOf(1),
            popularity = 60.0,
            releaseDate = null
        )
    )

    @Test
    fun `returns popularity descending by default`() {
        val useCase = GetMovieListUseCase(FakeMovieListRepository(movies))

        runTest {
            val result = useCase()

            assertEquals(listOf(2L, 3L, 1L), result.map { movie -> movie.id })
        }
    }

    @Test
    fun `filters by genre before sorting`() {
        val useCase = GetMovieListUseCase(FakeMovieListRepository(movies))

        runTest {
            val result = useCase(
                MovieListQuery(
                    genreId = 1,
                    sortField = MovieListSortField.TITLE,
                    sortDirection = SortDirection.ASCENDING
                )
            )

            assertEquals(listOf(3L, 1L), result.map { movie -> movie.id })
        }
    }

    @Test
    fun `sorts by title ascending`() {
        val useCase = GetMovieListUseCase(FakeMovieListRepository(movies))

        runTest {
            val result = useCase(
                MovieListQuery(
                    sortField = MovieListSortField.TITLE,
                    sortDirection = SortDirection.ASCENDING
                )
            )

            assertEquals(listOf(2L, 3L, 1L), result.map { movie -> movie.id })
        }
    }

    @Test
    fun `sorts by release date ascending with nulls first`() {
        val useCase = GetMovieListUseCase(FakeMovieListRepository(movies))

        runTest {
            val result = useCase(
                MovieListQuery(
                    sortField = MovieListSortField.RELEASE_DATE,
                    sortDirection = SortDirection.ASCENDING
                )
            )

            assertEquals(listOf(3L, 2L, 1L), result.map { movie -> movie.id })
        }
    }

    @Test
    fun `sorts by popularity ascending`() {
        val useCase = GetMovieListUseCase(FakeMovieListRepository(movies))

        runTest {
            val result = useCase(
                MovieListQuery(
                    sortField = MovieListSortField.POPULARITY,
                    sortDirection = SortDirection.ASCENDING
                )
            )

            assertEquals(listOf(1L, 3L, 2L), result.map { movie -> movie.id })
        }
    }

    private class FakeMovieListRepository(
        private val movies: List<TrendingMovie>
    ) : MovieListRepository {
        override suspend fun getWeeklyTrendingTop100(): List<TrendingMovie> = movies
    }
}
