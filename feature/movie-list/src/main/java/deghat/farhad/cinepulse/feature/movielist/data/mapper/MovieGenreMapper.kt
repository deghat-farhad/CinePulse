package deghat.farhad.cinepulse.feature.movielist.data.mapper

import deghat.farhad.cinepulse.feature.movielist.data.remote.dto.MovieGenreDto
import deghat.farhad.cinepulse.core.model.MovieGenre

fun MovieGenreDto.toDomain(): MovieGenre = MovieGenre(
    id = id,
    name = name
)
