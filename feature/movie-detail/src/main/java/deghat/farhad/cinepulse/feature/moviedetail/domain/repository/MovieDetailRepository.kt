package deghat.farhad.cinepulse.feature.moviedetail.domain.repository

import deghat.farhad.cinepulse.feature.moviedetail.domain.model.MovieDetail

interface MovieDetailRepository {
    suspend fun getMovieDetail(movieId: Long): MovieDetail
}
