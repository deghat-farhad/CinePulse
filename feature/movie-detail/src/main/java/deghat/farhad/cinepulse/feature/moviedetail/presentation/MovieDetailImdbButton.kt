package deghat.farhad.cinepulse.feature.moviedetail.presentation

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import deghat.farhad.cinepulse.feature.moviedetail.R
import deghat.farhad.cinepulse.feature.moviedetail.domain.model.MovieDetail

@Composable
internal fun MovieDetailImdbButton(
    movieDetail: MovieDetail
) {
    val uriHandler = LocalUriHandler.current

    movieDetail.imdbUrl?.let { imdbUrl ->
        Button(onClick = { uriHandler.openUri(imdbUrl) }) {
            Text(stringResource(R.string.movie_detail_open_imdb))
        }
    }
}
