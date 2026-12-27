package com.android.purebilibili.core.ui.transition

import android.os.Build
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.layer.drawLayer
import com.android.purebilibili.core.ui.adaptive.MotionTier

/**
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
 * 来源仍挂载的容器转场复用卡片景深的来源缓存、两档静态模糊纹理与半径补偿。
=======
 * 来源仍挂载的容器转场复用卡片景深的来源缓存、可变半径模糊纹理与半径补偿。
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
 * 来源仍挂载的容器转场复用卡片景深的来源缓存、可变半径模糊纹理与半径补偿。
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
 * 来源仍挂载的容器转场复用卡片景深的来源缓存、可变半径模糊纹理与半径补偿。
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
 * 来源仍挂载的容器转场复用卡片景深的来源缓存、可变半径模糊纹理与半径补偿。
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
 * 来源仍挂载的容器转场复用卡片景深的来源缓存、可变半径模糊纹理与半径补偿。
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
 * 来源仍挂载的容器转场复用卡片景深的来源缓存、可变半径模糊纹理与半径补偿。
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
 * 调用方负责缩放、圆角及遮罩；此处仅处理模糊，前景实时画面不进入缓存。
 */
internal fun Modifier.videoCardTransitionSnapshotBlur(
    frameProvider: () -> VideoCardTransitionBackgroundFrame?,
    refreshSourceProvider: () -> Boolean,
    maxBlurRadiusPxProvider: (density: Float) -> Float = { density ->
        resolveVideoCardTransitionMaxBlurRadiusPx(MotionTier.Normal, density)
    },
): Modifier = drawWithCache {
    val snapshot = VideoCardTransitionSnapshotHandle(
        contentLayer = obtainGraphicsLayer(),
        sourceLayer = obtainGraphicsLayer(),
        sharpLayer = obtainGraphicsLayer(),
        state = VideoCardTransitionSnapshotLayerState(),
        softBlurLayer = obtainGraphicsLayer(),
    )
    var recorded = false
    var refreshing = false
    onDrawWithContent {
        val frame = frameProvider()
        val maxBlurRadiusPx = if (frame != null && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            maxBlurRadiusPxProvider(density)
        } else {
            0f
        }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        if (frame == null || Build.VERSION.SDK_INT < Build.VERSION_CODES.S ||
            frame.blurRadiusPx <= 0.01f || maxBlurRadiusPx <= 0.01f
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
        val defaultMaxBlurRadiusPx = resolveVideoCardTransitionMaxBlurRadiusPx(MotionTier.Normal, density)
        val radiusScale = if (defaultMaxBlurRadiusPx > 0.01f) {
            (maxBlurRadiusPx / defaultMaxBlurRadiusPx).coerceIn(0f, 1.25f)
        } else {
            0f
        }
        val effectiveBlurRadiusPx = if (frame != null) {
            (frame.blurRadiusPx * radiusScale).coerceAtMost(maxBlurRadiusPx)
        } else {
            0f
        }
        if (frame == null || Build.VERSION.SDK_INT < Build.VERSION_CODES.S ||
            effectiveBlurRadiusPx <= 0.01f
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
        ) {
            if (recorded) snapshot.releaseSession()
            recorded = false
            refreshing = false
            drawContent()
        } else {
            val refresh = refreshSourceProvider()
            // 进入只捕获一次，返回/取消后再次返回时按当前来源刷新一次。
            if (!recorded || (refresh && !refreshing)) {
                snapshot.recordSource(this) { this@onDrawWithContent.drawContent() }
                recorded = true
            }
            refreshing = refresh
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            val cleanFrame = frame.copy(contentScale = 1f, cornerRadiusPx = 0f, shadowElevationPx = 0f)
            val weights = resolveVideoCardTwoStageBlurWeights(
                blurAlpha = frame.blurAlpha,
                frozenLayerAlpha = 1f,
                skipSharpUnderlay = false,
            )
            val pivot = resolveVideoCardTransitionBackgroundScalePivotOffset(
                sourceBounds = null,
                canvasSize = size,
            )
            snapshot.drawSharpSourceAligned(
                scope = this,
                contentScale = 1f,
                pivot = pivot,
                alpha = weights.sharpAlpha,
            )
            if (weights.softAlpha > 0.001f) {
                snapshot.drawSoftBlurAligned(
                    scope = this,
                    frame = cleanFrame,
                    canvasSize = size,
                    sourceBounds = null,
                    softBlurRadiusPx = maxBlurRadiusPx * VIDEO_CARD_SOFT_BLUR_RADIUS_RATIO,
                    alpha = weights.softAlpha,
                )
            }
            if (weights.heavyAlpha > 0.001f) {
                val rasterScale = snapshot.prepareEffectLayer(this, maxBlurRadiusPx)
                applyVideoCardTransitionSnapshotFrame(
                    contentLayer = snapshot.contentLayer,
                    snapshotState = snapshot.state,
                    frame = cleanFrame,
                    canvasSize = size,
                    rasterScale = rasterScale,
                    blurRadiusPxOverride = maxBlurRadiusPx,
                    contentAlphaOverride = weights.heavyAlpha,
                )
                drawLayer(snapshot.contentLayer)
            }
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
            val cleanFrame = frame.copy(
                blurRadiusPx = effectiveBlurRadiusPx,
                contentScale = 1f,
                cornerRadiusPx = 0f,
                shadowElevationPx = 0f,
            )
            val rasterScale = snapshot.prepareEffectLayer(this, effectiveBlurRadiusPx)
            applyVideoCardTransitionSnapshotFrame(
                contentLayer = snapshot.contentLayer,
                snapshotState = snapshot.state,
                frame = cleanFrame,
                canvasSize = size,
                rasterScale = rasterScale,
                layerAlpha = 1f,
            )
            drawLayer(snapshot.contentLayer)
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
        }
    }
}
