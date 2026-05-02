package deghat.farhad.cinepulse.feature.movielist.domain.usecase

import deghat.farhad.cinepulse.feature.movielist.domain.model.MovieGenre
import deghat.farhad.cinepulse.feature.movielist.domain.repository.MovieListRepository
import javax.inject.Inject

class GetMovieGenresUseCase @Inject constructor(
    private val movieListRepository: MovieListRepository
) {
    suspend operator fun invoke(): List<MovieGenre> = movieListRepository.getMovieGenres()
}
