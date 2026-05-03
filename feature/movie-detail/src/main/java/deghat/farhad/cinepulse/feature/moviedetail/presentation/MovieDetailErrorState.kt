package deghat.farhad.cinepulse.feature.moviedetail.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import deghat.farhad.cinepulse.feature.moviedetail.R

@Composable
internal fun MovieDetailErrorState(
    errorMessage: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = stringResource(R.string.movie_detail_error_title),
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = errorMessage.ifBlank { stringResource(R.string.movie_detail_error_fallback) },
            style = MaterialTheme.typography.bodyLarge
        )
        Button(onClick = onRetry) {
            Text(stringResource(R.string.movie_detail_retry))
        }
    }
}
