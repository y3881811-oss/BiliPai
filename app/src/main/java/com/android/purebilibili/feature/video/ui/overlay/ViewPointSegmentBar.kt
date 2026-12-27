// 文件路径: feature/video/ui/overlay/ViewPointSegmentBar.kt
package com.android.purebilibili.feature.video.ui.overlay

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.ui.AppContentColors
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
import com.android.purebilibili.core.ui.AppContentColors
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.ui.AppContentColors
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.ui.AppContentColors
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.ui.AppContentColors
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.ui.AppContentColors
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.AppContentColors
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.util.HapticType
import com.android.purebilibili.core.util.rememberHapticFeedback
import com.android.purebilibili.data.model.response.ViewPoint

/**
 * 全宽按时间比例铺满的紧凑章节分段条：
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
 * - 单画布绘制 15dp 半透明灰底与 2dp 通高黑色半透明分隔缝；
 * - 10sp 纯白标题按段宽水平居中，超出段宽时整段等比缩放适配而不截断；
=======
 * - 单画布绘制 15dp 半透明灰底、逐步推进的章节高亮进度与 2dp 通高黑色半透明分隔缝；
 * - 10sp 标题按段宽水平居中，超出段宽时整段等比缩放适配而不截断；
 * - 播放进度仅在 drawBehind 阶段延迟读取，零重组开销；
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
 * - 单画布绘制 15dp 半透明灰底、逐步推进的章节高亮进度与半透明白色分隔线；
 * - 10sp 标题按段宽水平居中，超出段宽时整段等比缩放适配而不截断；
 * - 播放进度仅在 drawBehind 阶段延迟读取，零重组开销；
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
 * - 单画布绘制 15dp 半透明灰底、逐步推进的章节高亮进度与半透明白色分隔线；
 * - 10sp 标题按段宽水平居中，超出段宽时整段等比缩放适配而不截断；
 * - 播放进度仅在 drawBehind 阶段延迟读取，零重组开销；
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
 * - 单画布绘制 15dp 半透明灰底、逐步推进的章节高亮进度与半透明白色分隔线；
 * - 10sp 标题按段宽水平居中，超出段宽时整段等比缩放适配而不截断；
 * - 播放进度仅在 drawBehind 阶段延迟读取，零重组开销；
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
 * - 单画布绘制 15dp 半透明灰底、逐步推进的章节高亮进度与半透明白色分隔线；
 * - 10sp 标题按段宽水平居中，超出段宽时整段等比缩放适配而不截断；
 * - 播放进度仅在 drawBehind 阶段延迟读取，零重组开销；
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
 * - 单画布绘制 15dp 半透明灰底、逐步推进的章节高亮进度与半透明白色分隔线；
 * - 10sp 标题按段宽水平居中，超出段宽时整段等比缩放适配而不截断；
 * - 播放进度仅在 drawBehind 阶段延迟读取，零重组开销；
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
 * - 单画布绘制 15dp 半透明灰底、逐步推进的章节高亮进度与半透明白色分隔线；
 * - 10sp 标题按段宽水平居中，超出段宽时整段等比缩放适配而不截断；
 * - 播放进度仅在 drawBehind 阶段延迟读取，零重组开销；
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
 * - 点击按横向位置比例直接命中对应章节并跳转至章节起点。
 */
