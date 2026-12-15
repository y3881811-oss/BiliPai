package com.android.purebilibili.navigation3.predictiveback

import com.android.purebilibili.navigation3.BiliPaiNavKey
<<<<<<< HEAD
import kotlin.test.Test
import kotlin.test.assertFalse
=======
import top.yukonga.miuix.kmp.nav.transition.NavSettleSpec
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertSame
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
import kotlin.test.assertTrue

class FullscreenVideoSwitchTransitionPolicyTest {

    @Test
    fun `fullscreen video detail without card morph uses fullscreen switch transition`() {
        assertTrue(
            shouldUseFullscreenVideoSwitchTransition(
                targetKey = BiliPaiNavKey.VideoDetail(bvid = "BV1xx411c7mD", fullscreen = true),
                cardMorphAvailable = false,
            )
        )
    }

    @Test
    fun `card morph or portrait video detail does not override default transition`() {
        assertFalse(
            shouldUseFullscreenVideoSwitchTransition(
                targetKey = BiliPaiNavKey.VideoDetail(bvid = "BV1xx411c7mD", fullscreen = true),
                cardMorphAvailable = true,
            )
        )
        assertFalse(
            shouldUseFullscreenVideoSwitchTransition(
                targetKey = BiliPaiNavKey.VideoDetail(bvid = "BV1xx411c7mD", fullscreen = false),
                cardMorphAvailable = false,
            )
        )
        assertFalse(
            shouldUseFullscreenVideoSwitchTransition(
                targetKey = BiliPaiNavKey.MainHost,
                cardMorphAvailable = false,
            )
        )
    }
<<<<<<< HEAD
=======

    @Test
    fun `reduced motion uses instant zero duration transition for fullscreen switch`() {
        val reduced = fullscreenVideoSwitchNavTransition(reduceMotion = true)
        val normal = fullscreenVideoSwitchNavTransition(reduceMotion = false)

        assertSame(InstantPageNavTransition, reduced)
        assertEquals(0, (reduced.motion.programmatic as NavSettleSpec.Tween).durationMillis)
        assertEquals(
            FULLSCREEN_VIDEO_SWITCH_DURATION_MILLIS,
            (normal.motion.programmatic as NavSettleSpec.Tween).durationMillis,
        )
    }
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
}
