package deghat.farhad.cinepulse.feature.moviedetail.domain.model

import deghat.farhad.cinepulse.core.model.MovieGenre

data class MovieDetail(
    val id: Long,
    val title: String,
    val tagline: String?,
    val description: String?,
    val budget: Long?,
    val imdbUrl: String?,
    val imagePath: String?,
    val voteAverage: Double,
    val revenue: Long?,
    val runtimeMinutes: Int?,
    val genres: List<MovieGenre>,
    val voteCount: Int,
    val status: String?,
    val releaseDate: String?
)
