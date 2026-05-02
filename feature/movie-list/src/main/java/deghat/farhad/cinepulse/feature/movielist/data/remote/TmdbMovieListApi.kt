package deghat.farhad.cinepulse.feature.movielist.data.remote

import deghat.farhad.cinepulse.feature.movielist.data.remote.dto.TrendingMoviesPageDto
import retrofit2.http.GET
import retrofit2.http.Query

interface TmdbMovieListApi {
    @GET("trending/movie/week")
    suspend fun getWeeklyTrendingMovies(
        @Query("page") page: Int,
        @Query("language") language: String = "en-US"
    ): TrendingMoviesPageDto
}
