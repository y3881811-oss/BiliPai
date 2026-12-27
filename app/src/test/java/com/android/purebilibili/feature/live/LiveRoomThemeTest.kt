package com.android.purebilibili.feature.live

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.ui.AppThemeConfig
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class LiveRoomThemeTest {
    @Test
    fun `room menus follow glass preference while retaining playback configuration`() {
        val config = AppThemeConfig(hapticFeedbackEnabled = false, globalTextTapCopyEnabled = true)
        val native = liveRoomThemeConfig(config.copy(liquidGlassEnabled = false))
        val glass = liveRoomThemeConfig(config.copy(liquidGlassEnabled = true, liquidControlsUseThemeColor = true))
        assertEquals(native, glass.copy(liquidGlassEnabled = false))
        assertFalse(native.liquidGlassEnabled)
        assertTrue(glass.liquidGlassEnabled)
        assertFalse(glass.nativeMiuixPopupsEnabled)
        assertFalse(glass.hapticFeedbackEnabled)
        assertEquals(true, glass.globalTextTapCopyEnabled)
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

    @Test
    fun `room dark scheme keeps host accent and dark surfaces`() {
        val host = darkColorScheme(
            primary = Color(0xFF123456),
            onPrimary = Color.White,
            primaryContainer = Color(0xFF654321),
            onPrimaryContainer = Color.Black,
            primaryFixed = Color(0xFFABCDEF),
            onPrimaryFixed = Color.Black,
        )
        val room = liveRoomColorScheme(host)

        assertEquals(host.primary, room.primary)
        assertEquals(host.onPrimary, room.onPrimary)
        assertEquals(host.primaryContainer, room.primaryContainer)
        assertEquals(host.primaryFixed, room.primaryFixed)
        assertEquals(darkColorScheme().background, room.background)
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
