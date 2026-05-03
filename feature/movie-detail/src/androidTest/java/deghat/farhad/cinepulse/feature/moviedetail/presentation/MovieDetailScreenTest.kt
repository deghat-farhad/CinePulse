package deghat.farhad.cinepulse.feature.moviedetail.presentation

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import deghat.farhad.cinepulse.core.model.MovieGenre
import deghat.farhad.cinepulse.feature.moviedetail.domain.model.MovieDetail
import org.junit.Rule
import org.junit.Test

class MovieDetailScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun showsLoadingState() {
        composeRule.setContent {
            MaterialTheme {
                MovieDetailScreen(
                    uiState = MovieDetailUiState(isLoading = true),
                    onRetry = {}
                )
            }
        }

        composeRule.onNodeWithText("Loading movie details").assertIsDisplayed()
    }

    @Test
    fun showsErrorStateWithRetry() {
        composeRule.setContent {
            MaterialTheme {
                MovieDetailScreen(
                    uiState = MovieDetailUiState(
                        isLoading = false,
                        errorMessage = "Network failed"
                    ),
                    onRetry = {}
                )
            }
        }

        composeRule.onNodeWithText("Could not load movie details").assertIsDisplayed()
        composeRule.onNodeWithText("Network failed").assertIsDisplayed()
        composeRule.onNodeWithText("Retry").assertIsDisplayed()
    }

    @Test
    fun showsMovieDetailContent() {
        composeRule.setContent {
            MaterialTheme {
                MovieDetailScreen(
                    uiState = MovieDetailUiState(
                        isLoading = false,
                        movieDetail = movieDetail()
                    ),
                    onRetry = {}
                )
            }
        }

        composeRule.onNodeWithText("Apex").assertIsDisplayed()
        composeRule.onNodeWithText("No rules. Just survival.").assertIsDisplayed()
        composeRule.onNodeWithText("An action thriller set at the end of the world.").assertIsDisplayed()
        composeRule.onNodeWithText("Release date").assertIsDisplayed()
        composeRule.onNodeWithText("2024-08-01").assertIsDisplayed()
        composeRule.onNodeWithText("Runtime").assertIsDisplayed()
        composeRule.onNodeWithText("121 min").assertIsDisplayed()
        composeRule.onNodeWithText("Action").assertIsDisplayed()
        composeRule.onNodeWithText("Thriller").assertIsDisplayed()
        composeRule.onNodeWithText("Open on IMDb").assertIsDisplayed()
    }

    private fun movieDetail(): MovieDetail = MovieDetail(
        id = 1L,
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
