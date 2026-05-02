package deghat.farhad.cinepulse.feature.movielist.data.mapper

import deghat.farhad.cinepulse.feature.movielist.data.remote.dto.TrendingMovieDto
import deghat.farhad.cinepulse.feature.movielist.domain.model.MovieGenre
import deghat.farhad.cinepulse.feature.movielist.domain.model.TrendingMovie

fun TrendingMovieDto.toDomain(
    genreById: Map<Int, MovieGenre>
): TrendingMovie = TrendingMovie(
    id = id,
    title = title,
    posterPath = posterPath,
    genres = genreIds.mapNotNull(genreById::get),
    popularity = popularity,
    releaseDate = releaseDate
)
