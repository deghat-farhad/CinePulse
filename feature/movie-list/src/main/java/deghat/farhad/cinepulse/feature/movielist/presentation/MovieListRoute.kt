package deghat.farhad.cinepulse.feature.movielist.presentation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun MovieListRoute(
    viewModel: MovieListViewModel = hiltViewModel(),
    onMovieSelected: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState = viewModel.uiState.collectAsStateWithLifecycle()

    MovieListScreen(
        uiState = uiState.value,
        onMovieSelected = onMovieSelected,
        onGenreSelected = viewModel::onGenreSelected,
        onSortFieldSelected = viewModel::onSortFieldSelected,
        onSortDirectionSelected = viewModel::onSortDirectionSelected,
        onRetry = viewModel::retry,
        modifier = modifier
    )
}
