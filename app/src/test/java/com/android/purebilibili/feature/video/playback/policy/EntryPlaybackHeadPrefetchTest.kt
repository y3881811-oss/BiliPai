package com.android.purebilibili.feature.video.playback.policy

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.player.buildPlaybackCacheKey
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
import com.android.purebilibili.core.player.buildPlaybackCacheKey
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.player.buildPlaybackCacheKey
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.player.buildPlaybackCacheKey
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.player.buildPlaybackCacheKey
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.player.buildPlaybackCacheKey
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.player.buildPlaybackCacheKey
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class EntryPlaybackHeadPrefetchTest {

    private val videoUrl = "https://upos-sz-mirrorcos.bilivideo.com/upgcxcode/01/02/video.m4s?e=123"
    private val audioUrl = "https://upos-sz-mirrorcos.bilivideo.com/upgcxcode/01/02/audio.m4s?e=456"

    @Test
    fun plansVideoAndAudioTargetsUsingCdnCacheKeysWhileEntryTransitionWaits() {
        val targets = resolveEntryPlaybackHeadPrefetchTargets(
            videoUrl = videoUrl,
            audioUrl = audioUrl,
            cdnCacheKeysByUrl = mapOf(videoUrl to "cdn:video-key"),
            hasProvisionalPlayer = false,
            playbackStartAllowed = false,
            isDataSaverActive = false,
            isAudioOnlyMode = false,
        )
        assertEquals(2, targets.size)
        assertEquals("cdn:video-key", targets[0].cacheKey)
        assertEquals(ENTRY_VIDEO_HEAD_PREFETCH_BYTES, targets[0].lengthBytes)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        assertEquals("https://upos-sz-mirrorcos.bilivideo.com/upgcxcode/01/02/audio.m4s", targets[1].cacheKey)
=======
        val playbackMirror = "https://upos-sz-mirrorali.bilivideo.com/upgcxcode/01/02/audio.m4s?e=789"
        assertEquals(buildPlaybackCacheKey(playbackMirror, null), targets[1].cacheKey)
        assertTrue(targets[1].cacheKey != buildPlaybackCacheKey(videoUrl, null))
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        val playbackMirror = "https://upos-sz-mirrorali.bilivideo.com/upgcxcode/01/02/audio.m4s?e=789"
        assertEquals(buildPlaybackCacheKey(playbackMirror, null), targets[1].cacheKey)
        assertTrue(targets[1].cacheKey != buildPlaybackCacheKey(videoUrl, null))
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        val playbackMirror = "https://upos-sz-mirrorali.bilivideo.com/upgcxcode/01/02/audio.m4s?e=789"
        assertEquals(buildPlaybackCacheKey(playbackMirror, null), targets[1].cacheKey)
        assertTrue(targets[1].cacheKey != buildPlaybackCacheKey(videoUrl, null))
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        val playbackMirror = "https://upos-sz-mirrorali.bilivideo.com/upgcxcode/01/02/audio.m4s?e=789"
        assertEquals(buildPlaybackCacheKey(playbackMirror, null), targets[1].cacheKey)
        assertTrue(targets[1].cacheKey != buildPlaybackCacheKey(videoUrl, null))
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        val playbackMirror = "https://upos-sz-mirrorali.bilivideo.com/upgcxcode/01/02/audio.m4s?e=789"
        assertEquals(buildPlaybackCacheKey(playbackMirror, null), targets[1].cacheKey)
        assertTrue(targets[1].cacheKey != buildPlaybackCacheKey(videoUrl, null))
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        val playbackMirror = "https://upos-sz-mirrorali.bilivideo.com/upgcxcode/01/02/audio.m4s?e=789"
        assertEquals(buildPlaybackCacheKey(playbackMirror, null), targets[1].cacheKey)
        assertTrue(targets[1].cacheKey != buildPlaybackCacheKey(videoUrl, null))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        val playbackMirror = "https://upos-sz-mirrorali.bilivideo.com/upgcxcode/01/02/audio.m4s?e=789"
        assertEquals(buildPlaybackCacheKey(playbackMirror, null), targets[1].cacheKey)
        assertTrue(targets[1].cacheKey != buildPlaybackCacheKey(videoUrl, null))
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        assertEquals(ENTRY_AUDIO_HEAD_PREFETCH_BYTES, targets[1].lengthBytes)
    }

    @Test
    fun skipsPrefetchWhenProvisionalActiveOrStartAllowedOrDataSaverOn() {
        assertTrue(
            resolveEntryPlaybackHeadPrefetchTargets(
                videoUrl = videoUrl,
                audioUrl = audioUrl,
                cdnCacheKeysByUrl = emptyMap(),
                hasProvisionalPlayer = true,
                playbackStartAllowed = false,
                isDataSaverActive = false,
                isAudioOnlyMode = false,
            ).isEmpty()
        )
        assertTrue(
            resolveEntryPlaybackHeadPrefetchTargets(
                videoUrl = videoUrl,
                audioUrl = audioUrl,
                cdnCacheKeysByUrl = emptyMap(),
                hasProvisionalPlayer = false,
                playbackStartAllowed = true,
                isDataSaverActive = false,
                isAudioOnlyMode = false,
            ).isEmpty()
        )
        assertTrue(
            resolveEntryPlaybackHeadPrefetchTargets(
                videoUrl = videoUrl,
                audioUrl = audioUrl,
                cdnCacheKeysByUrl = emptyMap(),
                hasProvisionalPlayer = false,
                playbackStartAllowed = false,
                isDataSaverActive = true,
                isAudioOnlyMode = false,
            ).isEmpty()
        )
    }

    @Test
    fun audioOnlyModeSkipsVideoAndLocalFilesAreIgnored() {
        val audioOnly = resolveEntryPlaybackHeadPrefetchTargets(
            videoUrl = videoUrl,
            audioUrl = audioUrl,
            cdnCacheKeysByUrl = emptyMap(),
            hasProvisionalPlayer = false,
            playbackStartAllowed = false,
            isDataSaverActive = false,
            isAudioOnlyMode = true,
        )
        assertEquals(1, audioOnly.size)
        assertEquals(audioUrl, audioOnly[0].url)

        val localFile = resolveEntryPlaybackHeadPrefetchTargets(
            videoUrl = "file:///storage/emulated/0/video.mp4",
            audioUrl = null,
            cdnCacheKeysByUrl = emptyMap(),
            hasProvisionalPlayer = false,
            playbackStartAllowed = false,
            isDataSaverActive = false,
            isAudioOnlyMode = false,
        )
        assertTrue(localFile.isEmpty())
    }
}
