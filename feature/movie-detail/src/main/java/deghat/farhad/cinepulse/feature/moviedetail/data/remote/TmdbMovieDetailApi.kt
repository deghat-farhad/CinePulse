package deghat.farhad.cinepulse.feature.moviedetail.data.remote

import deghat.farhad.cinepulse.feature.moviedetail.data.remote.dto.MovieDetailDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface TmdbMovieDetailApi {
    @GET("movie/{movie_id}")
    suspend fun getMovieDetail(
        @Path("movie_id") movieId: Long,
        @Query("language") language: String = "en-US"
    ): MovieDetailDto
}
