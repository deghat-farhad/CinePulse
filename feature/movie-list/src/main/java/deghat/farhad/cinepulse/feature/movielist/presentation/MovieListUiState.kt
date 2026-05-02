package deghat.farhad.cinepulse.feature.movielist.presentation

import deghat.farhad.cinepulse.feature.movielist.domain.model.MovieListQuery
import deghat.farhad.cinepulse.feature.movielist.domain.model.MovieGenre
import deghat.farhad.cinepulse.feature.movielist.domain.model.TrendingMovie

data class MovieListUiState(
    val isLoading: Boolean = true,
    val movies: List<TrendingMovie> = emptyList(),
    val availableGenres: List<MovieGenre> = emptyList(),
    val query: MovieListQuery = MovieListQuery(),
    val errorMessage: String? = null
)
