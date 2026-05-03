package deghat.farhad.cinepulse.feature.moviedetail.presentation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
internal fun MovieDetailScreen(
    uiState: MovieDetailUiState,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    when {
        uiState.isLoading -> MovieDetailLoadingState(modifier = modifier)
        uiState.errorMessage != null -> MovieDetailErrorState(
            errorMessage = uiState.errorMessage,
            onRetry = onRetry,
            modifier = modifier
        )
        uiState.movieDetail != null -> MovieDetailContent(
            movieDetail = uiState.movieDetail,
            modifier = modifier
        )
    }
}
