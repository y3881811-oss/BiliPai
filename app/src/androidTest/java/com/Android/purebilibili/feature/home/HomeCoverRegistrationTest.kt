package com.android.purebilibili.feature.home

import androidx.compose.foundation.text.BasicText
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.runtime.mutableStateOf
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
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.mutableStateOf
import com.android.purebilibili.core.util.HomeCoverViewport
import com.android.purebilibili.feature.home.components.cards.LocalHomeCoverViewport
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
import androidx.compose.ui.test.junit4.createComposeRule
import com.android.purebilibili.core.util.HomeCoverReturnPrefetchEntry
import com.android.purebilibili.core.util.HomeCoverReturnPrefetchRegistry
import com.android.purebilibili.feature.home.components.cards.RegisterVisibleHomeCover
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue

class HomeCoverRegistrationTest {
    @get:Rule val rule = createComposeRule()

    @Before fun clearRegistry() = HomeCoverReturnPrefetchRegistry.clearForTest()
    @After fun cleanRegistry() = HomeCoverReturnPrefetchRegistry.clearForTest()

    @Test
    fun unrelatedRecompositionKeepsRecencyAndReentryRefreshesItWithoutDiscardingReturnSnapshot() {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        val viewport = HomeCoverViewport()
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        val viewport = HomeCoverViewport()
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        val viewport = HomeCoverViewport()
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        val viewport = HomeCoverViewport()
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        val viewport = HomeCoverViewport()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        val viewport = HomeCoverViewport()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val visible = mutableStateOf(true)
        val label = mutableStateOf("initial")
        val first = HomeCoverReturnPrefetchEntry("BV_A", "a", "a", 320, 200)
        val second = HomeCoverReturnPrefetchEntry("BV_B", "b", "b", 320, 200)
        rule.setContent {
            // Update surrounding UI without changing cover visibility or identity.
            val text = label.value
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            RegisterVisibleHomeCover(visible.value, "BV_A", "a", "a", 320, 200)
=======
            CompositionLocalProvider(LocalHomeCoverViewport provides viewport) {
                RegisterVisibleHomeCover(visible.value, "BV_A", "a", "a", 320, 200)
            }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            CompositionLocalProvider(LocalHomeCoverViewport provides viewport) {
                RegisterVisibleHomeCover(visible.value, "BV_A", "a", "a", 320, 200)
            }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            CompositionLocalProvider(LocalHomeCoverViewport provides viewport) {
                RegisterVisibleHomeCover(visible.value, "BV_A", "a", "a", 320, 200)
            }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            CompositionLocalProvider(LocalHomeCoverViewport provides viewport) {
                RegisterVisibleHomeCover(visible.value, "BV_A", "a", "a", 320, 200)
            }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            CompositionLocalProvider(LocalHomeCoverViewport provides viewport) {
                RegisterVisibleHomeCover(visible.value, "BV_A", "a", "a", 320, 200)
            }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            CompositionLocalProvider(LocalHomeCoverViewport provides viewport) {
                RegisterVisibleHomeCover(visible.value, "BV_A", "a", "a", 320, 200)
            }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            BasicText(text)
        }
        rule.runOnIdle {
            assertEquals(listOf(first), HomeCoverReturnPrefetchRegistry.snapshot())
            HomeCoverReturnPrefetchRegistry.onCardVisible(second)
            label.value = "updated"
        }
        rule.runOnIdle {
            assertEquals(listOf(second, first), HomeCoverReturnPrefetchRegistry.snapshot())
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            assertEquals(listOf(first), viewport.snapshot())
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            assertEquals(listOf(first), viewport.snapshot())
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            assertEquals(listOf(first), viewport.snapshot())
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            assertEquals(listOf(first), viewport.snapshot())
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            assertEquals(listOf(first), viewport.snapshot())
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            assertEquals(listOf(first), viewport.snapshot())
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            visible.value = false
        }
        rule.runOnIdle {
            assertEquals(listOf(second, first), HomeCoverReturnPrefetchRegistry.snapshot())
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            assertTrue(viewport.snapshot().isEmpty())
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            assertTrue(viewport.snapshot().isEmpty())
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            assertTrue(viewport.snapshot().isEmpty())
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            assertTrue(viewport.snapshot().isEmpty())
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            assertTrue(viewport.snapshot().isEmpty())
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            assertTrue(viewport.snapshot().isEmpty())
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            visible.value = true
        }
        rule.runOnIdle {
            assertEquals(listOf(first, second), HomeCoverReturnPrefetchRegistry.snapshot())
        }
    }

    @Test
    fun measurementAndCoverIdentityChangesPublishExactDecodeSource() {
        val measured = mutableStateOf(false)
        val cover = mutableStateOf("a")
        rule.setContent {
            RegisterVisibleHomeCover(
                allowed = true,
                bvid = "BV_${cover.value}",
                url = cover.value,
                cacheKey = cover.value,
                widthPx = if (measured.value) 640 else 0,
                heightPx = if (measured.value) 400 else 0,
            )
        }
        rule.runOnIdle {
            assertTrue(HomeCoverReturnPrefetchRegistry.snapshot().isEmpty())
            measured.value = true
        }
        rule.runOnIdle {
            assertEquals(
                HomeCoverReturnPrefetchEntry("BV_a", "a", "a", 640, 400),
                HomeCoverReturnPrefetchRegistry.snapshot().single(),
            )
            cover.value = "b"
        }
        rule.runOnIdle {
            assertEquals(
                listOf(
                    HomeCoverReturnPrefetchEntry("BV_b", "b", "b", 640, 400),
                    HomeCoverReturnPrefetchEntry("BV_a", "a", "a", 640, 400),
                ),
                HomeCoverReturnPrefetchRegistry.snapshot(),
            )
        }
    }
}
