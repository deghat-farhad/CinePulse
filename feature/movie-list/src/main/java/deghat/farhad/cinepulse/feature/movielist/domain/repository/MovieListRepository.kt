package deghat.farhad.cinepulse.feature.movielist.domain.repository

import deghat.farhad.cinepulse.feature.movielist.domain.model.MovieGenre
import deghat.farhad.cinepulse.feature.movielist.domain.model.TrendingMovie

interface MovieListRepository {
    suspend fun getMovieGenres(): List<MovieGenre>
    suspend fun getWeeklyTrendingTop100(): List<TrendingMovie>
}
