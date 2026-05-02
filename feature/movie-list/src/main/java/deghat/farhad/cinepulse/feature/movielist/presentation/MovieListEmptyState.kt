package deghat.farhad.cinepulse.feature.movielist.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import deghat.farhad.cinepulse.feature.movielist.R

@Composable
internal fun MovieListEmptyState(
    uiState: MovieListUiState,
    modifier: Modifier = Modifier
) {
    val isFilteredEmpty = uiState.query.genreId != null

    Column(
        modifier = modifier.padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = if (isFilteredEmpty) {
                stringResource(R.string.movie_list_filtered_empty_title)
            } else {
                stringResource(R.string.movie_list_empty_title)
            },
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = if (isFilteredEmpty) {
                stringResource(
                    R.string.movie_list_filtered_empty_message,
                    selectedGenreLabel(uiState)
                )
            } else {
                stringResource(R.string.movie_list_empty_message)
            },
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
