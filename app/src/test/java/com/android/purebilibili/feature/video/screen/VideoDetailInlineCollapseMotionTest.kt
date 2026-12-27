package com.android.purebilibili.feature.video.screen

import androidx.compose.runtime.AbstractApplier
import androidx.compose.runtime.BroadcastFrameClock
import androidx.compose.runtime.Composition
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Recomposer
import androidx.compose.runtime.snapshots.Snapshot
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import com.android.purebilibili.feature.video.policy.VideoDetailScrollUpdate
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Velocity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import com.android.purebilibili.feature.video.policy.reduceVideoDetailPostScroll
import com.android.purebilibili.feature.video.policy.reduceVideoDetailPreScroll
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
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class VideoDetailInlineCollapseMotionTest {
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
    fun reversalAndDetachedTabCannotPauseOrMoveTheNewPlayer() = runTest {
        val state = InlinePortraitPlayerCollapseState()
        val commands = mutableListOf<Boolean>()
        state.onSettled = { commands.add(it) }
        val scroll = object : NestedScrollConnection {
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset =
                Offset(0f, state.consumeScroll(reduceVideoDetailPreScroll(state.offsetPx, available.y, -240f, true, false)))

            override fun onPostScroll(consumed: Offset, available: Offset, source: NestedScrollSource): Offset =
                Offset(0f, state.consumeScroll(reduceVideoDetailPostScroll(state.offsetPx, available.y, -240f, true, false)))
        }
        val connection = PlayerCollapseFlingConnection(scroll, state, 240f, 400f, null)
        val up = Offset(0f, -240f)
        val drag = NestedScrollSource.UserInput
        connection.onPreScroll(up, drag)
        connection.onPostScroll(Offset.Zero, Offset(0f, 210f), drag)
        connection.onPreFling(Velocity.Zero)
        connection.onPostFling(Velocity.Zero, Velocity.Zero)
        assertEquals(0f, state.offsetPx, 0f)
        assertTrue(commands.isEmpty())

        connection.onPreScroll(up, drag)
        connection.onPreFling(Velocity.Zero)
        connection.onPostFling(Velocity.Zero, Velocity.Zero)
        assertEquals(listOf(true), commands)
        connection.onPostScroll(Offset.Zero, Offset(0f, 160f), drag)
        connection.onPreFling(Velocity.Zero)
        connection.detach()
        connection.onPostFling(Velocity.Zero, Velocity.Zero)
        assertEquals(Offset.Zero, connection.onPreScroll(up, NestedScrollSource.SideEffect))
        assertEquals(-80f, state.offsetPx, 0f)
        assertEquals(listOf(true), commands)
    }

    @Test
    fun reducedMotionSettlesOnlyPlayerDragsAndLeavesListVelocityAvailable() = runTest {
        val state = InlinePortraitPlayerCollapseState()
        val scroll = object : NestedScrollConnection {
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                val change = reduceVideoDetailPreScroll(state.offsetPx, available.y, -240f, true, false)
                return Offset(0f, state.consumeScroll(change))
            }
        }
        val connection = PlayerCollapseFlingConnection(scroll, state, 240f, 400f, null)
        val fling = Velocity(0f, -800f)
        val commands = mutableListOf<Boolean>()
        state.onSettled = { commands.add(it) }
        assertEquals(Offset(0f, -40f), connection.onPreScroll(Offset(0f, -40f), NestedScrollSource.UserInput))
        assertEquals(Velocity.Zero, connection.onPreFling(fling))
        assertEquals(Velocity.Zero, connection.onPostFling(Velocity.Zero, fling))
        assertEquals(-240f, state.offsetPx, 0f)
        assertEquals(listOf(true), commands)
        state.updateOffset(-60f)
        connection.onPreScroll(Offset(0f, -30f), NestedScrollSource.UserInput)
        connection.onPreFling(fling)
        state.holdForRelatedNavigation()
        connection.onPostFling(Velocity.Zero, fling)
        assertEquals(-90f, state.offsetPx, 0f)
        assertEquals(listOf(true), commands)
        state.updateOffset(-60f)
        connection.onPreFling(fling)
        connection.onPostFling(fling, Velocity.Zero)
        assertEquals(-60f, state.offsetPx, 0f)
        connection.onPreScroll(Offset(0f, -10f), NestedScrollSource.UserInput)
        connection.onPreFling(fling)
        state.restore()
        connection.onPostFling(Velocity.Zero, fling)
        assertEquals(0f, state.offsetPx, 0f)
        state.reconcileLayout(true, 240f, 360f, 800f)
        connection.onPreScroll(Offset(0f, -120f), NestedScrollSource.UserInput)
        connection.onPreFling(fling)
        state.reconcileLayout(true, 400f, 800f, 900f)
        connection.onPostFling(Velocity.Zero, fling)
        assertEquals(-200f, state.offsetPx, 0f)
        assertEquals(listOf(true), commands)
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
    fun dragUpdatesViewportImmediatelyWithoutWaitingForAnimationFrame() = runTest {
        withMotion { state, motion, _ ->
            state.updateOffset(-120f)
            assertEquals(180.dp, motion.viewportHeight.value)
            assertEquals(0.5f, motion.progress.value, 0.001f)
            state.updateOffset(-240f)
            assertEquals(60.dp, motion.viewportHeight.value)
            assertEquals(1f, motion.progress.value, 0.001f)
        }
    }

    @Test
    fun restoreAnimatesFromCollapsedViewportAndNewDragImmediatelyTakesOver() = runTest {
        withMotion { state, motion, clock ->
            state.updateOffset(-240f)
            Snapshot.sendApplyNotifications()
            runCurrent()
            state.restore()
            Snapshot.sendApplyNotifications()
            runCurrent()
            assertEquals(60.dp, motion.viewportHeight.value)
            clock.sendFrame(0L)
            runCurrent()
            clock.sendFrame(150_000_000L)
            runCurrent()
            assertTrue(motion.viewportHeight.value > 60.dp)
            assertTrue(motion.viewportHeight.value < 300.dp)

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            state.consumeScroll(VideoDetailScrollUpdate(nextOffsetPx = -48f, consumedDeltaPx = -48f))
            assertEquals(252.dp, motion.viewportHeight.value)
            assertEquals(0.2f, motion.progress.value, 0.001f)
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
            val before = motion.viewportHeight.value.value
            val update = reduceVideoDetailPreScroll(state.dragStartOffset(), -8f, -240f, true, false)
            assertEquals(-8f, state.consumeScroll(update), 0.001f)
            assertEquals(before - 8f, motion.viewportHeight.value.value, 0.001f)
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
            Snapshot.sendApplyNotifications()
            runCurrent()
            clock.sendFrame(400_000_000L)
            runCurrent()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            assertEquals(252.dp, motion.viewportHeight.value)
=======
            assertEquals(before - 8f, motion.viewportHeight.value.value, 0.001f)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            assertEquals(before - 8f, motion.viewportHeight.value.value, 0.001f)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            assertEquals(before - 8f, motion.viewportHeight.value.value, 0.001f)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            assertEquals(before - 8f, motion.viewportHeight.value.value, 0.001f)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            assertEquals(before - 8f, motion.viewportHeight.value.value, 0.001f)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            assertEquals(before - 8f, motion.viewportHeight.value.value, 0.001f)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        }
    }

    private suspend fun TestScope.withMotion(
        block: suspend (InlinePortraitPlayerCollapseState, InlinePlayerCollapseMotion, BroadcastFrameClock) -> Unit,
    ) {
        val clock = BroadcastFrameClock()
        val recomposer = Recomposer(coroutineContext + clock)
        val composition = Composition(UnitApplier(), recomposer)
        val state = InlinePortraitPlayerCollapseState()
        lateinit var motion: InlinePlayerCollapseMotion
        try {
            composition.setContent {
                CompositionLocalProvider(LocalDensity provides Density(1f)) {
                    motion = rememberInlinePlayerCollapseMotion(
                        collapseState = state,
                        expandedHeight = 300.dp,
                        collapseRangePx = 240f,
                        compactForCommentTab = false,
                        hidePausedPlayerForComments = false,
                        isPortraitFullscreen = false,
                        expandForSharedReturn = false,
                        durationMillis = 300,
                    )
                }
            }
            runCurrent()
            block(state, motion, clock)
        } finally {
            composition.dispose()
            recomposer.cancel()
        }
    }

    private class UnitApplier : AbstractApplier<Unit>(Unit) {
        override fun insertTopDown(index: Int, instance: Unit) = Unit
        override fun insertBottomUp(index: Int, instance: Unit) = Unit
        override fun remove(index: Int, count: Int) = Unit
        override fun move(from: Int, to: Int, count: Int) = Unit
        override fun onClear() = Unit
    }
}
