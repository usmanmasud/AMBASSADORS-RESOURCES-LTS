package ng.com.ambassadorsresourcesltd

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics

private fun circle(x: Int, y: Int, r: Int) = "M${x - r} ${y}a$r $r 0 1 0 ${2 * r} 0a$r $r 0 1 0 ${-2 * r} 0"

// One trade per square, each drawn on a 100 x 100 grid. Same art as the website.
private val trades = listOf(
    "M26 30h48v32H26zM18 70h64M43 39l-7 7 7 7M57 39l7 7-7 7", // laptop
    circle(35, 69, 8) + circle(65, 69, 8) + "M40 62L65 24M60 62L35 24", // scissors
    "M50 34c-8-7-19-8-29-6v39c10-2 21-1 29 6 8-7 19-8 29-6V28c-10-2-21-1-29 6zv39", // book
    "M55 20L30 55h18l-4 26 26-36H52z", // lightning bolt
    "M17 33h38v32H17zM55 43h15l13 12v10H55" + circle(32, 68, 7) + circle(68, 68, 7), // truck
    "M22 76h56M29 68V52M43 68V40M57 68V47M71 68V26", // bar chart
    "M20 36h15l6-9h18l6 9h15v37H20z" + circle(50, 53, 11), // camera
    "M26 47h48v18c0 6-4 10-10 10H36c-6 0-10-4-10-10zM17 47h66M40 37c-5-6 5-8 0-15M58 37c-5-6 5-8 0-15", // pot
    "M30 26h31c8 0 12 5 13 12H30zM42 38h12v40H42z", // hammer
    "M27 72C20 40 42 24 76 25c1 34-17 54-49 47zM22 79l34-34", // leaf
    "M24 43h14l32-17v46L38 57H24zM34 57l5 20h9l-5-18M78 42v14", // megaphone
    "M41 23h18v18h18v18H59v18H41V59H23V41h18z", // medical cross
).map { PathParser().parsePathString(it).toPath() }

private val line = Stroke(3.5f, cap = StrokeCap.Round, join = StrokeJoin.Round)
private val stitch = Stroke(1.6f, cap = StrokeCap.Round, pathEffect = PathEffect.dashPathEffect(floatArrayOf(0.1f, 5f)))

@Composable
fun Cloth(modifier: Modifier = Modifier) {
    Canvas(
        modifier
            .fillMaxWidth()
            .aspectRatio(4f / 3f)
            .semantics { contentDescription = "Indigo patchwork showing twelve trades, from tailoring to software" },
    ) {
        val unit = size.width / 400f
        trades.forEachIndexed { i, art ->
            val accent = i == 4 || i == 10
            val ink = if (accent) Deep else Color.White
            withTransform({
                scale(unit, unit, Offset.Zero)
                translate(i % 4 * 100f, i / 4 * 100f)
            }) {
                drawRect(if (accent) Orange else if (i % 3 == 0) Deep else Indigo, size = Size(100.2f, 100.2f))
                drawRect(ink, Offset(7f, 7f), Size(86f, 86f), style = stitch)
                drawPath(art, ink, style = line)
            }
        }
    }
}
