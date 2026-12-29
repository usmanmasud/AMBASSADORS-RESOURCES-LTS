package ng.com.ambassadorsresourcesltd

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

val ButtonShape = RoundedCornerShape(4.dp)

@Composable
fun HomeScreen(onStart: (hiring: Boolean) -> Unit) {
    val type = MaterialTheme.typography
    val context = LocalContext.current
    Column(
        Modifier
            .fillMaxSize()
            .background(Color.White)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState()),
    ) {
        Row(
            Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Image(painterResource(R.drawable.logo), null, Modifier.size(36.dp).background(Indigo).scale(1.5f))
            Text("Ambassadors Resources", style = type.titleLarge, color = Ink)
        }

        Box(Modifier.fillMaxWidth().background(Indigo), Alignment.Center) {
            Cloth(Modifier.widthIn(max = 640.dp))
        }

        Band(Pale, gap = 16) {
            Text(
                "Find the right people.\nFind the right work.",
                Modifier.semantics { heading() },
                style = type.headlineLarge,
            )
            Text(
                "We connect businesses, organisations and individuals across Nigeria with skilled people, professional services and opportunities.",
                style = type.bodyLarge,
            )
            StartButtons(onStart)
        }

        Band(Color.White) {
            Heading("What we help with")
            services.forEach { (title, text) -> Item(title, text) }
        }

        Band(Indigo, Color.White) {
            Heading("How it works")
            steps.forEachIndexed { i, (title, text) ->
                Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
                    Text("${i + 1}", Modifier.widthIn(min = 26.dp), color = Orange, style = type.headlineLarge)
                    Item(title, text)
                }
            }
        }

        Band(Orange) {
            Heading("Starting in Nigeria, building for Africa")
            Text(
                "Good people and good work often miss each other because nobody made the introduction. We are using technology to fix that at home first, then country by country across the continent.",
                style = type.bodyLarge,
            )
        }

        Band(Color.White) {
            Heading("Ready to start?")
            StartButtons(onStart)
            TextButton(
                {
                    try {
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(PRIVACY_URL)))
                    } catch (_: ActivityNotFoundException) {
                        Toast.makeText(context, PRIVACY_URL, Toast.LENGTH_LONG).show()
                    }
                },
                shape = ButtonShape,
                contentPadding = PaddingValues(0.dp),
            ) { Text("Privacy policy") }
        }
    }
}

@Composable
private fun StartButtons(onStart: (Boolean) -> Unit) {
    val padding = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
    Row(Modifier.padding(top = 4.dp).height(IntrinsicSize.Min), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        val size = Modifier.weight(1f).heightIn(min = 54.dp).fillMaxHeight()
        Button({ onStart(true) }, size, shape = ButtonShape, contentPadding = padding) {
            Text("I need someone", textAlign = TextAlign.Center)
        }
        OutlinedButton(
            { onStart(false) }, size,
            shape = ButtonShape, border = BorderStroke(2.dp, Indigo), contentPadding = padding,
        ) {
            Text("I offer skills", color = Indigo, textAlign = TextAlign.Center)
        }
    }
}

@Composable
private fun Band(color: Color, textColor: Color = Ink, gap: Int = 24, content: @Composable ColumnScope.() -> Unit) {
    Surface(Modifier.fillMaxWidth(), color = color, contentColor = textColor) {
        Box(contentAlignment = Alignment.TopCenter) {
            Column(
                Modifier.widthIn(max = 640.dp).fillMaxWidth().padding(horizontal = 20.dp, vertical = 32.dp),
                verticalArrangement = Arrangement.spacedBy(gap.dp),
                content = content,
            )
        }
    }
}

@Composable
private fun Heading(text: String) =
    Text(text, Modifier.semantics { heading() }, style = MaterialTheme.typography.headlineMedium)

@Composable
private fun Item(title: String, text: String) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(title, style = MaterialTheme.typography.titleLarge)
        Text(text, style = MaterialTheme.typography.bodyLarge)
    }
}
