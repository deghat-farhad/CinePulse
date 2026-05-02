package deghat.farhad.cinepulse.feature.movielist.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import deghat.farhad.cinepulse.feature.movielist.R
import deghat.farhad.cinepulse.feature.movielist.domain.model.MovieListSortField
import deghat.farhad.cinepulse.feature.movielist.domain.model.SortDirection

@Composable
internal fun MovieListControlsSheet(
    uiState: MovieListUiState,
    onGenreSelected: (Int?) -> Unit,
    onSortFieldSelected: (MovieListSortField) -> Unit,
    onSortDirectionSelected: (SortDirection) -> Unit
) {
    var genreMenuExpanded by remember { mutableStateOf(false) }
    var sortMenuExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 24.dp, end = 24.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = stringResource(R.string.movie_list_controls_title),
            style = MaterialTheme.typography.headlineSmall
        )

        MenuControl(
            label = stringResource(R.string.movie_list_genre_label),
            value = selectedGenreLabel(uiState),
            expanded = genreMenuExpanded,
            onExpandedChange = { genreMenuExpanded = it },
            menuContent = {
                DropdownMenuItem(
                    text = { Text(stringResource(R.string.movie_list_all_genres)) },
                    onClick = {
                        genreMenuExpanded = false
                        onGenreSelected(null)
                    }
                )

                uiState.availableGenres.forEach { genre ->
                    DropdownMenuItem(
                        text = { Text(genre.name) },
                        onClick = {
                            genreMenuExpanded = false
                            onGenreSelected(genre.id)
                        }
                    )
                }
            }
        )

        MenuControl(
            label = stringResource(R.string.movie_list_sort_by_label),
            value = sortFieldLabel(uiState.query.sortField),
            expanded = sortMenuExpanded,
            onExpandedChange = { sortMenuExpanded = it },
            menuContent = {
                MovieListSortField.entries.forEach { sortField ->
                    DropdownMenuItem(
                        text = { Text(sortFieldLabel(sortField)) },
                        onClick = {
                            sortMenuExpanded = false
                            onSortFieldSelected(sortField)
                        }
                    )
                }
            }
        )

        OrderToggle(
            label = stringResource(R.string.movie_list_order_label),
            sortDirection = uiState.query.sortDirection,
            onToggle = {
                onSortDirectionSelected(
                    if (uiState.query.sortDirection == SortDirection.ASCENDING) {
                        SortDirection.DESCENDING
                    } else {
                        SortDirection.ASCENDING
                    }
                )
            }
        )
    }
}
