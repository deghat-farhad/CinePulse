package deghat.farhad.cinepulse.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import deghat.farhad.cinepulse.feature.movielist.presentation.MovieListRoute

@Composable
fun CinePulseNavHost(modifier: Modifier = Modifier) {
    MovieListRoute(
        onMovieSelected = {},
        modifier = modifier
    )
}
