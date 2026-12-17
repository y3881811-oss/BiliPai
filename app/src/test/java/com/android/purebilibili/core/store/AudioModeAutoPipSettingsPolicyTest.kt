package com.android.purebilibili.core.store

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class AudioModeAutoPipSettingsPolicyTest {

    @Test
    fun `audio mode auto pip toggle is enabled for modes that support system pip`() {
        assertFalse(SettingsManager.shouldEnableAudioModeAutoPipToggle(SettingsManager.MiniPlayerMode.OFF))
        assertFalse(SettingsManager.shouldEnableAudioModeAutoPipToggle(SettingsManager.MiniPlayerMode.IN_APP_ONLY))
        assertTrue(SettingsManager.shouldEnableAudioModeAutoPipToggle(SettingsManager.MiniPlayerMode.SYSTEM_PIP))
        assertTrue(SettingsManager.shouldEnableAudioModeAutoPipToggle(SettingsManager.MiniPlayerMode.IN_APP_AND_SYSTEM_PIP))
    }
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> a6fabf8509623dae3eb2d5407bb831f4ceac55f0

    @Test
    fun `pip no danmaku toggle is enabled only for modes that support system pip`() {
        assertFalse(SettingsManager.shouldEnablePipNoDanmakuToggle(SettingsManager.MiniPlayerMode.OFF))
        assertFalse(SettingsManager.shouldEnablePipNoDanmakuToggle(SettingsManager.MiniPlayerMode.IN_APP_ONLY))
        assertTrue(SettingsManager.shouldEnablePipNoDanmakuToggle(SettingsManager.MiniPlayerMode.SYSTEM_PIP))
        assertTrue(SettingsManager.shouldEnablePipNoDanmakuToggle(SettingsManager.MiniPlayerMode.IN_APP_AND_SYSTEM_PIP))
    }
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
>>>>>>> a6fabf8509623dae3eb2d5407bb831f4ceac55f0
}
