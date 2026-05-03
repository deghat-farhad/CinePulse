package deghat.farhad.cinepulse.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import deghat.farhad.cinepulse.feature.moviedetail.presentation.MovieDetailRoute
import deghat.farhad.cinepulse.feature.moviedetail.presentation.movieDetailRoute
import deghat.farhad.cinepulse.feature.moviedetail.presentation.movieIdArgument
import deghat.farhad.cinepulse.feature.movielist.presentation.MovieListRoute

private const val movieListRoute = "movie-list"

@Composable
fun CinePulseNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = movieListRoute,
        modifier = modifier
    ) {
        composable(route = movieListRoute) {
            MovieListRoute(
                onMovieSelected = { movieId ->
                    navController.navigate("$movieDetailRoute/$movieId")
                }
            )
        }

        composable(
            route = "$movieDetailRoute/{$movieIdArgument}",
            arguments = listOf(
                navArgument(movieIdArgument) {
                    type = NavType.LongType
                }
            )
        ) {
            MovieDetailRoute()
        }
    }
}
