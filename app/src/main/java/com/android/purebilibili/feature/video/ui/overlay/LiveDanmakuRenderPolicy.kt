package com.android.purebilibili.feature.video.ui.overlay

import androidx.lifecycle.Lifecycle
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.store.DanmakuSettings
import com.android.purebilibili.danmaku.engine.DanmakuRenderConfig
import com.android.purebilibili.feature.video.danmaku.resolveDanmakuPinnedDurationMillis
import com.android.purebilibili.feature.video.danmaku.resolveDanmakuScrollDurationMillis
import com.android.purebilibili.feature.video.danmaku.resolveDanmakuStrokeWidthPx
import com.android.purebilibili.feature.video.danmaku.resolveDanmakuTextSizePx
import com.android.purebilibili.feature.video.danmaku.resolveDanmakuTypeface
import com.android.purebilibili.feature.video.danmaku.resolveDanmakuVisibleLineCount
import com.android.purebilibili.feature.video.ui.section.shouldRunDanmakuRenderWork
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

internal fun shouldKeepLiveDanmakuActiveInMultiWindow(
    pageActive: Boolean,
    lifecycleState: Lifecycle.State,
    inMultiWindowPlayback: Boolean,
): Boolean = pageActive && inMultiWindowPlayback && lifecycleState.isAtLeast(Lifecycle.State.STARTED)

<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
internal fun shouldRunLiveDanmakuRenderWork(
    pageActive: Boolean,
    lifecycleState: Lifecycle.State,
    isInPipMode: Boolean,
    inMultiWindowPlayback: Boolean,
    keepForReturn: Boolean = false,
): Boolean = keepForReturn || shouldRunDanmakuRenderWork(
    pageActive = pageActive,
    lifecycleState = lifecycleState,
    isInPipMode = isInPipMode,
    inMultiWindowPlayback = inMultiWindowPlayback,
)

internal fun resolveSafeLiveDanmakuDisplayArea(displayArea: Float): Float =
    displayArea.takeIf(Float::isFinite)?.coerceIn(0.25f, 1f) ?: 1f

internal fun resolveLiveDanmakuRenderConfig(
    danmakuSettings: DanmakuSettings,
    displayArea: Float,
    isFullscreen: Boolean,
    density: Float,
    viewportWidthPx: Int,
    viewportHeightPx: Int,
): DanmakuRenderConfig {
    val safeDisplayArea = resolveSafeLiveDanmakuDisplayArea(displayArea)
    val textSize = resolveDanmakuTextSizePx(
        density = density,
        fontScale = danmakuSettings.fontScale,
        isFullscreen = isFullscreen,
    )
    val strokeWidth = resolveDanmakuStrokeWidthPx(density, danmakuSettings.strokeWidth)
    val visibleHeightPx = if (viewportHeightPx > 0) {
        (viewportHeightPx * safeDisplayArea).coerceAtLeast(0f)
    } else {
        0f
    }
    val bottomInsetPx = if (viewportHeightPx > 0) {
        (viewportHeightPx * (1f - safeDisplayArea)).coerceAtLeast(0f)
    } else {
        0f
    }
    return DanmakuRenderConfig(
        alpha = (danmakuSettings.opacity.coerceIn(0f, 1f) * 255).toInt(),
        textSizePx = textSize,
        typeface = resolveDanmakuTypeface(danmakuSettings.fontWeight),
        strokeWidthPx = strokeWidth,
        scrollDurationMs = resolveDanmakuScrollDurationMillis(
            scrollDurationSeconds = danmakuSettings.scrollDurationSeconds,
            speedFactor = danmakuSettings.speed,
            scrollFixedVelocity = danmakuSettings.scrollFixedVelocity,
            viewportWidthPx = viewportWidthPx,
        ),
        lineHeightPx = textSize * danmakuSettings.lineHeight.coerceIn(1f, 3f),
        lineCount = resolveDanmakuVisibleLineCount(
            visibleHeightPx = visibleHeightPx,
            areaRatioHint = safeDisplayArea,
            fontSize = textSize,
            strokeWidth = strokeWidth,
            strokeEnabled = strokeWidth > 0f,
            lineHeight = danmakuSettings.lineHeight,
            massiveMode = danmakuSettings.massiveMode,
        ),
        bottomMarginPx = bottomInsetPx,
        pinnedDurationMs = resolveDanmakuPinnedDurationMillis(
            danmakuSettings.staticDurationSeconds,
        ),
        textColorOverride = danmakuSettings.textColor,
    )
}

<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
internal inline fun <T> appendLiveDanmakuBatch(
    batch: List<T>,
    append: (List<T>) -> Unit
) {
    if (batch.isNotEmpty()) append(batch)
}
