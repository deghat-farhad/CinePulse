package deghat.farhad.cinepulse.feature.movielist.domain.model

data class MovieListQuery(
    val genreId: Int? = null,
    val sortField: MovieListSortField = MovieListSortField.POPULARITY,
    val sortDirection: SortDirection = SortDirection.DESCENDING
)
