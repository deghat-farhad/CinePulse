package deghat.farhad.cinepulse.core.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = Signal300,
    secondary = Gold500,
    background = Ink900,
    surface = Ink700
)

private val LightColorScheme = lightColorScheme(
    primary = Signal600,
    secondary = Gold500,
    background = Mist100,
    surface = withe
)

@Composable
fun CinePulseTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = CinePulseTypography,
        content = content
    )
}
