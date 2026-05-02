package deghat.farhad.cinepulse.feature.movielist.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import deghat.farhad.cinepulse.feature.movielist.R

@Composable
@OptIn(ExperimentalMaterial3Api::class)
internal fun MovieListTopBar(
    uiState: MovieListUiState,
    onOpenControls: () -> Unit
) {
    TopAppBar(
        title = {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = stringResource(R.string.movie_list_title),
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = movieListSummaryText(uiState),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },
        actions = {
            TextButton(onClick = onOpenControls) {
                Text(stringResource(R.string.movie_list_filter_sort))
            }
        }
    )
}
