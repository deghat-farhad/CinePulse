package deghat.farhad.cinepulse.feature.moviedetail.domain.usecase

import deghat.farhad.cinepulse.feature.moviedetail.domain.model.MovieDetail
import deghat.farhad.cinepulse.feature.moviedetail.domain.repository.MovieDetailRepository
import javax.inject.Inject

class GetMovieDetailUseCase @Inject constructor(
    private val movieDetailRepository: MovieDetailRepository
) {
    suspend operator fun invoke(movieId: Long): MovieDetail =
        movieDetailRepository.getMovieDetail(movieId)
}
