package deghat.farhad.cinepulse.feature.movielist.domain.repository

import deghat.farhad.cinepulse.feature.movielist.domain.model.TrendingMovie

interface MovieListRepository {
    suspend fun getWeeklyTrendingTop100(): List<TrendingMovie>
}
