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

    @Test
    fun `pip no danmaku toggle is enabled only for modes that support system pip`() {
        assertFalse(SettingsManager.shouldEnablePipNoDanmakuToggle(SettingsManager.MiniPlayerMode.OFF))
        assertFalse(SettingsManager.shouldEnablePipNoDanmakuToggle(SettingsManager.MiniPlayerMode.IN_APP_ONLY))
        assertTrue(SettingsManager.shouldEnablePipNoDanmakuToggle(SettingsManager.MiniPlayerMode.SYSTEM_PIP))
        assertTrue(SettingsManager.shouldEnablePipNoDanmakuToggle(SettingsManager.MiniPlayerMode.IN_APP_AND_SYSTEM_PIP))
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
}
