package com.android.purebilibili.core.ui.components

import androidx.compose.foundation.layout.Box
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.Modifier
import com.android.purebilibili.core.ui.AppChromeSizeTokens
import com.android.purebilibili.core.ui.LocalAppThemeConfig
import com.android.purebilibili.feature.home.components.BottomBarMatchedReusableLiquidDock
import com.android.purebilibili.feature.home.components.resolveFloatingDockGeometryScale

/** Same circular dock material used by floating chrome, without sampling its own icon. */
object BiliPaiTopBarIconDecorator : AppTopBarIconDecorator {
    @Composable
    override fun Render(modifier: Modifier, enabled: Boolean, content: @Composable (Modifier) -> Unit) {
        val ownsDrag = remember { mutableStateOf(false) }
        val glassEnabled = LocalAppThemeConfig.current.liquidGlassEnabled
        val visualSize = AppChromeSizeTokens.TopBarIconVisualSize
        BottomBarMatchedReusableLiquidDock(
            shape = CircleShape,
            modifier = modifier
                .size(visualSize)
                .then(if (enabled && glassEnabled) Modifier.pointerInput(Unit) {
                    detectDragGestures(
                        onDragStart = { ownsDrag.value = true },
                        onDragEnd = { ownsDrag.value = false },
                        onDragCancel = { ownsDrag.value = false },
                        onDrag = { change, _ -> change.consume() },
                    )
                } else Modifier),
            backdrop = com.android.purebilibili.core.ui.blur.rememberSurfaceOverlayBackdrop(
                LocalAppTopBarIconBackdrop.current, LocalAppTopBarSurfaceColor.current,
            ),
            reuseEnabled = true,
            elasticFeedbackEnabled = enabled,
            allowConsumedDrag = { ownsDrag.value },
            useNeutralLiquidContainer = true,
            shellLensIntensity = resolveFloatingDockGeometryScale(visualSize.value),
            // 内容只含图标，不需要再录制玻璃外壳。
            captureShellForContent = false,
        ) { glassSurfaceProvided ->
            CompositionLocalProvider(LocalAppIconButtonGlassSurfaceProvided provides glassSurfaceProvided) {
                Box(Modifier.fillMaxSize()) { content(Modifier.matchParentSize()) }
            }
        }
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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

    @Composable
    override fun RenderCapsule(modifier: Modifier, enabled: Boolean, content: @Composable (Modifier) -> Unit) {
        val ownsDrag = remember { mutableStateOf(false) }
        val glassEnabled = LocalAppThemeConfig.current.liquidGlassEnabled
        val visualSize = AppChromeSizeTokens.TopBarIconVisualSize
        BottomBarMatchedReusableLiquidDock(
            shape = CircleShape,
            modifier = modifier
                .height(visualSize)
                .defaultMinSize(minWidth = visualSize)
                .then(if (enabled && glassEnabled) Modifier.pointerInput(Unit) {
                    detectDragGestures(
                        onDragStart = { ownsDrag.value = true },
                        onDragEnd = { ownsDrag.value = false },
                        onDragCancel = { ownsDrag.value = false },
                        onDrag = { change, _ -> change.consume() },
                    )
                } else Modifier),
            backdrop = com.android.purebilibili.core.ui.blur.rememberSurfaceOverlayBackdrop(
                LocalAppTopBarIconBackdrop.current, LocalAppTopBarSurfaceColor.current,
            ),
            reuseEnabled = true,
            elasticFeedbackEnabled = enabled,
            allowConsumedDrag = { ownsDrag.value },
            useNeutralLiquidContainer = true,
            shellLensIntensity = resolveFloatingDockGeometryScale(visualSize.value),
            captureShellForContent = false,
        ) { glassSurfaceProvided ->
            CompositionLocalProvider(LocalAppIconButtonGlassSurfaceProvided provides glassSurfaceProvided) {
                content(Modifier)
            }
        }
    }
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
