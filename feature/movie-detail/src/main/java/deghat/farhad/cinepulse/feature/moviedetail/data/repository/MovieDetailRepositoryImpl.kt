package deghat.farhad.cinepulse.feature.moviedetail.data.repository

import deghat.farhad.cinepulse.feature.moviedetail.data.mapper.toDomain
import deghat.farhad.cinepulse.feature.moviedetail.data.remote.TmdbMovieDetailApi
import deghat.farhad.cinepulse.feature.moviedetail.domain.model.MovieDetail
import deghat.farhad.cinepulse.feature.moviedetail.domain.repository.MovieDetailRepository
import javax.inject.Inject

class MovieDetailRepositoryImpl @Inject constructor(
    private val tmdbMovieDetailApi: TmdbMovieDetailApi
) : MovieDetailRepository {
    override suspend fun getMovieDetail(movieId: Long): MovieDetail =
        tmdbMovieDetailApi.getMovieDetail(movieId).toDomain()
}
