package ng.com.ambassadorsresourcesltd

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val bars = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        enableEdgeToEdge(statusBarStyle = bars, navigationBarStyle = bars)
        setContent { AppTheme { App() } }
    }
}

@Composable
fun App() {
    var enquiring by rememberSaveable { mutableStateOf(false) }
    var hiring by rememberSaveable { mutableStateOf(true) }

    if (enquiring) {
        BackHandler { enquiring = false }
        EnquiryScreen(hiring, onHiringChange = { hiring = it }, onBack = { enquiring = false })
    } else {
        HomeScreen(onStart = { hiring = it; enquiring = true })
    }
}
