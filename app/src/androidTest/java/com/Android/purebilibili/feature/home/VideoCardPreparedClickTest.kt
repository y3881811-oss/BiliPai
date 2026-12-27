package com.android.purebilibili.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.ui.geometry.Rect
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.ui.geometry.Rect
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.ui.geometry.Rect
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.ui.geometry.Rect
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.ui.geometry.Rect
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.ui.geometry.Rect
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.unit.dp
import com.android.purebilibili.core.ui.transition.recordNativeVideoCardLayer
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.util.CardPositionManager
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.util.CardPositionManager
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.util.CardPositionManager
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.util.CardPositionManager
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.util.CardPositionManager
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.util.CardPositionManager
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.feature.home.components.cards.VideoCardCaptureState
import com.android.purebilibili.feature.home.components.cards.VideoCardPreparedClickEffect
import com.android.purebilibili.feature.home.components.cards.VideoCardSourceInteraction
import com.android.purebilibili.feature.home.components.cards.rememberVideoCardCaptureState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class VideoCardPreparedClickTest {
    @get:Rule val rule = createComposeRule()
    private val interaction = VideoCardSourceInteraction()
    private var mounted: VideoCardCaptureState? = null
    private var clicks = 0

    @Test
    fun idleAndCancelledPressHaveNoSourceButDirectClickWaitsForBothActualRecordings() {
        var overlay by mutableStateOf(false)
        rule.setContent { Source(allowed = true, recordOverlay = overlay) }
        rule.runOnIdle { assertNull(mounted); interaction.press() }
        rule.runOnIdle { assertNotNull(mounted); assertEquals(0, clicks); interaction.release() }
        rule.runOnIdle { assertNull(mounted); interaction.requestClick() }
        rule.runOnIdle { assertEquals(0, clicks) }
        rule.runOnIdle { overlay = true }
        rule.waitUntil { clicks == 1 }
        rule.runOnIdle {
            assertFalse(interaction.preparing)
            assertNull(mounted)
            assertEquals(1, clicks)
        }
    }

    @Test
    fun losingVisibilityOrFocusWhileWaitingCancelsClickAndRequiresNewInput() {
        var allowed by mutableStateOf(true)
        var overlay by mutableStateOf(false)
        rule.setContent { Source(allowed, overlay) }
        rule.runOnIdle { interaction.requestClick() }
        rule.runOnIdle { assertNotNull(mounted); allowed = false }
        rule.runOnIdle { assertFalse(interaction.preparing); assertNull(mounted) }
        rule.runOnIdle { allowed = true; overlay = true }
        rule.runOnIdle { assertEquals(0, clicks); interaction.requestClick() }
        rule.waitUntil { clicks == 1 }
    }

    @Test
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
    fun laterRecordedSourceSupersedesAnEarlierGridTap() {
        rule.setContent { Source(allowed = true, recordOverlay = true) }
        try {
            rule.runOnIdle {
                interaction.requestClick()
                CardPositionManager.recordVideoCardPosition(
                    bvid = "BVlater", sourceRoute = "home", bounds = Rect(0f, 0f, 120f, 90f),
                    screenWidth = 360f, screenHeight = 640f, clickNs = interaction.clickTimeNs() + 1L,
                )
            }
            rule.waitUntil { !interaction.preparing }
            rule.runOnIdle {
                assertEquals(0, clicks)
                assertEquals("home:BVlater", CardPositionManager.lastClickedVideoSourceKey)
            }
        } finally {
            rule.runOnIdle { CardPositionManager.clear() }
        }
    }

    @Test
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
    fun replacingContentWhileWaitingDoesNotNavigateToThePreviousVideo() {
        var identity by mutableStateOf("first")
        var overlay by mutableStateOf(false)
        lateinit var input: VideoCardSourceInteraction
        rule.setContent {
            input = remember(identity) { VideoCardSourceInteraction() }
            Source(true, overlay, input, identity)
        }
        rule.runOnIdle { input.requestClick() }
        rule.runOnIdle { identity = "second" }
        rule.runOnIdle { overlay = true }
        rule.runOnIdle { assertEquals(0, clicks); assertNull(mounted); input.requestClick() }
        rule.waitUntil { clicks == 1 }
    }

    @Composable
    private fun Source(
        allowed: Boolean,
        recordOverlay: Boolean,
        input: VideoCardSourceInteraction = interaction,
        identity: String = "video",
    ) {
        val capture = if (allowed && input.preparing) rememberVideoCardCaptureState(identity) else null
        SideEffect { mounted = capture }
        if (input.preparing) {
            VideoCardPreparedClickEffect(input, capture, allowed) {
                val recorded = requireNotNull(capture)
                assertTrue(recorded.cardLayer.size.width > 1)
                assertTrue(recorded.coverOverlayLayer.size.width > 1)
                clicks++
            }
        }
        Box(Modifier.size(120.dp).recordNativeVideoCardLayer(
            capture?.cardLayer, { false }, sourceRoute = null,
            onRecorded = capture?.let { { it.onCardRecorded() } },
        ).background(Color.Blue)) {
            if (recordOverlay) {
                Box(Modifier.size(80.dp).recordNativeVideoCardLayer(
                    capture?.coverOverlayLayer, { false }, sourceRoute = null,
                    onRecorded = capture?.let { { it.onCoverRecorded() } },
                ).background(Color.Green))
            }
        }
    }
}
