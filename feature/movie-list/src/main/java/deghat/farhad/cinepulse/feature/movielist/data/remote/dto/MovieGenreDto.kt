package deghat.farhad.cinepulse.feature.movielist.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class MovieGenreDto(
    val id: Int,
    val name: String
)
