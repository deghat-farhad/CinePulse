package deghat.farhad.cinepulse.feature.moviedetail.presentation

import deghat.farhad.cinepulse.feature.moviedetail.domain.model.MovieDetail

data class MovieDetailUiState(
    val isLoading: Boolean = true,
    val movieDetail: MovieDetail? = null,
    val errorMessage: String? = null
)
