package deghat.farhad.cinepulse.feature.movielist.presentation

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import deghat.farhad.cinepulse.feature.movielist.domain.model.MovieListSortField
import deghat.farhad.cinepulse.feature.movielist.domain.model.SortDirection

@Composable
@OptIn(ExperimentalMaterial3Api::class)
internal fun MovieListScreen(
    uiState: MovieListUiState,
    onMovieSelected: (Long) -> Unit,
    onGenreSelected: (Int?) -> Unit,
    onSortFieldSelected: (MovieListSortField) -> Unit,
    onSortDirectionSelected: (SortDirection) -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    var controlsVisible by remember { mutableStateOf(false) }

    when {
        uiState.isLoading -> {
            MovieListLoadingState(modifier = modifier)
        }

        uiState.errorMessage != null -> {
            MovieListErrorState(
                errorMessage = uiState.errorMessage,
                onRetry = onRetry,
                modifier = modifier
            )
        }

        else -> {
            MovieListContentState(
                uiState = uiState,
                controlsVisible = controlsVisible,
                onDismissControls = { controlsVisible = false },
                onOpenControls = { controlsVisible = true },
                onMovieSelected = onMovieSelected,
                onGenreSelected = onGenreSelected,
                onSortFieldSelected = onSortFieldSelected,
                onSortDirectionSelected = onSortDirectionSelected,
                modifier = modifier
            )
        }
    }
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
private fun MovieListContentState(
    uiState: MovieListUiState,
    controlsVisible: Boolean,
    onDismissControls: () -> Unit,
    onOpenControls: () -> Unit,
    onMovieSelected: (Long) -> Unit,
    onGenreSelected: (Int?) -> Unit,
    onSortFieldSelected: (MovieListSortField) -> Unit,
    onSortDirectionSelected: (SortDirection) -> Unit,
    modifier: Modifier = Modifier
) {
    if (controlsVisible) {
        ModalBottomSheet(
            onDismissRequest = onDismissControls
        ) {
            MovieListControlsSheet(
                uiState = uiState,
                onGenreSelected = onGenreSelected,
                onSortFieldSelected = onSortFieldSelected,
                onSortDirectionSelected = onSortDirectionSelected
            )
        }
    }

    MovieListContent(
        uiState = uiState,
        onMovieSelected = onMovieSelected,
        onOpenControls = onOpenControls,
        modifier = modifier
    )
}
