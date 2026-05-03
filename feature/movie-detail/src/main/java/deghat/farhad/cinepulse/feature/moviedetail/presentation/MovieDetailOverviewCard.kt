package deghat.farhad.cinepulse.feature.moviedetail.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import deghat.farhad.cinepulse.feature.moviedetail.domain.model.MovieDetail

@Composable
internal fun MovieDetailOverviewCard(
    movieDetail: MovieDetail,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        MovieDetailPoster(movieDetail = movieDetail)

        Card {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                movieDetail.tagline?.takeIf { it.isNotBlank() }?.let { tagline ->
                    Text(
                        text = tagline,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                movieDetail.description?.takeIf { it.isNotBlank() }?.let { description ->
                    Text(
                        text = description,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }

                MovieDetailMetaSection(movieDetail = movieDetail)
                MovieDetailGenreSection(movieDetail = movieDetail)
                MovieDetailImdbButton(movieDetail = movieDetail)
            }
        }
    }
}
