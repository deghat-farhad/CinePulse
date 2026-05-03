package deghat.farhad.cinepulse.feature.movielist.presentation

import deghat.farhad.cinepulse.feature.movielist.domain.model.MovieGenre
import deghat.farhad.cinepulse.feature.movielist.domain.model.MovieListSortField
import deghat.farhad.cinepulse.feature.movielist.domain.model.SortDirection
import deghat.farhad.cinepulse.feature.movielist.domain.model.TrendingMovie
import deghat.farhad.cinepulse.feature.movielist.domain.repository.MovieListRepository
import deghat.farhad.cinepulse.feature.movielist.domain.usecase.GetMovieGenresUseCase
import deghat.farhad.cinepulse.feature.movielist.domain.usecase.GetMovieListUseCase
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class MovieListViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `loads movies and genres on init`() = runTest {
        val repository = FakeMovieListRepository(
            genres = genres,
            movies = movies
        )

        val viewModel = MovieListViewModel(
            getMovieGenresUseCase = GetMovieGenresUseCase(repository),
            getMovieListUseCase = GetMovieListUseCase(repository)
        )

        advanceUntilIdle()

        val uiState = viewModel.uiState.value
        assertFalse(uiState.isLoading)
        assertNull(uiState.errorMessage)
        assertEquals(genres, uiState.availableGenres)
        assertEquals(listOf(2L, 1L), uiState.movies.map { movie -> movie.id })
    }

    @Test
    fun `updates query and reloads movies when genre changes`() = runTest {
        val repository = FakeMovieListRepository(
            genres = genres,
            movies = movies
        )

        val viewModel = MovieListViewModel(
            getMovieGenresUseCase = GetMovieGenresUseCase(repository),
            getMovieListUseCase = GetMovieListUseCase(repository)
        )
        advanceUntilIdle()

        viewModel.onGenreSelected(28)
        advanceUntilIdle()

        val uiState = viewModel.uiState.value
        assertEquals(28, uiState.query.genreId)
        assertEquals(listOf(1L), uiState.movies.map { movie -> movie.id })
    }

    @Test
    fun `shows error when loading fails`() = runTest {
        val repository = FakeMovieListRepository(
            genres = genres,
            movies = movies,
            throwOnMovies = IllegalStateException("Boom")
        )

        val viewModel = MovieListViewModel(
            getMovieGenresUseCase = GetMovieGenresUseCase(repository),
            getMovieListUseCase = GetMovieListUseCase(repository)
        )

        advanceUntilIdle()

        val uiState = viewModel.uiState.value
        assertFalse(uiState.isLoading)
        assertEquals("Boom", uiState.errorMessage)
        assertTrue(uiState.movies.isEmpty())
    }

    @Test
    fun `updates sort field and direction when changed`() = runTest {
        val repository = FakeMovieListRepository(
            genres = genres,
            movies = movies
        )

        val viewModel = MovieListViewModel(
            getMovieGenresUseCase = GetMovieGenresUseCase(repository),
            getMovieListUseCase = GetMovieListUseCase(repository)
        )
        advanceUntilIdle()

        viewModel.onSortFieldSelected(MovieListSortField.TITLE)
        advanceUntilIdle()
        viewModel.onSortDirectionSelected(SortDirection.ASCENDING)
        advanceUntilIdle()

        val uiState = viewModel.uiState.value
        assertEquals(MovieListSortField.TITLE, uiState.query.sortField)
        assertEquals(SortDirection.ASCENDING, uiState.query.sortDirection)
        assertEquals(listOf(2L, 1L), uiState.movies.map { movie -> movie.id })
    }

    private class FakeMovieListRepository(
        private val genres: List<MovieGenre>,
        private val movies: List<TrendingMovie>,
        private val throwOnMovies: Throwable? = null
    ) : MovieListRepository {
        override suspend fun getMovieGenres(): List<MovieGenre> = genres

        override suspend fun getWeeklyTrendingTop100(): List<TrendingMovie> {
            throwOnMovies?.let { throwable -> throw throwable }
            return movies
        }
    }

    companion object {
        private val genres = listOf(
            MovieGenre(id = 28, name = "Action"),
            MovieGenre(id = 35, name = "Comedy")
        )

        private val movies = listOf(
            TrendingMovie(
                id = 1L,
                title = "Zulu",
                posterPath = null,
                genres = listOf(genres[0]),
                popularity = 40.0,
                releaseDate = "2024-01-10"
            ),
            TrendingMovie(
                id = 2L,
                title = "Alpha",
                posterPath = null,
                genres = listOf(genres[1]),
                popularity = 90.0,
                releaseDate = "2023-05-01"
            )
        )
    }
}
