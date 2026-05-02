package deghat.farhad.cinepulse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import dagger.hilt.android.AndroidEntryPoint
import deghat.farhad.cinepulse.core.designsystem.theme.CinePulseTheme
import deghat.farhad.cinepulse.navigation.CinePulseNavHost

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CinePulseTheme {
                Scaffold(modifier = Modifier) { innerPadding ->
                    CinePulseNavHost(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
