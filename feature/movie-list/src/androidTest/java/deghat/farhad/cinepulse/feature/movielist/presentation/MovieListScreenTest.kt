package deghat.farhad.cinepulse.feature.movielist.presentation

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import deghat.farhad.cinepulse.feature.movielist.domain.model.MovieGenre
import deghat.farhad.cinepulse.feature.movielist.domain.model.MovieListQuery
import deghat.farhad.cinepulse.feature.movielist.domain.model.MovieListSortField
import deghat.farhad.cinepulse.feature.movielist.domain.model.SortDirection
import deghat.farhad.cinepulse.feature.movielist.domain.model.TrendingMovie
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class MovieListScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun showsLoadingState() {
        composeRule.setContent {
            MaterialTheme {
                MovieListScreen(
                    uiState = MovieListUiState(isLoading = true),
                    onMovieSelected = {},
                    onGenreSelected = {},
                    onSortFieldSelected = {},
                    onSortDirectionSelected = {},
                    onRetry = {}
                )
            }
        }

        composeRule.onNodeWithText("Loading weekly trending movies").assertIsDisplayed()
    }

    @Test
    fun showsErrorStateWithRetry() {
        composeRule.setContent {
            MaterialTheme {
                MovieListScreen(
                    uiState = MovieListUiState(
                        isLoading = false,
                        errorMessage = "Network failed"
                    ),
                    onMovieSelected = {},
                    onGenreSelected = {},
                    onSortFieldSelected = {},
                    onSortDirectionSelected = {},
                    onRetry = {}
                )
            }
        }

        composeRule.onNodeWithText("Could not load movies").assertIsDisplayed()
        composeRule.onNodeWithText("Network failed").assertIsDisplayed()
        composeRule.onNodeWithText("Retry").assertIsDisplayed()
    }

    @Test
    fun showsFilteredEmptyStateWithoutHidingControls() {
        composeRule.setContent {
            MaterialTheme {
                MovieListScreen(
                    uiState = MovieListUiState(
                        isLoading = false,
                        availableGenres = listOf(MovieGenre(28, "Action")),
                        query = MovieListQuery(genreId = 28)
                    ),
                    onMovieSelected = {},
                    onGenreSelected = {},
                    onSortFieldSelected = {},
                    onSortDirectionSelected = {},
                    onRetry = {}
                )
            }
        }

        composeRule.onNodeWithText("Weekly Trending Movies").assertIsDisplayed()
        composeRule.onNodeWithText("Filter & Sort").assertIsDisplayed()
        composeRule.onNodeWithText("No movies match this genre").assertIsDisplayed()
        composeRule.onNodeWithText(
            "No movies in the current top 100 match Action. Try another genre or clear the filter."
        ).assertIsDisplayed()
    }

    @Test
    fun selectingGenreFromControlsInvokesCallback() {
        var selectedGenreId: Int? = null

        composeRule.setContent {
            MaterialTheme {
                MovieListScreen(
                    uiState = populatedUiState(),
                    onMovieSelected = {},
                    onGenreSelected = { selectedGenreId = it },
                    onSortFieldSelected = {},
                    onSortDirectionSelected = {},
                    onRetry = {}
                )
            }
        }

        composeRule.onNodeWithText("Filter & Sort").performClick()
        composeRule.onNodeWithText("All genres").performClick()
        composeRule.onAllNodesWithText("Action")[1].performClick()

        assertEquals(28, selectedGenreId)
    }

    private fun populatedUiState(): MovieListUiState =
        MovieListUiState(
            isLoading = false,
            movies = listOf(
                TrendingMovie(
                    id = 1,
                    title = "Apex",
                    posterPath = null,
                    genres = listOf(MovieGenre(28, "Action")),
                    popularity = 1234.0,
                    releaseDate = "2024-08-01"
                )
            ),
            availableGenres = listOf(
                MovieGenre(28, "Action"),
                MovieGenre(35, "Comedy")
            ),
            query = MovieListQuery(
                sortField = MovieListSortField.POPULARITY,
                sortDirection = SortDirection.DESCENDING
            )
        )
}
