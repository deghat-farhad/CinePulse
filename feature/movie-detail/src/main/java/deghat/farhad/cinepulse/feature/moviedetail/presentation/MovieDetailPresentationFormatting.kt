package deghat.farhad.cinepulse.feature.moviedetail.presentation

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import deghat.farhad.cinepulse.feature.moviedetail.R
import java.text.NumberFormat
import java.util.Locale

internal fun formatCurrency(value: Long): String =
    NumberFormat.getCurrencyInstance(Locale.US).format(value)

internal fun numberFormatter(): NumberFormat = NumberFormat.getIntegerInstance(Locale.US)

@Composable
internal fun placeholder(): String = stringResource(R.string.movie_detail_placeholder)

@Composable
internal fun String?.orPlaceholder(): String = this?.takeIf { it.isNotBlank() } ?: placeholder()
