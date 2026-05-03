package deghat.farhad.cinepulse.feature.moviedetail.presentation

import androidx.lifecycle.SavedStateHandle
import deghat.farhad.cinepulse.core.model.MovieGenre
import deghat.farhad.cinepulse.feature.moviedetail.domain.model.MovieDetail
import deghat.farhad.cinepulse.feature.moviedetail.domain.repository.MovieDetailRepository
import deghat.farhad.cinepulse.feature.moviedetail.domain.usecase.GetMovieDetailUseCase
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
class MovieDetailViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `loads movie detail on init`() = runTest {
        val movieDetail = movieDetail()
        val viewModel = MovieDetailViewModel(
            getMovieDetailUseCase = GetMovieDetailUseCase(
                FakeMovieDetailRepository(result = movieDetail)
            ),
            savedStateHandle = SavedStateHandle(
                mapOf(movieIdArgument to movieDetail.id)
            )
        )

        advanceUntilIdle()

        val uiState = viewModel.uiState.value
        assertFalse(uiState.isLoading)
        assertNull(uiState.errorMessage)
        assertEquals(movieDetail, uiState.movieDetail)
    }

    @Test
    fun `shows error when loading fails`() = runTest {
        val viewModel = MovieDetailViewModel(
            getMovieDetailUseCase = GetMovieDetailUseCase(
                FakeMovieDetailRepository(
                    error = IllegalStateException("Boom"),
                    result = movieDetail()
                )
            ),
            savedStateHandle = SavedStateHandle(
                mapOf(movieIdArgument to 42L)
            )
        )

        advanceUntilIdle()

        val uiState = viewModel.uiState.value
        assertFalse(uiState.isLoading)
        assertEquals("Boom", uiState.errorMessage)
        assertNull(uiState.movieDetail)
    }

    @Test
    fun `retry reloads movie detail`() = runTest {
        val repository = FakeMovieDetailRepository(
            error = IllegalStateException("Boom"),
            result = movieDetail()
        )
        val viewModel = MovieDetailViewModel(
            getMovieDetailUseCase = GetMovieDetailUseCase(repository),
            savedStateHandle = SavedStateHandle(
                mapOf(movieIdArgument to 42L)
            )
        )

        advanceUntilIdle()
        viewModel.retry()
        advanceUntilIdle()

        val uiState = viewModel.uiState.value
        assertFalse(uiState.isLoading)
        assertNull(uiState.errorMessage)
        assertEquals(movieDetail(), uiState.movieDetail)
        assertEquals(2, repository.calls)
    }

    @Test
    fun `does not load when movie id is missing`() = runTest {
        val repository = FakeMovieDetailRepository(result = movieDetail())
        val viewModel = MovieDetailViewModel(
            getMovieDetailUseCase = GetMovieDetailUseCase(repository),
            savedStateHandle = SavedStateHandle()
        )

        advanceUntilIdle()

        val uiState = viewModel.uiState.value
        assertFalse(uiState.isLoading)
        assertEquals("", uiState.errorMessage)
        assertNull(uiState.movieDetail)
        assertEquals(0, repository.calls)
    }

    private class FakeMovieDetailRepository(
        private var error: Throwable? = null,
        private val result: MovieDetail
    ) : MovieDetailRepository {
        var calls: Int = 0
            private set

        override suspend fun getMovieDetail(movieId: Long): MovieDetail {
            calls += 1
            error?.let { throwable ->
                error = null
                throw throwable
            }
            return result
        }
    }

    companion object {
        private fun movieDetail(): MovieDetail = MovieDetail(
            id = 42L,
            title = "Apex",
            tagline = "No rules. Just survival.",
            description = "An action thriller set at the end of the world.",
            budget = 125_000_000L,
            imdbUrl = "https://www.imdb.com/title/tt1234567/",
            imagePath = null,
            voteAverage = 7.4,
            revenue = 310_500_000L,
            runtimeMinutes = 121,
            genres = listOf(
                MovieGenre(28, "Action"),
                MovieGenre(53, "Thriller")
            ),
            voteCount = 1500,
            status = "Released",
            releaseDate = "2024-08-01"
        )
    }
}
