package com.android.purebilibili.core.store

/** 小窗、音频和画质编辑共用一次存储快照；仅保存真实配置，不作为加载占位。 */
internal data class PlaybackPreferencesSettings(
    val miniPlayerMode: SettingsManager.MiniPlayerMode,
    val stopPlaybackOnExit: Boolean,
    val backgroundPlaybackEnabled: Boolean,
    val audioFocusEnabled: Boolean,
    val audioModeAutoPipEnabled: Boolean,
    val audioNowPlayingBarEnabled: Boolean,
    val audioNowPlayingBarImmersiveEnabled: Boolean,
    val audioNowPlayingBarOpensAudioMode: Boolean,
    val musicPlayerUiStyle: SettingsManager.MusicPlayerUiStyle = SettingsManager.MusicPlayerUiStyle.ALBUM,
    val musicLyricsUiStyle: SettingsManager.MusicLyricsUiStyle,
    val loudnessNormalizationEnabled: Boolean,
    val audioSpectrumEnabled: Boolean,
    val startupAutoPlayEnabled: Boolean,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val listenVideoAutoResume: Boolean,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val listenVideoAutoResume: Boolean,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val listenVideoAutoResume: Boolean,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val listenVideoAutoResume: Boolean,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val listenVideoAutoResume: Boolean,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val listenVideoAutoResume: Boolean,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val wifiQuality: Int,
    val mobileQuality: Int,
    val autoHighestQualityEnabled: Boolean,
    val videoCodecPreference: String,
    val videoSecondCodecPreference: String,
    val defaultAudioQuality: Int,
    val dataSaverMode: SettingsManager.DataSaverMode,
    val superIslandMediaShareEnabled: Boolean = true,
)
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

internal data class ResolvedPlaybackExitPreferences(
    val miniPlayerMode: SettingsManager.MiniPlayerMode,
    val stopPlaybackOnExit: Boolean,
    val backgroundPlaybackEnabled: Boolean,
)

internal fun resolveStoredPlaybackExitPreferences(
    rawMiniPlayerMode: Int?,
    rawStopPlaybackOnExit: Boolean?,
    rawBackgroundPlaybackEnabled: Boolean?,
): ResolvedPlaybackExitPreferences {
    val miniPlayerMode = SettingsManager.MiniPlayerMode.fromValue(
        rawMiniPlayerMode ?: SettingsManager.MiniPlayerMode.OFF.value
    )
    // 0.15.0 前 stop_playback_on_exit 默认 false、background_playback_enabled 默认 true。
    // 老用户若仅配置过小窗/画中画模式或单个开关，缺失项按旧默认值回退，避免升级后静默退化为停止播放。
    val impliesLegacyBackgroundActive =
        miniPlayerMode != SettingsManager.MiniPlayerMode.OFF ||
            rawBackgroundPlaybackEnabled == true ||
            rawStopPlaybackOnExit == false
    return ResolvedPlaybackExitPreferences(
        miniPlayerMode = miniPlayerMode,
        stopPlaybackOnExit = rawStopPlaybackOnExit ?: !impliesLegacyBackgroundActive,
        backgroundPlaybackEnabled = rawBackgroundPlaybackEnabled ?: impliesLegacyBackgroundActive,
    )
}
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
