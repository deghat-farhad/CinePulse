package deghat.farhad.cinepulse.feature.moviedetail.presentation

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import deghat.farhad.cinepulse.feature.moviedetail.R
import deghat.farhad.cinepulse.feature.moviedetail.domain.model.MovieDetail

private const val TmdbImageBaseUrl = "https://image.tmdb.org/t/p/w780"

@Composable
internal fun MovieDetailPoster(
    movieDetail: MovieDetail,
    modifier: Modifier = Modifier
) {
    movieDetail.imagePath?.let { imagePath ->
        AsyncImage(
            model = "$TmdbImageBaseUrl$imagePath",
            contentDescription = stringResource(
                R.string.movie_detail_poster_content_description,
                movieDetail.title
            ),
            modifier = modifier
                .fillMaxWidth()
                .heightIn(min = 220.dp, max = 420.dp)
        )
    }
}
