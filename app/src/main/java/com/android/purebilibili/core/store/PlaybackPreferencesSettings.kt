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
    val wifiQuality: Int,
    val mobileQuality: Int,
    val autoHighestQualityEnabled: Boolean,
    val videoCodecPreference: String,
    val videoSecondCodecPreference: String,
    val defaultAudioQuality: Int,
    val dataSaverMode: SettingsManager.DataSaverMode,
    val superIslandMediaShareEnabled: Boolean = true,
)
