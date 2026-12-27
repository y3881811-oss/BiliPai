package com.android.purebilibili.core.player

import java.io.File
<<<<<<< HEAD
<<<<<<< HEAD
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertEquals

class PlayerVolumeControllerTest {

=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class PlayerVolumeControllerTest {

    @AfterTest
    fun resetMuteState() {
        PlayerVolumeController.setMuted(false)
    }

<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    @Test
    fun `normal playback does not apply legacy player attenuation`() {
        val source = File(
            "src/main/java/com/android/purebilibili/core/player/PlayerVolumeController.kt"
        ).readText()

        assertFalse(source.contains("PlayerSettingsStore"))
        assertFalse(source.contains("NetworkModule"))
        assertEquals(1f, PlayerVolumeController.preferredVolumeSync())
    }
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    @Test
    fun `mute toggle switches preferred volume between zero and full`() {
        assertFalse(PlayerVolumeController.isMutedSync)
        assertEquals(1f, PlayerVolumeController.preferredVolumeSync())

        assertTrue(PlayerVolumeController.toggleMuted())
        assertTrue(PlayerVolumeController.isMuted.value)
        assertEquals(0f, PlayerVolumeController.preferredVolumeSync())

        assertFalse(PlayerVolumeController.toggleMuted())
        assertFalse(PlayerVolumeController.isMuted.value)
        assertEquals(1f, PlayerVolumeController.preferredVolumeSync())
    }

    @Test
    fun `restored volume respects active user mute state`() {
        PlayerVolumeController.setMuted(true)
        assertEquals(0f, PlayerVolumeController.resolveRestoredVolume(1f))

        PlayerVolumeController.setMuted(false)
        assertEquals(0.75f, PlayerVolumeController.resolveRestoredVolume(0.75f))
        assertEquals(1f, PlayerVolumeController.resolveRestoredVolume(1.5f))
    }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
}
