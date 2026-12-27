package top.yukonga.miuix.kmp.nav.gesture

import androidx.compose.animation.core.Animatable
import androidx.compose.runtime.BroadcastFrameClock
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import top.yukonga.miuix.kmp.nav.runtime.settleCancel
import top.yukonga.miuix.kmp.nav.transition.NavMotion
import top.yukonga.miuix.kmp.nav.transition.NavSwipeEdge

class NavPredictiveBackDriverTest {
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
    fun reservedDepthPreservesDecisionTravelAndRegrabAnchor() = runTest {
        val driver = Animatable(0.8f)
        val decision = mutableListOf<Float>()
        val visual = mutableListOf<Float>()
        drivePredictiveBack(
            events = flowOf(event(0f), event(0.5f), event(1f), event(0f)),
            animatedTop = driver,
            topIndex = 1,
            motion = NavMotion(previewFraction = 0.44f),
            onProgressApplied = {
                decision += it
                visual += driver.value
            },
        )
        assertEquals(0.7f, decision[1], 0.0001f)
        assertEquals(0.8f, visual.first(), 0.0001f)
        assertEquals(0.56f, visual[2], 0.0001f)
        assertEquals(visual.first(), visual.last(), 0.0001f)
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
    fun regrabInterruptsCancelWithoutResettingToRest() = runTest {
        val driver = Animatable(0.65f)
        val restore = launch(BroadcastFrameClock(), start = CoroutineStart.UNDISPATCHED) {
            driver.settleCancel(target = 1f, spec = NavMotion.Default.cancel)
        }
        val applied = mutableListOf<Float>()

        drivePredictiveBack(
            events = flowOf(event(0f), event(0.1f)),
            animatedTop = driver,
            topIndex = 1,
            onProgressApplied = { applied += it },
        )
        restore.join()

        assertTrue(restore.isCancelled)
        assertEquals(0.35f, applied[0], 0.0001f)
        assertEquals(0.45f, applied[1], 0.0001f)
        assertEquals(0.55f, driver.value, 0.0001f)
    }

    @Test
    fun reversingNewFingerTravelReturnsToGrabPosition() = runTest {
        val driver = Animatable(0.65f)
        val applied = mutableListOf<Float>()
        drivePredictiveBack(
            events = flowOf(event(0f), event(0.2f), event(0.05f), event(0f)),
            animatedTop = driver,
            topIndex = 1,
            onProgressApplied = { applied += it },
        )

        assertEquals(0.55f, applied[1], 0.0001f)
        assertEquals(0.4f, applied[2], 0.0001f)
        assertEquals(0.65f, driver.value, 0.0001f)
    }

    @Test
    fun supersededStreamCannotMoveOrPublishIntoNewGesture() = runTest {
        val driver = Animatable(0.65f)
        var active = true
        val applied = mutableListOf<Float>()
        drivePredictiveBack(
            events = flow {
                emit(event(0f))
                active = false
                // A newer gesture already owns this position before the old queued event arrives.
                driver.snapTo(0.8f)
                emit(event(0.4f))
            },
            animatedTop = driver,
            topIndex = 1,
            isActive = { active },
            onProgressApplied = { applied += it },
        )

        assertEquals(1, applied.size)
        assertEquals(0.8f, driver.value, 0.0001f)
    }

    private fun event(progress: Float) = NavBackEvent(
        progress = progress,
        swipeEdge = NavSwipeEdge.Left,
        touchY = 400f,
    )
}
