package com.android.purebilibili.feature.home

import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Rule
import org.junit.Test

class HomeFeedNavigationCallbacksUiTest {
    @get:Rule val rule = createComposeRule()

    @Test
    fun hostChangesKeepCardCallbacksStableButUseTheLatestNavigation() {
        val generation = mutableIntStateOf(1)
        val calls = mutableListOf<String>()
        lateinit var current: HomeFeedNavigationCallbacks
        var received: HomeVideoClickRequest? = null
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        rule.setContent {
            val revision = generation.intValue
            val callbacks = rememberHomeFeedNavigationCallbacks(
                onVideoClick = { received = it; calls.add("video:$revision") },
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
        var commitVideoNavigation: (() -> Unit)? = null
        rule.setContent {
            val revision = generation.intValue
            val callbacks = rememberHomeFeedNavigationCallbacks(
                onVideoClick = { request, onNavigationCommitted ->
                    received = request
                    commitVideoNavigation = onNavigationCommitted
                    calls.add("video:$revision")
                },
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
                onUpClick = { calls.add("up:$revision:$it") },
                onLiveClick = { room, title, up -> calls.add("live:$revision:$room:$title:$up") },
            )
            SideEffect { current = callbacks }
        }
        rule.waitForIdle()
        val original = current
        rule.runOnIdle { generation.intValue = 2 }
        rule.waitForIdle()
        rule.runOnIdle {
            assertSame(original, current)
            assertSame(original.onVideoClick, current.onVideoClick)
            assertSame(original.onUpClick, current.onUpClick)
            assertSame(original.onLiveClick, current.onLiveClick)
            val request = HomeVideoClickRequest(
                bvid = "BV-current", cid = 456L, coverUrl = "current-cover",
                sourceRoute = "home?category=RECOMMEND",
            )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            original.onVideoClick(request)
=======
            original.onVideoClick(request) { calls.add("committed") }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
            original.onVideoClick(request) { calls.add("committed") }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            original.onVideoClick(request) { calls.add("committed") }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            original.onVideoClick(request) { calls.add("committed") }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            original.onVideoClick(request) { calls.add("committed") }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            original.onVideoClick(request) { calls.add("committed") }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            original.onVideoClick(request) { calls.add("committed") }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            original.onUpClick(123L)
            original.onLiveClick(789L, "标题", "UP")
            assertSame(request, received)
            assertEquals(listOf("video:2", "up:2:123", "live:2:789:标题:UP"), calls)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            checkNotNull(commitVideoNavigation).invoke()
            assertEquals("committed", calls.last())
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
            checkNotNull(commitVideoNavigation).invoke()
            assertEquals("committed", calls.last())
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            checkNotNull(commitVideoNavigation).invoke()
            assertEquals("committed", calls.last())
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            checkNotNull(commitVideoNavigation).invoke()
            assertEquals("committed", calls.last())
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            checkNotNull(commitVideoNavigation).invoke()
            assertEquals("committed", calls.last())
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            checkNotNull(commitVideoNavigation).invoke()
            assertEquals("committed", calls.last())
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            checkNotNull(commitVideoNavigation).invoke()
            assertEquals("committed", calls.last())
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        }
    }
}
