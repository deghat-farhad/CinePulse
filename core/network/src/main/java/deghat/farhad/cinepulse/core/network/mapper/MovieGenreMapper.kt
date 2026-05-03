package deghat.farhad.cinepulse.core.network.mapper

import deghat.farhad.cinepulse.core.model.MovieGenre
import deghat.farhad.cinepulse.core.network.remote.dto.MovieGenreDto

fun MovieGenreDto.toDomain(): MovieGenre = MovieGenre(
    id = id,
    name = name
)
