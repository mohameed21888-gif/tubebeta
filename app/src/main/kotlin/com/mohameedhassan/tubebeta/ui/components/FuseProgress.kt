package com.mohameedhassan.tubebeta.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

/**
 * The app's signature progress bar: a track with fine tick marks and a burning "fuse" fill
 * that goes from ember to amber. It fills from the reading-start side, so it mirrors in RTL.
 */
@Composable
fun FuseProgress(progress: Float, modifier: Modifier = Modifier) {
    val track = MaterialTheme.colorScheme.surfaceVariant
    val ember = MaterialTheme.colorScheme.primary
    val amber = MaterialTheme.colorScheme.tertiary
    val tick = MaterialTheme.colorScheme.outline
    val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl

    Canvas(modifier = modifier.fillMaxWidth().height(10.dp)) {
        val radius = CornerRadius(size.height / 2f, size.height / 2f)
        val filled = size.width * progress.coerceIn(0f, 1f)
        val tickGap = 14.dp.toPx()
        val tickInset = 3.dp.toPx()

        scale(scaleX = if (isRtl) -1f else 1f, scaleY = 1f, pivot = center) {
            drawRoundRect(color = track, cornerRadius = radius)
            if (filled > 0f) {
                drawRoundRect(
                    brush = Brush.horizontalGradient(
                        colors = listOf(ember, amber),
                        startX = 0f,
                        endX = filled,
                    ),
                    size = Size(filled, size.height),
                    cornerRadius = radius,
                )
            }
            var x = tickGap
            while (x < size.width - tickGap / 2f) {
                drawLine(
                    color = tick.copy(alpha = 0.35f),
                    start = Offset(x, tickInset),
                    end = Offset(x, size.height - tickInset),
                    strokeWidth = 1.dp.toPx(),
                )
                x += tickGap
            }
        }
    }
}
