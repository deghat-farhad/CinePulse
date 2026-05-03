package deghat.farhad.cinepulse.feature.moviedetail.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material3.AssistChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import deghat.farhad.cinepulse.feature.moviedetail.R
import deghat.farhad.cinepulse.feature.moviedetail.domain.model.MovieDetail

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun MovieDetailGenreSection(
    movieDetail: MovieDetail
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = stringResource(R.string.movie_detail_genres_label),
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold
        )

        if (movieDetail.genres.isEmpty()) {
            Text(
                text = placeholder(),
                style = MaterialTheme.typography.bodyMedium
            )
        } else {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                movieDetail.genres.forEach { genre ->
                    AssistChip(
                        onClick = {},
                        label = { Text(genre.name) }
                    )
                }
            }
        }
    }
}
