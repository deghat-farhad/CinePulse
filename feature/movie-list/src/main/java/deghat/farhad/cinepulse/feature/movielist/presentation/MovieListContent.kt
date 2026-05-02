package deghat.farhad.cinepulse.feature.movielist.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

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
        LazyColumn(
            modifier = Modifier.padding(innerPadding).fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            itemsIndexed(
                items = uiState.movies,
                key = { index, movie -> "${movie.id}-$index" }
            ) { _, movie ->
                MovieListItem(
                    movie = movie,
                    onClick = { onMovieSelected(movie.id) }
                )
            }
        }
    }
}
