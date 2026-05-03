package deghat.farhad.cinepulse.feature.movielist.data.remote.dto

import deghat.farhad.cinepulse.core.network.remote.dto.MovieGenreDto
import kotlinx.serialization.Serializable

@Serializable
data class MovieGenresResponseDto(
    val genres: List<MovieGenreDto> = emptyList()
)
