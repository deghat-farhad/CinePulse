package deghat.farhad.cinepulse.feature.moviedetail.data.mapper

import deghat.farhad.cinepulse.core.network.mapper.toDomain
import deghat.farhad.cinepulse.feature.moviedetail.data.remote.dto.MovieDetailDto
import deghat.farhad.cinepulse.feature.moviedetail.domain.model.MovieDetail

fun MovieDetailDto.toDomain(): MovieDetail = MovieDetail(
    id = id,
    title = title,
    tagline = tagline,
    description = overview,
    budget = budget.takeIf { it > 0L },
    imdbUrl = imdbId?.let { imdbId -> "https://www.imdb.com/title/$imdbId/" },
    imagePath = posterPath ?: backdropPath,
    voteAverage = voteAverage,
    revenue = revenue.takeIf { it > 0L },
    runtimeMinutes = runtimeMinutes,
    genres = genres.map { genre -> genre.toDomain() },
    voteCount = voteCount,
    status = status,
    releaseDate = releaseDate
)
