package com.android.purebilibili.core.ui

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class DecorativeAnimationGateTest {

    @Test
    fun `interactive visibility stays active without focus or decorative motion while gating offscreen and hidden pages`() {
        val gate = DecorativeAnimationGate()
        assertFalse(gate.interactiveVisible)
        assertFalse(gate.active)

        gate.inViewport = true
        gate.resumed = true
        gate.pageActive = true
        gate.allowed = false
        assertTrue(gate.interactiveVisible)
        assertFalse(gate.active)

        gate.allowed = true
        assertTrue(gate.interactiveVisible)
        assertTrue(gate.active)

<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        gate.motionLocked = true
        assertTrue(gate.interactiveVisible)
        assertFalse(gate.active)

        gate.motionLocked = false
        assertTrue(gate.active)

<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        gate.pageActive = false
        assertFalse(gate.interactiveVisible)

        gate.pageActive = true
        gate.inViewport = false
        assertFalse(gate.interactiveVisible)
        assertFalse(gate.active)

        gate.inViewport = true
        gate.resumed = false
        assertFalse(gate.interactiveVisible)
        assertFalse(gate.active)
    }
}
