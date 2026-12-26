package com.android.purebilibili.core.ui

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
<<<<<<< HEAD
=======
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.translate
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
import androidx.compose.ui.graphics.drawscope.DrawScope

/** Mobile playback track geometry, independent of theme, input, or composable layout. */
fun DrawScope.drawMediaProgressTrack(
    progressFraction: Float,
    bufferedFraction: Float,
    trackHeightPx: Float,
    activeColor: Color,
    bufferedColor: Color,
    inactiveColor: Color,
<<<<<<< HEAD
=======
    trackShape: Shape? = null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
) {
    if (trackHeightPx <= 0f || size.width <= 0f) return
    val top = ((size.height - trackHeightPx) / 2f).coerceAtLeast(0f)
    val radius = CornerRadius(trackHeightPx / 2f, trackHeightPx / 2f)
    fun drawTrack(width: Float, color: Color) {
        if (width <= 0f) return
<<<<<<< HEAD
        drawRoundRect(color, Offset(0f, top),
            Size(width.coerceAtLeast(trackHeightPx), trackHeightPx), radius)
=======
        val extent = Size(width.coerceAtLeast(trackHeightPx), trackHeightPx)
        if (trackShape == null) drawRoundRect(color, Offset(0f, top), extent, radius)
        else translate(top = top) {
            drawOutline(trackShape.createOutline(extent, layoutDirection, this), color)
        }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
    }
    drawTrack(size.width, inactiveColor)
    drawTrack(size.width * bufferedFraction.coerceIn(0f, 1f), bufferedColor)
    drawTrack(size.width * progressFraction.coerceIn(0f, 1f), activeColor)
}
