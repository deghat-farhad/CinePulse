package deghat.farhad.cinepulse.feature.movielist.domain.model

data class TrendingMovie(
    val id: Long,
    val title: String,
    val posterPath: String?,
    val genreIds: List<Int>,
    val popularity: Double,
    val releaseDate: String?
)
