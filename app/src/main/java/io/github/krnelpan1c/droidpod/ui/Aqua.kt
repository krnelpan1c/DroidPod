package io.github.krnelpan1c.droidpod.ui

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.drawscope.DrawScope

// Both profiles span the entire control, including the thin edges of the recessed slot.
private val silverTrack = Brush.verticalGradient(
    0f to Color(0xFF989CA1),
    0.09f to Color(0xFFD7D9DC),
    0.23f to Color(0xFFF8F8F8),
    0.39f to Color.White,
    0.52f to Color(0xFFDFE0E3),
    0.78f to Color(0xFFFDFDFD),
    0.9f to Color.White,
    1f to Color(0xFFAAADB1),
)

private val blueGlass = Brush.verticalGradient(
    0f to Color(0xFF155D99),
    0.09f to Color(0xFF408DD0),
    0.22f to Color(0xFFA7DFFF),
    0.38f to Color(0xFF76BFF6),
    0.55f to Color(0xFF459AE0),
    0.89f to Color(0xFF99D9FF),
    1f to Color(0xFF5199CB),
)

internal fun DrawScope.drawAquaBar(fraction: Float, ribbed: Boolean) {
    val shadowHeight = size.height * 0.18f
    drawRect(
        Brush.verticalGradient(
            listOf(Color(0x40212A34), Color.Transparent),
            startY = size.height,
            endY = size.height + shadowHeight,
        ),
        Offset(0f, size.height),
        Size(size.width, shadowHeight),
    )
    drawRect(silverTrack)
    val width = size.width * fraction.coerceIn(0f, 1f)
    if (width <= 0f) return
    val filled = Size(width, size.height)
    drawRect(blueGlass, size = filled)
    if (ribbed) {
        // Anchor the fluting to the left so it stays still as the playhead advances.
        val bands = Brush.horizontalGradient(
            0f to Color(0x24074C9C),
            0.5f to Color(0x28FFFFFF),
            1f to Color(0x24074C9C),
            endX = size.height * 0.64f,
            tileMode = TileMode.Repeated,
        )
        drawRect(bands, size = filled)
    }
    if (width < size.width) {
        val edge = minOf(size.height * 0.06f, size.width - width)
        drawRect(Color(0xAAFFFFFF), Offset(width, 0f), Size(edge, size.height))
    }
}

private val batteryFrame = Brush.verticalGradient(
    0f to Color(0xFF42545F),
    0.26f to Color(0xFFB3BEC5),
    0.52f to Color(0xFF798891),
    1f to Color(0xFF35434C),
)

private val batteryGreen = Brush.verticalGradient(
    0f to Color(0xFF076139),
    0.26f to Color(0xFFA2F5B5),
    0.44f to Color(0xFF36CE71),
    0.56f to Color(0xFF079349),
    0.84f to Color(0xFF00693B),
    1f to Color(0xFF004721),
)

private val batteryRed = Brush.verticalGradient(
    0f to Color(0xFF922517),
    0.26f to Color(0xFFFFB19A),
    0.56f to Color(0xFFE83822),
    1f to Color(0xFF881408),
)

internal fun DrawScope.drawAquaBattery(body: Size, level: Float, charging: Boolean) {
    val inset = body.height * 0.1f
    val interior = Size(body.width - 2 * inset, body.height - 2 * inset)
    drawRect(batteryFrame, Offset(body.width, body.height * 0.3f), Size(size.width - body.width, body.height * 0.4f))
    drawRoundRect(batteryFrame, size = body, cornerRadius = CornerRadius(inset * 1.4f))
    drawRect(silverTrack, Offset(inset, inset), interior)
    drawRect(
        if (!charging && level < 0.2f) batteryRed else batteryGreen,
        Offset(inset, inset),
        Size(interior.width * level.coerceIn(0f, 1f), interior.height),
    )
}

internal val aquaScrollTrack = Brush.horizontalGradient(
    listOf(Color(0xFFB5C1CB), Color(0xFFF5F7F9), Color(0xFFD3DCE3)),
)
internal val aquaScrollThumb = Brush.horizontalGradient(
    listOf(Color(0xFF296BA2), Color(0xFF95D6FF), Color(0xFF4C9FDD), Color(0xFF26679E)),
)
