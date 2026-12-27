package com.android.purebilibili.feature.settings.webdav

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WebDavBackupAutoSchedulePolicyTest {

    @Test
    fun `should schedule when enabled and config is complete`() {
        val config = WebDavBackupConfig(
            baseUrl = "https://dav.example.com/remote.php/dav/files/demo",
            username = "demo",
            password = "secret",
            remoteDir = "/BiliPai/backups",
            enabled = true
        )

        assertTrue(shouldScheduleWebDavAutoBackup(config))
    }

    @Test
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
    fun `invalid server address cannot activate automatic backup`() {
        val config = WebDavBackupConfig(username = "demo", password = "secret", enabled = true)
        for (url in listOf("https://", "dav.example.com", "ftp://dav.example.com", "https://dav.example.com/folder?x=1")) {
            assertFalse(shouldScheduleWebDavAutoBackup(config.copy(baseUrl = url)))
        }
    }

    @Test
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
    fun `should not schedule when disabled`() {
        val config = WebDavBackupConfig(
            baseUrl = "https://dav.example.com/dav",
            username = "demo",
            password = "secret",
            enabled = false
        )

        assertFalse(shouldScheduleWebDavAutoBackup(config))
    }

    @Test
    fun `should not schedule when required fields are blank`() {
        assertFalse(
            shouldScheduleWebDavAutoBackup(
                WebDavBackupConfig(
                    baseUrl = "",
                    username = "demo",
                    password = "secret",
                    enabled = true
                )
            )
        )
        assertFalse(
            shouldScheduleWebDavAutoBackup(
                WebDavBackupConfig(
                    baseUrl = "https://dav.example.com/dav",
                    username = "",
                    password = "secret",
                    enabled = true
                )
            )
        )
        assertFalse(
            shouldScheduleWebDavAutoBackup(
                WebDavBackupConfig(
                    baseUrl = "https://dav.example.com/dav",
                    username = "demo",
                    password = "",
                    enabled = true
                )
            )
        )
    }
}
