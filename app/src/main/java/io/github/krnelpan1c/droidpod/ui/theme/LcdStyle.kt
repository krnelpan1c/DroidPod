package io.github.krnelpan1c.droidpod.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import io.github.krnelpan1c.droidpod.R
import io.github.krnelpan1c.droidpod.settings.SystemStyle

/** How the screen is drawn. Case and wheel colors live in [PodColors]. */
@Immutable
data class LcdStyle(
    /** Monochrome LCD: one ink color, flat fills, square bars, pixel font, no artwork. */
    val retro: Boolean,
    val screen: Brush,
    val text: Color,
    val secondaryText: Color,
    val highlight: Brush,
    val highlightText: Color,
    val status: Brush,
    val divider: Color,
    val fill: Brush,
    val font: FontFamily,
) {
    val showArt: Boolean get() = !retro
}

/** Chicago Kare by Duane King (MIT): a faithful outline of the 1984 Chicago bitmap font. */
private val ChicagoKare = FontFamily(Font(R.font.chicago_kare))

private val Ink = Color(0xFF26261F)
private val RetroLcd = Color(0xFFC5C5BE)

fun lcdStyle(style: SystemStyle): LcdStyle = when (style) {
    SystemStyle.Classic -> LcdStyle(
        retro = false,
        screen = Brush.linearGradient(listOf(Color.White, Color(0xFFF8F8FA), Color(0xFFEEEEF2))),
        text = Color.Black,
        secondaryText = Color(0xFF434D57),
        highlight = Brush.verticalGradient(
            0f to Color(0xFF246CA6),
            0.055f to Color(0xFF67ACDC),
            0.15f to Color(0xFF5099CE),
            0.93f to Color(0xFF276DAA),
            1f to Color(0xFF15538D),
        ),
        highlightText = Color.White,
        status = Brush.verticalGradient(
            0f to Color.White,
            0.48f to Color(0xFFEEF3F6),
            0.92f to Color(0xFFC7D6E1),
            1f to Color(0xFFADBECA),
        ),
        divider = Color(0xFF758A9B),
        fill = Brush.verticalGradient(
            0f to Color(0xFF1A679E),
            0.12f to Color(0xFF87D0FA),
            0.52f to Color(0xFF439FDE),
            1f to Color(0xFF1567A5),
        ),
        font = FontFamily.SansSerif,
    )
    SystemStyle.Retro -> LcdStyle(
        retro = true,
        screen = SolidColor(RetroLcd),
        text = Ink,
        secondaryText = Ink,
        highlight = SolidColor(Ink),
        highlightText = RetroLcd,
        status = SolidColor(RetroLcd),
        divider = Ink,
        fill = SolidColor(Ink),
        font = ChicagoKare,
    )
}

val LocalLcdStyle = staticCompositionLocalOf { lcdStyle(SystemStyle.Classic) }
