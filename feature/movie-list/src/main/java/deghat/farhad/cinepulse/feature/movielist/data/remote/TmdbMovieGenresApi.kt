package deghat.farhad.cinepulse.feature.movielist.data.remote

import deghat.farhad.cinepulse.feature.movielist.data.remote.dto.MovieGenresResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface TmdbMovieGenresApi {
    @GET("genre/movie/list")
    suspend fun getMovieGenres(
        @Query("language") language: String = "en-US"
    ): MovieGenresResponseDto
}