@Composable
@Suppress("UNUSED_PARAMETER")
fun ViewPointSegmentBar(
    viewPoints: List<ViewPoint>,
    durationMs: Long,
    currentPositionMs: Long,
    onSeek: (Long) -> Unit,
    modifier: Modifier = Modifier,
    interactive: Boolean = true,
    positionProvider: (() -> Long)? = null,
    onChapterListClick: (() -> Unit)? = null,
    isPlacedAtTop: Boolean = false,
    onTogglePosition: (() -> Unit)? = null,
) {
    val selectionHaptic = rememberHapticFeedback(com.android.purebilibili.core.ui.AppHapticScene.PLAYER_SEEK)
    val latestOnSeek by rememberUpdatedState(onSeek)
    val latestPosition = rememberUpdatedState(currentPositionMs)
    val latestPositionProvider = rememberUpdatedState(positionProvider)
    val displayedPosition = remember {
        { latestPositionProvider.value?.invoke() ?: latestPosition.value }
    }
    val segments = remember(viewPoints, durationMs) {
        normalizeViewPointSegments(viewPoints, durationMs)
    }
    if (segments.isEmpty() || durationMs <= 0L) return

    val textMeasurer = rememberTextMeasurer()
    val labelTextStyle = remember {
        TextStyle(
            color = Color.White,
            fontSize = 10.sp,
            lineHeight = 10.sp,
            platformStyle = PlatformTextStyle(includeFontPadding = false),
        )
    }
    val measuredLabels = remember(segments, textMeasurer, labelTextStyle) {
        segments.map { segment ->
            textMeasurer.measure(
                text = segment.content,
                style = labelTextStyle,
                maxLines = 1,
                softWrap = false,
            )
        }
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val barBackgroundColor = Color(0xFF757575).copy(alpha = 0.45f)
=======
=======
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val accentColor = AppContentColors.accent()
    val barBackgroundColor = Color(0xFF757575).copy(alpha = 0.45f)
    val activeSegmentTintColor = accentColor.copy(alpha = 0.22f)
    val completedFillColor = accentColor.copy(alpha = 0.48f)
    val activeFillColor = accentColor.copy(alpha = 0.74f)
    val playheadColor = Color.White.copy(alpha = 0.92f)
    val upcomingLabelColor = Color.White.copy(alpha = 0.80f)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
    val dividerColor = Color.Black.copy(alpha = 0.50f)
=======
    val dividerColor = Color.White.copy(alpha = 0.60f)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val dividerColor = Color.White.copy(alpha = 0.60f)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val dividerColor = Color.White.copy(alpha = 0.60f)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val dividerColor = Color.White.copy(alpha = 0.60f)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val dividerColor = Color.White.copy(alpha = 0.60f)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val dividerColor = Color.White.copy(alpha = 0.60f)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(ViewPointSegmentBarDefaultHeight)
            .then(
                if (interactive) {
                    Modifier.pointerInput(segments, durationMs) {
                        detectTapGestures { tapOffset ->
                            if (size.width <= 0) return@detectTapGestures
                            val tapFraction = (tapOffset.x / size.width.toFloat()).coerceIn(0f, 1f)
                            val tapMs = (tapFraction * durationMs).toLong()
                            val target = findViewPointSegmentAt(segments, tapMs) ?: return@detectTapGestures
                            if (findViewPointSegmentAt(segments, displayedPosition()) != target) {
                                selectionHaptic(HapticType.LIGHT)
                            }
                            latestOnSeek(target.seekStartMs)
                        }
                    }
                } else {
                    Modifier
                }
            )
            .drawBehind {
                val width = size.width
                val height = size.height
                if (width <= 0f || height <= 0f) return@drawBehind

                // 全宽半透明灰底条
                drawRect(color = barBackgroundColor, size = Size(width, height))

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                val dividerWidthPx = 2.dp.toPx()
<<<<<<< HEAD
                val durationFloat = durationMs.toFloat()
=======
=======
                val dividerGapPx = 2.dp.toPx()
                val dividerWidthPx = 1.dp.toPx()
                val dividerInsetPx = (dividerGapPx - dividerWidthPx) / 2f
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                val dividerGapPx = 2.dp.toPx()
                val dividerWidthPx = 1.dp.toPx()
                val dividerInsetPx = (dividerGapPx - dividerWidthPx) / 2f
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                val dividerGapPx = 2.dp.toPx()
                val dividerWidthPx = 1.dp.toPx()
                val dividerInsetPx = (dividerGapPx - dividerWidthPx) / 2f
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                val dividerGapPx = 2.dp.toPx()
                val dividerWidthPx = 1.dp.toPx()
                val dividerInsetPx = (dividerGapPx - dividerWidthPx) / 2f
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                val dividerGapPx = 2.dp.toPx()
                val dividerWidthPx = 1.dp.toPx()
                val dividerInsetPx = (dividerGapPx - dividerWidthPx) / 2f
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                val dividerGapPx = 2.dp.toPx()
                val dividerWidthPx = 1.dp.toPx()
                val dividerInsetPx = (dividerGapPx - dividerWidthPx) / 2f
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                val playheadWidthPx = 1.5.dp.toPx()
                val durationFloat = durationMs.toFloat()
                val currentPosMs = displayedPosition().coerceIn(0L, durationMs)
                val activeIndex = findViewPointSegmentIndexAt(segments, currentPosMs)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                var prevEnd = 0f

                segments.forEachIndexed { index, segment ->
                    val startX = maxOf(prevEnd, (segment.fromMs / durationFloat).coerceIn(0f, 1f) * width)
                    val endX = (segment.toMs / durationFloat).coerceIn(0f, 1f) * width
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    val segmentWidth = (endX - startX).coerceAtLeast(0f)
                    val isActiveSegment = index == activeIndex
                    val fillFraction = resolveViewPointSegmentFillFraction(
                        positionMs = currentPosMs,
                        segmentFromMs = segment.fromMs,
                        segmentToMs = segment.toMs,
                    )

                    if (segmentWidth > 0f) {
                        if (isActiveSegment) {
                            drawRect(
                                color = activeSegmentTintColor,
                                topLeft = Offset(startX, 0f),
                                size = Size(segmentWidth, height),
                            )
                        }
                        if (fillFraction > 0f) {
                            val fillWidth = (segmentWidth * fillFraction).coerceAtMost(segmentWidth)
                            drawRect(
                                color = if (isActiveSegment) activeFillColor else completedFillColor,
                                topLeft = Offset(startX, 0f),
                                size = Size(fillWidth, height),
                            )
                            if (isActiveSegment && fillFraction < 1f) {
                                val headLeft = (startX + fillWidth - playheadWidthPx * 0.5f)
                                    .coerceIn(startX, (endX - playheadWidthPx).coerceAtLeast(startX))
                                drawRect(
                                    color = playheadColor,
                                    topLeft = Offset(headLeft, 0f),
                                    size = Size(playheadWidthPx.coerceAtMost(segmentWidth), height),
                                )
                            }
                        }
                    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b

                    // 每段末尾绘制 2dp 通高黑色半透明分隔缝
                    if (endX < width) {
                        drawRect(
                            color = dividerColor,
                            topLeft = Offset(endX, 0f),
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

                    // 细线居中，保留两侧章节文字的间距。
                    if (endX < width) {
                        drawRect(
                            color = dividerColor,
                            topLeft = Offset(endX + dividerInsetPx, 0f),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            size = Size(dividerWidthPx, height),
                        )
                    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    val segmentWidth = (endX - startX).coerceAtLeast(0f)
                    val textLayout = measuredLabels[index]
                    val textWidth = textLayout.size.width.toFloat()
                    val textHeight = textLayout.size.height.toFloat()
=======
=======
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    val textLayout = measuredLabels[index]
                    val textWidth = textLayout.size.width.toFloat()
                    val textHeight = textLayout.size.height.toFloat()
                    val labelColor = if (isActiveSegment || fillFraction >= 1f) {
                        Color.White
                    } else {
                        upcomingLabelColor
                    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

                    if (segmentWidth > 0f && textWidth > 0f) {
                        if (textWidth > segmentWidth) {
                            val scale = segmentWidth / textWidth
                            val drawTop = (height - textHeight * scale) / 2f
                            withTransform({
                                translate(left = startX, top = drawTop)
                                scale(scaleX = scale, scaleY = scale, pivot = Offset.Zero)
                            }) {
                                drawText(
                                    textLayoutResult = textLayout,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                                    color = Color.White,
=======
                                    color = labelColor,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                                    color = labelColor,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                                    color = labelColor,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                                    color = labelColor,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                                    color = labelColor,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                                    color = labelColor,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                                    color = labelColor,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                                    topLeft = Offset.Zero,
                                )
                            }
                        } else {
                            val drawLeft = startX + (segmentWidth - textWidth) / 2f
                            val drawTop = (height - textHeight) / 2f
                            drawText(
                                textLayoutResult = textLayout,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                                color = Color.White,
=======
                                color = labelColor,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                                color = labelColor,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                                color = labelColor,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                                color = labelColor,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                                color = labelColor,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                                color = labelColor,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                                color = labelColor,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                                topLeft = Offset(drawLeft, drawTop),
                            )
                        }
                    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    prevEnd = endX + dividerWidthPx
=======
                    prevEnd = endX + dividerGapPx
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    prevEnd = endX + dividerGapPx
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    prevEnd = endX + dividerGapPx
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    prevEnd = endX + dividerGapPx
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    prevEnd = endX + dividerGapPx
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    prevEnd = endX + dividerGapPx
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                }
            },
    )
}
