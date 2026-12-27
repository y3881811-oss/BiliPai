package com.android.purebilibili.feature.video.ambient

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.media3.common.Player
import androidx.media3.ui.PlayerView

/** 竖屏留白复用全屏动态环境光，开关、强度与省电策略由同一设置来源控制。 */
@androidx.annotation.OptIn(androidx.media3.common.util.UnstableApi::class)
@Composable
internal fun rememberPortraitAmbientPresentation(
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
import androidx.compose.runtime.MutableState
import androidx.media3.common.Player
import androidx.media3.ui.PlayerView

/** 竖屏和直播没有外部采样宿主。玻璃可独立请求底图，不开启额外的氛围光。 */
@androidx.annotation.OptIn(androidx.media3.common.util.UnstableApi::class)
@Composable
internal fun rememberStandaloneAmbientPresentation(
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
    player: Player,
    playerView: PlayerView?,
    identity: Any,
    quality: Int,
    width: Int,
    height: Int,
    enabled: Boolean,
    firstFrameReady: Boolean,
    hdr: Boolean,
    anime4k: Boolean,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
): AmbientPresentation? {
    if (!enabled) return null
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
    glassFrame: MutableState<AmbientRenderFrame?>? = null,
    glassFeedbackVisible: Boolean = false,
): AmbientPresentation? {
    if (!enabled && glassFrame == null) return null
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    glassFrame: MutableState<AmbientRenderFrame?>? = null,
): AmbientPresentation? {
    if (!enabled && glassFrame == null) return null
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    glassFrame: MutableState<AmbientRenderFrame?>? = null,
): AmbientPresentation? {
    if (!enabled && glassFrame == null) return null
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    glassFrame: MutableState<AmbientRenderFrame?>? = null,
): AmbientPresentation? {
    if (!enabled && glassFrame == null) return null
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val presentation = remember(player, identity) { AmbientPresentation() }
    val controller = remember(presentation) { AmbientFrameController(presentation) }
    CompositionLocalProvider(
        LocalAmbientPresentation provides presentation,
        LocalAmbientController provides controller,
    ) {
        BindPlayerAmbient(
            player = player,
            playerView = playerView,
            identity = identity,
            quality = quality,
            width = width,
            height = height,
            foreground = true,
            excluded = false,
            hdr = hdr,
            anime4k = anime4k,
            transitioning = false,
            firstFrameReady = firstFrameReady,
            statusBar = false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            diagnosticLogging = false,
        )
    }
    return presentation
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
            glassFrame = glassFrame,
            glassFeedbackVisible = glassFeedbackVisible,
=======
            glassFrame = glassFrame,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            glassFrame = glassFrame,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            glassFrame = glassFrame,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            allowGlow = enabled,
            diagnosticLogging = false,
        )
    }
    return presentation.takeIf { enabled }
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
