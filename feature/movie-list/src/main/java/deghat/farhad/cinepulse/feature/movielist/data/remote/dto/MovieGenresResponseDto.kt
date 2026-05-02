package deghat.farhad.cinepulse.feature.movielist.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class MovieGenresResponseDto(
    val genres: List<MovieGenreDto> = emptyList()
)
