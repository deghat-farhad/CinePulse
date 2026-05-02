package deghat.farhad.cinepulse.feature.movielist.presentation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
internal fun MovieListContent(
    uiState: MovieListUiState,
    onMovieSelected: (Long) -> Unit,
    onOpenControls: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            MovieListTopBar(
                uiState = uiState,
                onOpenControls = onOpenControls
            )
        }
    ) { innerPadding ->
        if (uiState.movies.isEmpty()) {
            MovieListEmptyState(
                uiState = uiState,
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
            )
        } else {
            MovieListResults(
                uiState = uiState,
                innerPadding = innerPadding,
                onMovieSelected = onMovieSelected
            )
        }
    }
}
