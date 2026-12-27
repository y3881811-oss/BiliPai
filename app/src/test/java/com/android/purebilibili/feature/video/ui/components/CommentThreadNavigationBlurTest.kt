package com.android.purebilibili.feature.video.ui.components

import android.os.Build
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class CommentThreadNavigationBlurTest {

    @Test
    fun `scales blur radius with display density and adds separation scrim`() {
        val phoneDark = resolveCommentThreadBlurFrame(
            progress = 1f,
            density = 3f,
            isDarkTheme = true,
            sdkInt = Build.VERSION_CODES.S,
        )
        val tabletLight = resolveCommentThreadBlurFrame(
            progress = 1f,
            density = 2f,
            isDarkTheme = false,
            sdkInt = Build.VERSION_CODES.S,
        )

        assertEquals(54f, phoneDark.radiusPx, 0.1f)
        assertEquals(1f, phoneDark.alpha, 0.001f)
        assertEquals(0.22f, phoneDark.scrimAlpha, 0.001f)

        assertEquals(32f, tabletLight.radiusPx, 0.1f)
        assertEquals(0.12f, tabletLight.scrimAlpha, 0.001f)
        assertTrue(phoneDark.radiusPx > tabletLight.radiusPx)
    }

    @Test
    fun `zero progress disables blur and scrim cleanly`() {
        val idle = resolveCommentThreadBlurFrame(
            progress = 0f,
            density = 3.5f,
            isDarkTheme = true,
            sdkInt = Build.VERSION_CODES.S,
        )
        assertEquals(0f, idle.radiusPx, 0.001f)
        assertEquals(0f, idle.alpha, 0.001f)
        assertEquals(0f, idle.scrimAlpha, 0.001f)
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
    fun `blur radius follows gesture progress instead of staying fixed`() {
        val half = resolveCommentThreadBlurFrame(
            progress = 0.5f,
            density = 3f,
            isDarkTheme = true,
            sdkInt = Build.VERSION_CODES.S,
        )
        val full = resolveCommentThreadBlurFrame(
            progress = 1f,
            density = 3f,
            isDarkTheme = true,
            sdkInt = Build.VERSION_CODES.S,
        )

        assertTrue(half.radiusPx > 0f)
        assertTrue(half.radiusPx < full.radiusPx)
        assertTrue(half.scrimAlpha < full.scrimAlpha)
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
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    @Test
    fun `fine radius steps keep sub-6px tail crisp without alpha ghosting`() {
        val nearClear = resolveCommentThreadBlurFrame(
            progress = 3f / 54f,
            density = 3f,
            isDarkTheme = true,
            sdkInt = Build.VERSION_CODES.S,
        )
        assertEquals(3f, nearClear.radiusPx, 0.01f)
        assertEquals(1f, nearClear.alpha, 0.001f)
    }
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
}
