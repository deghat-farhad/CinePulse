package deghat.farhad.cinepulse.feature.moviedetail.data.remote.dto

import deghat.farhad.cinepulse.core.network.remote.dto.MovieGenreDto
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MovieDetailDto(
    val id: Long,
    val title: String,
    val tagline: String? = null,
    val overview: String? = null,
    val budget: Long = 0L,
    @SerialName("imdb_id") val imdbId: String? = null,
    @SerialName("poster_path") val posterPath: String? = null,
    @SerialName("backdrop_path") val backdropPath: String? = null,
    @SerialName("vote_average") val voteAverage: Double = 0.0,
    val revenue: Long = 0L,
    @SerialName("runtime") val runtimeMinutes: Int? = null,
    val genres: List<MovieGenreDto> = emptyList(),
    @SerialName("vote_count") val voteCount: Int = 0,
    val status: String? = null,
    @SerialName("release_date") val releaseDate: String? = null
)
