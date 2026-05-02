package deghat.farhad.cinepulse.feature.movielist.domain.usecase

import deghat.farhad.cinepulse.feature.movielist.domain.model.MovieListQuery
import deghat.farhad.cinepulse.feature.movielist.domain.model.MovieListSortField
import deghat.farhad.cinepulse.feature.movielist.domain.model.SortDirection
import deghat.farhad.cinepulse.feature.movielist.domain.model.TrendingMovie
import deghat.farhad.cinepulse.feature.movielist.domain.repository.MovieListRepository

class GetMovieListUseCase(
    private val movieListRepository: MovieListRepository
) {
    suspend operator fun invoke(
        query: MovieListQuery = MovieListQuery()
    ): List<TrendingMovie> {
        val movies = movieListRepository.getWeeklyTrendingTop100()

        val filteredMovies = if (query.genreId == null) {
            movies
        } else {
            movies.filter { movie ->
                query.genreId in movie.genreIds
            }
        }

        val sortedMovies = when (query.sortField) {
            MovieListSortField.POPULARITY -> filteredMovies.sortedBy { movie -> movie.popularity }
            MovieListSortField.TITLE -> filteredMovies.sortedBy { movie -> movie.title.lowercase() }
            MovieListSortField.RELEASE_DATE -> filteredMovies.sortedBy { movie -> movie.releaseDate.orEmpty() }
        }

        return when (query.sortDirection) {
            SortDirection.ASCENDING -> sortedMovies
            SortDirection.DESCENDING -> sortedMovies.reversed()
        }
    }
}
