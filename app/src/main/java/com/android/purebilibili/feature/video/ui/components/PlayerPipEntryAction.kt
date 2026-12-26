package com.android.purebilibili.feature.video.ui.components

import androidx.compose.runtime.staticCompositionLocalOf
import com.android.purebilibili.core.store.SettingsManager

internal enum class PlayerPipEntryAction {
    SystemPip,
    InAppMini,
}

internal val LocalPlayerPipEntryAction = staticCompositionLocalOf {
    PlayerPipEntryAction.SystemPip
}

internal fun resolvePlayerPipEntryAction(
    mode: SettingsManager.MiniPlayerMode,
    systemPipSupported: Boolean,
<<<<<<< HEAD
): PlayerPipEntryAction {
    return if (systemPipSupported && mode.supportsSystemPip) {
=======
    stopPlaybackOnExit: Boolean = false,
    backgroundPlaybackEnabled: Boolean = true,
): PlayerPipEntryAction {
    return if (!stopPlaybackOnExit && backgroundPlaybackEnabled && systemPipSupported && mode.supportsSystemPip) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
        PlayerPipEntryAction.SystemPip
    } else {
        PlayerPipEntryAction.InAppMini
    }
}
