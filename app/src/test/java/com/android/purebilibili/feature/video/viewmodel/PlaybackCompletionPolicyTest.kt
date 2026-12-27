package com.android.purebilibili.feature.video.viewmodel

import androidx.media3.common.Player
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.core.store.PlaybackCompletionBehavior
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
import com.android.purebilibili.core.store.AutoExitFullscreenMode
import com.android.purebilibili.core.store.PlaybackCompletionBehavior
import com.android.purebilibili.data.model.response.Page
import com.android.purebilibili.data.model.response.ViewInfo
import com.android.purebilibili.feature.video.playback.next.PiliPlaybackOrder
import com.android.purebilibili.feature.video.playback.next.resolvePageWatchTarget
import com.android.purebilibili.feature.video.playback.coordinator.PlaybackCoordinator
import com.android.purebilibili.feature.video.playback.session.PlaybackSessionStore
import com.android.purebilibili.feature.video.ui.section.shouldAutoExitFullscreenOnPlaybackEnded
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
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class PlaybackCompletionPolicyTest {
    @Test
    fun `end timer only stops the selected video part`() {
        val selected = "BV1" to 123L
        assertTrue(shouldStopAfterCurrentPlayback(selected, "BV1", 123L))
        assertFalse(shouldStopAfterCurrentPlayback(selected, "BV1", 456L))
        assertFalse(shouldStopAfterCurrentPlayback(selected, "BV2", 123L))
        assertFalse(shouldStopAfterCurrentPlayback(null, "BV1", 123L))
    }

    @Test
    fun `audio mode leaves repeat decisions to audio queue`() {
        assertEquals(
            Player.REPEAT_MODE_OFF,
            resolvePlaybackCompletionRepeatMode(PlaybackCompletionBehavior.REPEAT_ONE, isInAudioMode = true),
        )
        assertEquals(
            Player.REPEAT_MODE_ONE,
            resolvePlaybackCompletionRepeatMode(PlaybackCompletionBehavior.REPEAT_ONE, isInAudioMode = false),
        )
    }

    @Test
    fun `comment interaction suppresses playback completion navigation`() {
        assertTrue(shouldSuppressPlaybackCompletionForCommentInteraction(true))
        assertFalse(shouldSuppressPlaybackCompletionForCommentInteraction(false))
    }

    @Test
    fun `explicit completion modes override both continuation switches at every boundary`() {
        val actions = mapOf(
            PlaybackCompletionBehavior.STOP_AFTER_CURRENT to PlaybackEndAction.STOP,
            PlaybackCompletionBehavior.PLAY_IN_ORDER to PlaybackEndAction.PLAY_NEXT_IN_PLAYLIST,
            PlaybackCompletionBehavior.REPEAT_ONE to PlaybackEndAction.REPEAT_CURRENT,
            PlaybackCompletionBehavior.LOOP_PLAYLIST to PlaybackEndAction.PLAY_NEXT_IN_PLAYLIST_LOOP
        )
        actions.forEach { (behavior, expected) ->
            listOf(false, true).forEach { external ->
                listOf(false, true).forEach { nextEnabled ->
                    listOf(false, true).forEach { listEnabled ->
                        listOf(false, true).forEach { hasPage ->
                            assertEquals(expected, resolvePlaybackEndAction(
                                behavior = behavior,
                                autoPlayEnabled = nextEnabled,
                                isExternalPlaylist = external,
                                externalPlaylistAutoContinueEnabled = listEnabled,
                                hasNextPage = hasPage,
                                hasNextSeasonEpisode = true
                            ))
                        }
                    }
                }
            }
        }
    }

    @Test
    fun `external auto remaining parts use next switch regardless of list switch`() {
        listOf(false, true).forEach { nextEnabled ->
            listOf(false, true).forEach { listEnabled ->
                assertEquals(
                    if (nextEnabled) PlaybackEndAction.AUTO_CONTINUE else PlaybackEndAction.STOP,
                    resolvePlaybackEndAction(
                        behavior = PlaybackCompletionBehavior.CONTINUE_CURRENT_LOGIC,
                        autoPlayEnabled = nextEnabled,
                        isExternalPlaylist = true,
                        externalPlaylistAutoContinueEnabled = listEnabled,
                        hasNextPage = true,
                        hasNextSeasonEpisode = true
                    ),
                    "remaining P: N=$nextEnabled L=$listEnabled"
                )
            }
        }
    }

    @Test
    fun `external auto video boundary uses list switch regardless of next switch or season`() {
        listOf(false, true).forEach { nextEnabled ->
            listOf(false, true).forEach { listEnabled ->
                listOf(false, true).forEach { hasSeason ->
                    assertEquals(
                        if (listEnabled) PlaybackEndAction.AUTO_CONTINUE else PlaybackEndAction.STOP,
                        resolvePlaybackEndAction(
                            behavior = PlaybackCompletionBehavior.CONTINUE_CURRENT_LOGIC,
                            autoPlayEnabled = nextEnabled,
                            isExternalPlaylist = true,
                            externalPlaylistAutoContinueEnabled = listEnabled,
                            hasNextPage = false,
                            hasNextSeasonEpisode = hasSeason
                        ),
                        "video boundary: N=$nextEnabled L=$listEnabled season=$hasSeason"
                    )
                }
            }
        }
    }

    @Test
    fun `non external auto retains page and season continuation but stops before related videos`() {
        listOf(false, true).forEach { nextEnabled ->
            listOf(false, true).forEach { listEnabled ->
                listOf(false to false, true to false, false to true, true to true).forEach { (page, season) ->
                    assertEquals(
                        if (nextEnabled && (page || season)) PlaybackEndAction.AUTO_CONTINUE else PlaybackEndAction.STOP,
                        resolvePlaybackEndAction(
                            behavior = PlaybackCompletionBehavior.CONTINUE_CURRENT_LOGIC,
                            autoPlayEnabled = nextEnabled,
                            isExternalPlaylist = false,
                            externalPlaylistAutoContinueEnabled = listEnabled,
                            hasNextPage = page,
                            hasNextSeasonEpisode = season
                        )
                    )
                }
            }
        }
    }

    @Test
    fun `repeat one maps to exoplayer repeat one mode`() {
        assertEquals(Player.REPEAT_MODE_ONE,
            resolvePlaybackCompletionRepeatMode(PlaybackCompletionBehavior.REPEAT_ONE))
    }

    @Test
    fun `non repeat one completion modes keep exoplayer repeat off`() {
        PlaybackCompletionBehavior.entries.filter { it != PlaybackCompletionBehavior.REPEAT_ONE }.forEach {
            assertEquals(Player.REPEAT_MODE_OFF, resolvePlaybackCompletionRepeatMode(it))
        }
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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

    @Test
    fun reversedPartsExitOnlyWhenPlaybackActuallyStops() {
        val bvid = "BV_REVERSED_ORDER_TEST"
        val pages = listOf(Page(cid = 1), Page(cid = 2), Page(cid = 3))
        val coordinator = PlaybackCoordinator(PlaybackSessionStore())
        fun exits(cid: Long, autoPlay: Boolean, switchAccepted: Boolean): Boolean {
            val next = resolvePageWatchTarget(ViewInfo(bvid = bvid, cid = cid, pages = pages))
            val action = coordinator.resolvePlaybackEnded(
                behavior = PlaybackCompletionBehavior.CONTINUE_CURRENT_LOGIC,
                autoPlayEnabled = autoPlay,
                isExternalPlaylist = false,
                externalPlaylistAutoContinueEnabled = false,
                hasNextPage = next != null,
                hasNextSeasonEpisode = false,
            )
            val continued = coordinator.executePlaybackEndAction(
                action = action,
                repeatCurrent = { error("unexpected repeat") },
                playNextInOrder = { _, _ -> error("unexpected ordered playback") },
                playNextFromPlaylistLoop = { _, _ -> error("unexpected loop") },
                autoContinue = { _, _ -> switchAccepted },
            )
            return shouldAutoExitFullscreenOnPlaybackEnded(
                AutoExitFullscreenMode.ALL_PARTS, true, Player.STATE_ENDED, continued,
            )
        }
        try {
            PiliPlaybackOrder.setReversed(0L, bvid, true)
            assertFalse(exits(3L, autoPlay = true, switchAccepted = true))
            assertTrue(exits(3L, autoPlay = true, switchAccepted = false))
            assertTrue(exits(3L, autoPlay = false, switchAccepted = true))
            assertTrue(exits(1L, autoPlay = true, switchAccepted = true))
        } finally {
            PiliPlaybackOrder.setReversed(0L, bvid, false)
        }
    }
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
}
