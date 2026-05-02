package deghat.farhad.cinepulse.feature.movielist.presentation

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import deghat.farhad.cinepulse.feature.movielist.R
import deghat.farhad.cinepulse.feature.movielist.domain.model.MovieListSortField
import deghat.farhad.cinepulse.feature.movielist.domain.model.SortDirection

@Composable
internal fun sortFieldLabel(sortField: MovieListSortField): String =
    when (sortField) {
        MovieListSortField.POPULARITY -> stringResource(R.string.movie_list_sort_popularity)
        MovieListSortField.TITLE -> stringResource(R.string.movie_list_sort_title)
        MovieListSortField.RELEASE_DATE -> stringResource(R.string.movie_list_sort_release_date)
    }

@Composable
internal fun sortDirectionLabel(sortDirection: SortDirection): String =
    when (sortDirection) {
        SortDirection.ASCENDING -> stringResource(R.string.movie_list_order_ascending)
        SortDirection.DESCENDING -> stringResource(R.string.movie_list_order_descending)
    }

@Composable
internal fun selectedGenreLabel(uiState: MovieListUiState): String =
    uiState.availableGenres.firstOrNull { genre -> genre.id == uiState.query.genreId }?.name
        ?: stringResource(R.string.movie_list_all_genres)

@Composable
internal fun movieListSummaryText(uiState: MovieListUiState): String =
    stringResource(
        R.string.movie_list_summary,
        uiState.movies.size,
        selectedGenreLabel(uiState),
        sortFieldLabel(uiState.query.sortField),
        sortDirectionLabel(uiState.query.sortDirection)
    )
