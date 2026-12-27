package com.android.purebilibili.feature.video.danmaku

import android.os.Build
import com.android.purebilibili.core.ui.adaptive.DeviceThermalTier
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.danmaku.engine.DanmakuRefreshPreference
import com.android.purebilibili.danmaku.engine.DanmakuRenderLoad
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.danmaku.engine.DanmakuRefreshPreference
import com.android.purebilibili.danmaku.engine.DanmakuRenderLoad
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.danmaku.engine.DanmakuRefreshPreference
import com.android.purebilibili.danmaku.engine.DanmakuRenderLoad
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.danmaku.engine.DanmakuRefreshPreference
import com.android.purebilibili.danmaku.engine.DanmakuRenderLoad
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.danmaku.engine.DanmakuRefreshPreference
import com.android.purebilibili.danmaku.engine.DanmakuRenderLoad
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.danmaku.engine.DanmakuRefreshPreference
import com.android.purebilibili.danmaku.engine.DanmakuRenderLoad
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class DanmakuSurfacePolicyTest {

    @Test
    fun `enables independent SurfaceView on Android 11 plus during clean SurfaceView playback`() {
        assertTrue(
            shouldUseIndependentDanmakuSurface(
                useTextureVideoSurface = false,
                anime4kActive = false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                capturePlayerPage = false,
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
                isInPipMode = false,
                sdkInt = Build.VERSION_CODES.R,
                preferCompatibleTextureSurface = false,
            )
        )
    }

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun `disables independent SurfaceView when incompatible with TextureView, Anime4K, backdrop capture, PiP, or older SDK`() {
=======
    fun `disables independent SurfaceView when incompatible with TextureView, Anime4K, PiP, or older SDK`() {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    fun `disables independent SurfaceView when incompatible with TextureView, Anime4K, PiP, or older SDK`() {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    fun `disables independent SurfaceView when incompatible with TextureView, Anime4K, PiP, or older SDK`() {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    fun `disables independent SurfaceView when incompatible with TextureView, Anime4K, PiP, or older SDK`() {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    fun `disables independent SurfaceView when incompatible with TextureView, Anime4K, PiP, or older SDK`() {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    fun `disables independent SurfaceView when incompatible with TextureView, Anime4K, PiP, or older SDK`() {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        assertFalse(
            shouldUseIndependentDanmakuSurface(
                useTextureVideoSurface = true,
                anime4kActive = false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                capturePlayerPage = false,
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
                isInPipMode = false,
                sdkInt = Build.VERSION_CODES.UPSIDE_DOWN_CAKE,
                preferCompatibleTextureSurface = false,
            )
        )
        assertFalse(
            shouldUseIndependentDanmakuSurface(
                useTextureVideoSurface = false,
                anime4kActive = true,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                capturePlayerPage = false,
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
                isInPipMode = false,
                sdkInt = Build.VERSION_CODES.UPSIDE_DOWN_CAKE,
                preferCompatibleTextureSurface = false,
            )
        )
        assertFalse(
            shouldUseIndependentDanmakuSurface(
                useTextureVideoSurface = false,
                anime4kActive = false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                capturePlayerPage = true,
                isInPipMode = false,
                sdkInt = Build.VERSION_CODES.UPSIDE_DOWN_CAKE,
                preferCompatibleTextureSurface = false,
            )
        )
        assertFalse(
            shouldUseIndependentDanmakuSurface(
                useTextureVideoSurface = false,
                anime4kActive = false,
                capturePlayerPage = false,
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
                isInPipMode = true,
                sdkInt = Build.VERSION_CODES.UPSIDE_DOWN_CAKE,
                preferCompatibleTextureSurface = false,
            )
        )
        assertFalse(
            shouldUseIndependentDanmakuSurface(
                useTextureVideoSurface = false,
                anime4kActive = false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                capturePlayerPage = false,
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
                isInPipMode = false,
                sdkInt = Build.VERSION_CODES.Q,
                preferCompatibleTextureSurface = false,
            )
        )
        assertFalse(
            shouldUseIndependentDanmakuSurface(
                useTextureVideoSurface = false,
                anime4kActive = false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                capturePlayerPage = false,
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
                isInPipMode = false,
                sdkInt = Build.VERSION_CODES.TIRAMISU,
                preferCompatibleTextureSurface = true,
            )
        )
    }

    @Test
    fun `fullscreen ambient glow keeps danmaku in the window drawing layer`() {
        assertFalse(
            shouldUseIndependentDanmakuSurface(
                useTextureVideoSurface = false,
                anime4kActive = false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                capturePlayerPage = false,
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
                isInPipMode = false,
                sdkInt = Build.VERSION_CODES.UPSIDE_DOWN_CAKE,
                preferCompatibleTextureSurface = false,
                fullscreenAmbientGlowEnabled = true,
            )
        )
    }

    @Test
    fun `resolves LTPO target frame rate across playback states, video fps, and thermal tiers`() {
        // Paused / hidden releases frame rate lock for LTPO idle drop
        assertEquals(
            0f,
            resolveDanmakuTargetFrameRateHz(
                videoFrameRateHz = 60f,
                playbackSpeed = 1f,
                isPlaying = false,
                thermalTier = DeviceThermalTier.NORMAL,
                pinnedDisplayRefreshRateHz = 120f,
            ),
        )
        // 24/30/60fps all use the 120Hz peak. Power saving is what locks 60Hz.
        listOf(24f, 30f, 60f).forEach { videoFps ->
            assertEquals(
                120f,
                resolveDanmakuTargetFrameRateHz(
                    videoFrameRateHz = videoFps,
                    playbackSpeed = 1f,
                    isPlaying = true,
                    thermalTier = DeviceThermalTier.NORMAL,
                    pinnedDisplayRefreshRateHz = 120f,
                ),
            )
        }
        assertEquals(
            60f,
            resolveDanmakuTargetFrameRateHz(
                videoFrameRateHz = 24f,
                playbackSpeed = 1f,
                isPlaying = true,
                thermalTier = DeviceThermalTier.NORMAL,
                pinnedDisplayRefreshRateHz = 120f,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                preference = com.android.purebilibili.danmaku.engine.DanmakuRefreshPreference.POWER_SAVING,
=======
                preference = DanmakuRefreshPreference.POWER_SAVING,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                preference = DanmakuRefreshPreference.POWER_SAVING,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                preference = DanmakuRefreshPreference.POWER_SAVING,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                preference = DanmakuRefreshPreference.POWER_SAVING,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                preference = DanmakuRefreshPreference.POWER_SAVING,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                preference = DanmakuRefreshPreference.POWER_SAVING,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            ),
        )
        assertEquals(
            120f,
            resolveDanmakuTargetFrameRateHz(
                videoFrameRateHz = 30f,
                playbackSpeed = 1f,
                isPlaying = true,
                thermalTier = DeviceThermalTier.NORMAL,
                pinnedDisplayRefreshRateHz = 120f,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                preference = com.android.purebilibili.danmaku.engine.DanmakuRefreshPreference.SMOOTH,
=======
                preference = DanmakuRefreshPreference.SMOOTH,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                preference = DanmakuRefreshPreference.SMOOTH,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                preference = DanmakuRefreshPreference.SMOOTH,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                preference = DanmakuRefreshPreference.SMOOTH,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                preference = DanmakuRefreshPreference.SMOOTH,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                preference = DanmakuRefreshPreference.SMOOTH,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            ),
        )
        assertEquals(
            120f,
            resolveDanmakuTargetFrameRateHz(
                videoFrameRateHz = 60f,
                playbackSpeed = 2f,
                isPlaying = true,
                thermalTier = DeviceThermalTier.NORMAL,
                pinnedDisplayRefreshRateHz = 120f,
            ),
        )
        // A user-locked 60Hz mode stays at 60Hz instead of the panel's other 120Hz mode.
        assertEquals(
            60f,
            resolveDanmakuTargetFrameRateHz(
                videoFrameRateHz = 24f,
                playbackSpeed = 1f,
                isPlaying = true,
                thermalTier = DeviceThermalTier.NORMAL,
                pinnedDisplayRefreshRateHz = 60f,
            ),
        )
        assertEquals(
            0f,
            resolveDanmakuTargetFrameRateHz(
                videoFrameRateHz = 60f,
                playbackSpeed = 1f,
                isPlaying = true,
                thermalTier = DeviceThermalTier.NORMAL,
                pinnedDisplayRefreshRateHz = 0f,
            ),
        )
        // Elevated thermal caps 30fps video to 30Hz and 60fps video to 60Hz
        assertEquals(
            30f,
            resolveDanmakuTargetFrameRateHz(
                videoFrameRateHz = 30f,
                playbackSpeed = 1f,
                isPlaying = true,
                thermalTier = DeviceThermalTier.ELEVATED,
                pinnedDisplayRefreshRateHz = 120f,
            ),
        )
        assertEquals(
            60f,
            resolveDanmakuTargetFrameRateHz(
                videoFrameRateHz = 60f,
                playbackSpeed = 1f,
                isPlaying = true,
                thermalTier = DeviceThermalTier.ELEVATED,
                pinnedDisplayRefreshRateHz = 120f,
            ),
        )
        // Critical thermal forces 30Hz cap
        assertEquals(
            30f,
            resolveDanmakuTargetFrameRateHz(
                videoFrameRateHz = 60f,
                playbackSpeed = 1f,
                isPlaying = true,
                thermalTier = DeviceThermalTier.CRITICAL,
                pinnedDisplayRefreshRateHz = 120f,
            ),
        )
    }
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

    @Test
    fun `auto preserves even video pacing and smooth ignores jank but respects thermal caps`() {
        fun target(
            fps: Float,
            speed: Float = 1f,
            preference: DanmakuRefreshPreference = DanmakuRefreshPreference.AUTO,
            jank: Boolean = false,
            thermal: DeviceThermalTier = DeviceThermalTier.NORMAL,
            peak: Float = 120f,
        ) = resolveDanmakuTargetFrameRateHz(
            videoFrameRateHz = fps,
            playbackSpeed = speed,
            isPlaying = true,
            thermalTier = thermal,
            pinnedDisplayRefreshRateHz = peak,
            preference = preference,
            sustainedJank = jank,
            renderLoad = DanmakuRenderLoad.SPARSE,
            supports90Hz = true,
        )

        assertEquals(90f, target(29.97f))
        assertEquals(90f, target(30f))
        assertEquals(120f, target(24f))
        assertEquals(120f, target(30f, speed = 2f))
        assertEquals(120f, target(0f))
        assertEquals(60f, target(30f, jank = true))
        assertEquals(120f, target(30f, preference = DanmakuRefreshPreference.SMOOTH, jank = true))
        assertEquals(30f, target(30f, preference = DanmakuRefreshPreference.SMOOTH, thermal = DeviceThermalTier.CRITICAL))
        assertEquals(48f, target(60f, thermal = DeviceThermalTier.ELEVATED, peak = 48f))
    }

    @Test
    fun `idle auto releases the vote even without a 90 Hz mode and explicit choices remain intact`() {
        fun rate(load: DanmakuRenderLoad, preference: DanmakuRefreshPreference) =
            resolveDanmakuTargetFrameRateHz(
                videoFrameRateHz = 30f,
                playbackSpeed = 1f,
                isPlaying = true,
                thermalTier = DeviceThermalTier.NORMAL,
                pinnedDisplayRefreshRateHz = 120f,
                preference = preference,
                renderLoad = load,
                supports90Hz = false,
            )

        assertEquals(0f, rate(DanmakuRenderLoad.IDLE, DanmakuRefreshPreference.AUTO))
        assertEquals(120f, rate(DanmakuRenderLoad.ACTIVE, DanmakuRefreshPreference.AUTO))
        assertEquals(120f, rate(DanmakuRenderLoad.SPARSE, DanmakuRefreshPreference.AUTO))
        assertEquals(60f, rate(DanmakuRenderLoad.IDLE, DanmakuRefreshPreference.POWER_SAVING))
        assertEquals(120f, rate(DanmakuRenderLoad.IDLE, DanmakuRefreshPreference.SMOOTH))
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    @Test
    fun `display mode lock holds briefly across pause and releases immediately on hard boundaries`() {
        val active120 = DanmakuFrameRateLockTarget(
            targetFrameRateHz = 120f,
            pinnedDisplayRefreshRateHz = 120f,
        )
        // Normal pause or brief idle gap retains the existing lock and schedules delayed release
        val pauseDecision = resolveDanmakuFrameRateLockUpdate(
            previous = active120,
            requestedTargetFrameRateHz = 0f,
            requestedPinnedDisplayRefreshRateHz = 0f,
            releaseImmediately = false,
        )
        assertEquals(active120, pauseDecision.immediateTarget)
        assertTrue(pauseDecision.shouldDelayRelease)

        // Resuming inside the hold window keeps the lock without releasing or re-locking
        val resumeDecision = resolveDanmakuFrameRateLockUpdate(
            previous = active120,
            requestedTargetFrameRateHz = 120f,
            requestedPinnedDisplayRefreshRateHz = 120f,
            releaseImmediately = false,
        )
        assertEquals(active120, resumeDecision.immediateTarget)
        assertFalse(resumeDecision.shouldDelayRelease)

        // Switching to power saving or thermal cap applies immediately without waiting
        val capDecision = resolveDanmakuFrameRateLockUpdate(
            previous = active120,
            requestedTargetFrameRateHz = 60f,
            requestedPinnedDisplayRefreshRateHz = 120f,
            releaseImmediately = false,
        )
        assertEquals(DanmakuFrameRateLockTarget(60f, 120f), capDecision.immediateTarget)
        assertFalse(capDecision.shouldDelayRelease)

        // Leaving an already-inactive lock stays released with no delay timer
        val idleDecision = resolveDanmakuFrameRateLockUpdate(
            previous = DanmakuFrameRateLockTarget(),
            requestedTargetFrameRateHz = 0f,
            requestedPinnedDisplayRefreshRateHz = 0f,
            releaseImmediately = false,
        )
        assertFalse(idleDecision.immediateTarget.isActive)
        assertFalse(idleDecision.shouldDelayRelease)

        // Backgrounding, user lock, missing player/settings, or ended/idle state release immediately
        val hardRelease = resolveDanmakuFrameRateLockUpdate(
            previous = active120,
            requestedTargetFrameRateHz = 120f,
            requestedPinnedDisplayRefreshRateHz = 120f,
            releaseImmediately = true,
        )
        assertFalse(hardRelease.immediateTarget.isActive)
        assertFalse(hardRelease.shouldDelayRelease)

        assertFalse(
            shouldReleaseDanmakuFrameRateLockImmediately(
                hasPlayer = true,
                settingsLoaded = true,
                effectiveUserLock = 0,
                hostStarted = true,
                playbackState = androidx.media3.common.Player.STATE_READY,
            )
        )
        assertTrue(
            shouldReleaseDanmakuFrameRateLockImmediately(
                hasPlayer = false,
                settingsLoaded = true,
                effectiveUserLock = 0,
                hostStarted = true,
                playbackState = androidx.media3.common.Player.STATE_READY,
            )
        )
        assertTrue(
            shouldReleaseDanmakuFrameRateLockImmediately(
                hasPlayer = true,
                settingsLoaded = false,
                effectiveUserLock = 0,
                hostStarted = true,
                playbackState = androidx.media3.common.Player.STATE_READY,
            )
        )
        assertTrue(
            shouldReleaseDanmakuFrameRateLockImmediately(
                hasPlayer = true,
                settingsLoaded = true,
                effectiveUserLock = 2,
                hostStarted = true,
                playbackState = androidx.media3.common.Player.STATE_READY,
            )
        )
        assertTrue(
            shouldReleaseDanmakuFrameRateLockImmediately(
                hasPlayer = true,
                settingsLoaded = true,
                effectiveUserLock = 0,
                hostStarted = false,
                playbackState = androidx.media3.common.Player.STATE_READY,
            )
        )
        assertTrue(
            shouldReleaseDanmakuFrameRateLockImmediately(
                hasPlayer = true,
                settingsLoaded = true,
                effectiveUserLock = 0,
                hostStarted = true,
                playbackState = androidx.media3.common.Player.STATE_ENDED,
            )
        )
        assertTrue(
            shouldReleaseDanmakuFrameRateLockImmediately(
                hasPlayer = true,
                settingsLoaded = true,
                effectiveUserLock = 0,
                hostStarted = true,
                playbackState = androidx.media3.common.Player.STATE_IDLE,
            )
        )
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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
