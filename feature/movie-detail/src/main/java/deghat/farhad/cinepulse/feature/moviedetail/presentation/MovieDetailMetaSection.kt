package deghat.farhad.cinepulse.feature.moviedetail.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import deghat.farhad.cinepulse.feature.moviedetail.R
import deghat.farhad.cinepulse.feature.moviedetail.domain.model.MovieDetail
import java.util.Locale

@Composable
internal fun MovieDetailMetaSection(
    movieDetail: MovieDetail
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        DetailField(
            label = stringResource(R.string.movie_detail_release_date_label),
            value = movieDetail.releaseDate.orPlaceholder()
        )
        DetailField(
            label = stringResource(R.string.movie_detail_runtime_label),
            value = movieDetail.runtimeMinutes?.let { minutes ->
                stringResource(R.string.movie_detail_runtime_value, minutes)
            } ?: placeholder()
        )
        DetailField(
            label = stringResource(R.string.movie_detail_status_label),
            value = movieDetail.status.orPlaceholder()
        )
        DetailField(
            label = stringResource(R.string.movie_detail_vote_average_label),
            value = String.format(Locale.US, "%.1f", movieDetail.voteAverage)
        )
        DetailField(
            label = stringResource(R.string.movie_detail_vote_count_label),
            value = numberFormatter().format(movieDetail.voteCount)
        )
        DetailField(
            label = stringResource(R.string.movie_detail_budget_label),
            value = movieDetail.budget?.let(::formatCurrency) ?: placeholder()
        )
        DetailField(
            label = stringResource(R.string.movie_detail_revenue_label),
            value = movieDetail.revenue?.let(::formatCurrency) ?: placeholder()
        )
    }
}
