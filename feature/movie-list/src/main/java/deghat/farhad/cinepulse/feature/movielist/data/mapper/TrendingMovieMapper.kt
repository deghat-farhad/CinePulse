package deghat.farhad.cinepulse.feature.movielist.data.mapper

import deghat.farhad.cinepulse.feature.movielist.data.remote.dto.TrendingMovieDto
import deghat.farhad.cinepulse.feature.movielist.domain.model.TrendingMovie

fun TrendingMovieDto.toDomain(): TrendingMovie = TrendingMovie(
    id = id,
    title = title,
    posterPath = posterPath,
    genreIds = genreIds,
    popularity = popularity,
    releaseDate = releaseDate
)
