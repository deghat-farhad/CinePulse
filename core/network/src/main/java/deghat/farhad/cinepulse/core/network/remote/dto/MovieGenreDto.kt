package deghat.farhad.cinepulse.core.network.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class MovieGenreDto(
    val id: Int,
    val name: String
)
