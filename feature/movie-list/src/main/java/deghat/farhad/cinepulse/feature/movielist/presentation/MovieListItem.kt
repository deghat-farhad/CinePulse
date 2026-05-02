package deghat.farhad.cinepulse.feature.movielist.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import deghat.farhad.cinepulse.feature.movielist.R
import deghat.farhad.cinepulse.feature.movielist.domain.model.TrendingMovie
import java.text.NumberFormat
import java.util.Locale

private const val TmdbPosterBaseUrl = "https://image.tmdb.org/t/p/w342"

@Composable
internal fun MovieListItem(
    movie: TrendingMovie,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            AsyncImage(
                model = movie.posterPath?.let { posterPath ->
                    "$TmdbPosterBaseUrl$posterPath"
                },
                contentDescription = stringResource(
                    R.string.movie_list_poster_content_description,
                    movie.title
                ),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .width(88.dp)
                    .aspectRatio(2f / 3f)
                    .clip(RoundedCornerShape(12.dp))
            )

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = movie.title,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = movieGenreText(movie),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = stringResource(
                        R.string.movie_list_release_date,
                        movie.releaseDate ?: stringResource(R.string.movie_list_release_date_unknown)
                    ),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = stringResource(
                        R.string.movie_list_popularity_score,
                        popularityText(movie.popularity)
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun movieGenreText(movie: TrendingMovie): String {
    val separator = stringResource(R.string.movie_list_genre_separator)
    return movie.genres
        .map { genre -> genre.name }
        .takeIf { genres -> genres.isNotEmpty() }
        ?.joinToString(separator = separator)
        ?: stringResource(R.string.movie_list_genres_unknown)
}

private fun popularityText(popularity: Double): String =
    NumberFormat.getNumberInstance(Locale.getDefault()).apply {
        maximumFractionDigits = 0
    }.format(popularity)
