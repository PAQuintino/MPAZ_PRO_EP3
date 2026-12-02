package cl.mpazpro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import cl.mpazpro.ui.MpazApp
import cl.mpazpro.ui.theme.MpazTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MpazTheme { MpazApp() } }
    }
}
