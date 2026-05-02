package deghat.farhad.cinepulse.feature.movielist.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MovieListRoute(
    onMovieSelected: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Movie List Feature",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = "This module owns trending movie list data, domain, and presentation.",
            style = MaterialTheme.typography.bodyLarge
        )
        Text(
            text = "Navigation to movie detail will be wired in the next task.",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
