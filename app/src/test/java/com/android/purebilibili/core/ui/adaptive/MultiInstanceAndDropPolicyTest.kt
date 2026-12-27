package com.android.purebilibili.core.ui.adaptive

import android.net.Uri
import android.os.Build
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.lifecycle.Lifecycle
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.lifecycle.Lifecycle
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.lifecycle.Lifecycle
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.lifecycle.Lifecycle
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.lifecycle.Lifecycle
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.lifecycle.Lifecycle
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import io.mockk.mockk
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class MultiInstanceAndDropPolicyTest {

    @Test
    fun adjacentMultiInstanceRequiresLargeScreenOrMultiWindowMode() {
        assertTrue(canLaunchAdjacentMultiInstance(isLargeScreen = true, isInMultiWindowMode = false, sdkInt = Build.VERSION_CODES.N))
        assertTrue(canLaunchAdjacentMultiInstance(isLargeScreen = false, isInMultiWindowMode = true, sdkInt = Build.VERSION_CODES.N))
        assertFalse(canLaunchAdjacentMultiInstance(isLargeScreen = false, isInMultiWindowMode = false, sdkInt = Build.VERSION_CODES.N))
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
    fun adjacentWindowHomeClosesSidePaneOnlyWhileInMultiWindow() {
        assertEquals(
            AdjacentWindowHomeAction.CLOSE_ADJACENT_WINDOW,
            resolveAdjacentWindowHomeAction(isAdjacentWindow = true, isInMultiWindowMode = true),
        )
        assertEquals(
            AdjacentWindowHomeAction.RETURN_TO_MAIN_HOME,
            resolveAdjacentWindowHomeAction(isAdjacentWindow = true, isInMultiWindowMode = false),
        )
        assertEquals(
            AdjacentWindowHomeAction.RETURN_TO_MAIN_HOME,
            resolveAdjacentWindowHomeAction(isAdjacentWindow = false, isInMultiWindowMode = true),
        )
    }

    @Test
    fun adjacentWindowReusesVisibleSidePaneAndSkipsSelfRelaunch() {
        assertTrue(shouldReuseVisibleAdjacentVideoWindow(isAlive = true, isStarted = true, isInMultiWindowMode = true))
        assertFalse(shouldReuseVisibleAdjacentVideoWindow(isAlive = true, isStarted = false, isInMultiWindowMode = true))
        assertFalse(shouldReuseVisibleAdjacentVideoWindow(isAlive = true, isStarted = true, isInMultiWindowMode = false))

        assertTrue(
            shouldSkipAdjacentSelfRelaunch(
                isCallerAdjacentWindow = true,
                callerBvid = "BV1xx411c7mD",
                targetBvid = " bv1xx411c7md ",
            ),
        )
        assertFalse(
            shouldSkipAdjacentSelfRelaunch(
                isCallerAdjacentWindow = true,
                callerBvid = "BV1xx411c7mD",
                targetBvid = "BV1yy411c7mD",
            ),
        )
        assertFalse(
            shouldSkipAdjacentSelfRelaunch(
                isCallerAdjacentWindow = false,
                callerBvid = "BV1xx411c7mD",
                targetBvid = "BV1xx411c7mD",
            ),
        )
    }

    @Test
    fun videoActivityExitCleanupIgnoresPlaybackTakenOverByOtherWindow() {
        assertTrue(
            shouldVideoActivityCleanupPlaybackOnExit(
                ownedBvid = "BV1A",
                managerCurrentBvid = "BV1A",
                managerIsSamePlayer = true,
                isResumedOwner = true,
            ),
        )
        assertFalse(
            shouldVideoActivityCleanupPlaybackOnExit(
                ownedBvid = "BV1A",
                managerCurrentBvid = "BV1B",
                managerIsSamePlayer = true,
                isResumedOwner = true,
            ),
        )
        assertFalse(
            shouldVideoActivityCleanupPlaybackOnExit(
                ownedBvid = "BV1A",
                managerCurrentBvid = "BV1A",
                managerIsSamePlayer = false,
                isResumedOwner = true,
            ),
        )
    }

    @Test
    fun adjacentTaskRemovalAndMultiWindowVisibilityFollowSplitScreenLifecycle() {
        assertTrue(shouldFinishAndRemoveAdjacentTask(isAdjacentWindow = true, isTaskRoot = true, sdkInt = Build.VERSION_CODES.LOLLIPOP))
        assertFalse(shouldFinishAndRemoveAdjacentTask(isAdjacentWindow = false, isTaskRoot = true, sdkInt = Build.VERSION_CODES.LOLLIPOP))
        assertFalse(shouldFinishAndRemoveAdjacentTask(isAdjacentWindow = true, isTaskRoot = false, sdkInt = Build.VERSION_CODES.LOLLIPOP))

        assertTrue(shouldTreatChildWindowAsVisible(visualWorkAllowed = true, lifecycleState = Lifecycle.State.STARTED, isInMultiWindowMode = true))
        assertFalse(shouldTreatChildWindowAsVisible(visualWorkAllowed = true, lifecycleState = Lifecycle.State.STARTED, isInMultiWindowMode = false))
        assertTrue(shouldTreatChildWindowAsVisible(visualWorkAllowed = true, lifecycleState = Lifecycle.State.RESUMED, isInMultiWindowMode = false))
        assertFalse(shouldTreatChildWindowAsVisible(visualWorkAllowed = false, lifecycleState = Lifecycle.State.RESUMED, isInMultiWindowMode = true))
    }

    @Test
    fun imagePreviewMatchesOnlyOriginatingWindow() {
        assertTrue(
            com.android.purebilibili.feature.dynamic.components.doesImagePreviewMatchWindow(
                requestHostWindowId = 1001,
                currentHostWindowId = 1001,
            ),
        )
        assertFalse(
            com.android.purebilibili.feature.dynamic.components.doesImagePreviewMatchWindow(
                requestHostWindowId = 1001,
                currentHostWindowId = 2002,
            ),
        )
        assertFalse(
            com.android.purebilibili.feature.dynamic.components.doesImagePreviewMatchWindow(
                requestHostWindowId = null,
                currentHostWindowId = 1001,
            ),
        )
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
    fun subtitleDropRecognizerMatchesExtensionsAndMimeTypes() {
        assertTrue(isSupportedSubtitleDropFileName("episode01.srt"))
        assertTrue(isSupportedSubtitleDropFileName("subs.ASS"))
        assertTrue(isSupportedSubtitleDropFileName("captions.vtt"))
        assertTrue(isSupportedSubtitleDropFileName("unknown", "application/x-subrip"))
        assertFalse(isSupportedSubtitleDropFileName("photo.png", "image/png"))
        assertFalse(isSupportedSubtitleDropFileName(null, null))
    }

    @Test
    fun bilibiliLinkDropExtractorFiltersValidBilibiliTargets() {
        assertNotNull(extractDroppableBilibiliLink("https://www.bilibili.com/video/BV1xx411c7mD"))
        assertNotNull(extractDroppableBilibiliLink("BV1xx411c7mD"))
        assertNull(extractDroppableBilibiliLink("   "))
        assertNull(extractDroppableBilibiliLink("https://example.com/unrelated"))
    }

    @Test
    fun subtitleDropBridgeRoutesOnlyToTargetWindowAndRejectsWithoutSubscriber() {
        val windowA = 10101
        val windowB = 20202
        val fakeUri = mockk<Uri>(relaxed = true)
        var receivedA = 0
        var receivedB = 0

        assertFalse(ExternalSubtitleDropBridge.hasHandler(windowA))
        assertFalse(
            ExternalSubtitleDropBridge.dispatchToWindow(
                windowA,
                DroppedExternalSubtitle(windowToken = windowA, uri = fakeUri, displayName = "a.srt"),
            )
        )

        val unregisterA = ExternalSubtitleDropBridge.registerHandler(windowA) {
            receivedA += 1
            true
        }
        val unregisterB = ExternalSubtitleDropBridge.registerHandler(windowB) {
            receivedB += 1
            true
        }
        try {
            assertTrue(
                ExternalSubtitleDropBridge.dispatchToWindow(
                    windowA,
                    DroppedExternalSubtitle(windowToken = windowA, uri = fakeUri, displayName = "a.srt"),
                )
            )
            assertEquals(1, receivedA)
            assertEquals(0, receivedB)
        } finally {
            unregisterA()
            unregisterB()
        }
        assertFalse(ExternalSubtitleDropBridge.hasHandler(windowA))
    }
}
