package com.android.purebilibili.navigation3

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.runtime.SideEffect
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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.unit.dp
import com.android.purebilibili.core.ui.transition.StaggeredGridReturnScrollAnchorEffect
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.navigation3.runtime.NavBackStack
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import java.util.concurrent.atomic.AtomicInteger
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import top.yukonga.miuix.kmp.nav.core.LocalNavEntryContentVisible
import top.yukonga.miuix.kmp.nav.core.NavDisplayEffects
import top.yukonga.miuix.kmp.nav.transition.NavTransition
import top.yukonga.miuix.kmp.nav.transition.NavTransitions

class NavCoveredContentUiTest {
    @get:Rule
    val composeRule = createComposeRule()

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
    fun coveredGridRestoresOffsetOnlyWithinSameSessionEvenWhenPageStaysActive() {
        val visible = mutableStateOf(true)
        val generation = mutableStateOf(1L)
        lateinit var grid: LazyStaggeredGridState
        composeRule.setContent {
            grid = rememberLazyStaggeredGridState()
            CompositionLocalProvider(LocalNavEntryContentVisible provides visible.value) {
                StaggeredGridReturnScrollAnchorEffect(true, generation.value) { grid }
                LazyVerticalStaggeredGrid(
                    columns = StaggeredGridCells.Fixed(1),
                    state = grid,
                    modifier = Modifier.height(160.dp),
                ) {
                    for (id in 1..20) {
                        item(key = id, contentType = "card") { Box(Modifier.height(100.dp)) }
                    }
                }
            }
        }
        composeRule.runOnIdle { grid.requestScrollToItem(5, 18) }
        composeRule.runOnIdle { visible.value = false }
        composeRule.runOnIdle { grid.requestScrollToItem(2) }
        composeRule.runOnIdle {
            assertEquals(2, grid.firstVisibleItemIndex)
            visible.value = true
        }
        composeRule.runOnIdle {
            assertEquals(5, grid.firstVisibleItemIndex)
            assertEquals(18, grid.firstVisibleItemScrollOffset)
            visible.value = false
        }
        composeRule.runOnIdle {
            generation.value = 2L
            grid.requestScrollToItem(0)
        }
        composeRule.runOnIdle { visible.value = true }
        composeRule.runOnIdle { assertEquals(0, grid.firstVisibleItemIndex) }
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
    fun changingNavigationStyleKeepsCoveredWorkPausedAndModalBackgroundVisible() {
        val stack = NavBackStack<BiliPaiNavKey>(BiliPaiNavKey.Settings, BiliPaiNavKey.AnimationSettings)
        val transition = mutableStateOf<NavTransition>(NavTransitions.MiuixDefault)
        val sourceColor = mutableStateOf(Color.Red)
        val sourceDraws = AtomicInteger()
        var sourceVisible = true
        lateinit var sourceLifecycle: Lifecycle
        composeRule.setContent {
            BiliPaiAndroidXNavDisplay(
                backStack = stack,
                onBack = { stack.removeLastOrNull() },
                transition = transition.value,
                effects = NavDisplayEffects.None,
                motion = {
                    entry<BiliPaiNavKey.Settings> {}
                    entry<BiliPaiNavKey.AnimationSettings> {}
                },
            ) { route ->
                if (route == BiliPaiNavKey.Settings) {
                    val visible = LocalNavEntryContentVisible.current
                    val lifecycle = LocalLifecycleOwner.current.lifecycle
                    SideEffect {
                        sourceVisible = visible
                        sourceLifecycle = lifecycle
                    }
                    Box(Modifier.fillMaxSize().drawWithContent {
                        sourceDraws.incrementAndGet()
                        drawRect(sourceColor.value)
                        drawContent()
                    })
                } else {
                    Box(Modifier.fillMaxSize())
                }
            }
        }

        for (style in listOf(NavTransitions.MiuixDefault, NavTransitions.None)) {
            composeRule.runOnIdle { transition.value = style }
            composeRule.runOnIdle {
                assertFalse(sourceVisible)
                assertEquals(Lifecycle.State.CREATED, sourceLifecycle.currentState)
            }
            val before = sourceDraws.get()
            composeRule.runOnIdle { sourceColor.value = if (sourceColor.value == Color.Red) Color.Blue else Color.Red }
            composeRule.runOnIdle { assertEquals(before, sourceDraws.get()) }
        }

        // 弹层的背景仍露出，切换到这种方式时必须重新启用来源页。
        composeRule.runOnIdle { transition.value = NavTransitions.Modal }
        composeRule.runOnIdle {
            assertTrue(sourceVisible)
            assertEquals(Lifecycle.State.STARTED, sourceLifecycle.currentState)
        }
        val modalDraws = sourceDraws.get()
        composeRule.runOnIdle { sourceColor.value = Color.Green }
        composeRule.runOnIdle { assertTrue(sourceDraws.get() > modalDraws) }

        composeRule.runOnIdle { transition.value = NavTransitions.MiuixDefault }
        composeRule.runOnIdle {
            assertFalse(sourceVisible)
            assertEquals(Lifecycle.State.CREATED, sourceLifecycle.currentState)
        }
        composeRule.runOnIdle { stack.removeLastOrNull() }
        composeRule.runOnIdle {
            assertTrue(sourceVisible)
            assertEquals(Lifecycle.State.RESUMED, sourceLifecycle.currentState)
        }
    }
}
