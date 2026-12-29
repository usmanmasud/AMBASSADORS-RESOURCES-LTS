@file:OptIn(ExperimentalTextApi::class)

package ng.com.ambassadorsresourcesltd

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val Indigo = Color(0xFF23286B)
val Deep = Color(0xFF171B4D)
val Pale = Color(0xFFE6E8FA)
val Orange = Color(0xFFF4623A)
val Ink = Color(0xFF16183A)

private fun grotesk(weight: FontWeight) = Font(
    R.font.familjen_grotesk,
    weight,
    variationSettings = FontVariation.Settings(FontVariation.weight(weight.weight)),
)

private val Grotesk = FontFamily(grotesk(FontWeight.Normal), grotesk(FontWeight.SemiBold), grotesk(FontWeight.Bold))

private fun style(size: Int, line: Int, weight: FontWeight = FontWeight.Normal) =
    TextStyle(fontFamily = Grotesk, fontSize = size.sp, lineHeight = line.sp, fontWeight = weight)

@Composable
fun AppTheme(content: @Composable () -> Unit) = MaterialTheme(
    colorScheme = lightColorScheme(
        primary = Indigo,
        onPrimary = Color.White,
        background = Color.White,
        onBackground = Ink,
        surface = Color.White,
        onSurface = Ink,
        onSurfaceVariant = Color(0xFF4A4D73),
        surfaceContainer = Color.White,
        outline = Color(0xFF7478A0),
    ),
    typography = Typography(
        headlineLarge = style(34, 37, FontWeight.Bold),
        headlineMedium = style(29, 33, FontWeight.Bold),
        titleLarge = style(20, 25, FontWeight.Bold),
        bodyLarge = style(17, 26),
        bodySmall = style(14, 19),
        labelLarge = style(17, 22, FontWeight.SemiBold),
    ),
    content = content,
)
