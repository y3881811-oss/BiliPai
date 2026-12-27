package com.android.purebilibili.feature.video.player

import android.content.Context
import android.os.SystemClock
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.android.purebilibili.core.store.ContentDisplayPreferences
import com.android.purebilibili.core.store.SettingsManager
import com.android.purebilibili.feature.video.screen.findActivity
import java.util.WeakHashMap
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import com.android.purebilibili.R
import com.android.purebilibili.core.ui.AppStatusPillBus

internal class PlayerBackgroundPlaybackSession {
    private val mutableSelection = MutableStateFlow<Boolean?>(null)
    val selection = mutableSelection.asStateFlow()
    fun select(enabled: Boolean) { mutableSelection.value = enabled }
    fun clear() { mutableSelection.value = null }
    fun effective(default: Boolean): Boolean = mutableSelection.value ?: default

    suspend fun saveIfRemembered(context: Context, enabled: Boolean) {
        try {
            if (ContentDisplayPreferences.rememberPlayerAdjustments(context).first()) {
                SettingsManager.setBackgroundPlaybackEnabled(context, enabled)
            }
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (_: Exception) {
            AppStatusPillBus.showOrToast(context, context.getString(R.string.w10b_bg_playback_save_err))
        }
    }
}

/** 按播放器与内容隔离；后端同步读取同一份状态，不依赖菜单是否仍在组合中。 */
internal object PlayerBackgroundPlaybackSessions {
    private val owners = WeakHashMap<Any, LinkedHashMap<String, PlayerBackgroundPlaybackSession>>()
    private val timerPauseVersions = WeakHashMap<ExoPlayer, Long>()

    fun timerPauseVersion(player: ExoPlayer): Long = timerPauseVersions[player] ?: 0L

    fun pauseForSleepTimer(player: ExoPlayer) {
        timerPauseVersions[player] = timerPauseVersion(player) + 1
        // An already background-paused player emits no second playWhenReady event.
        player.pause()
    }

    @Synchronized
    fun forContent(owner: Any, key: String): PlayerBackgroundPlaybackSession {
        val entries = owners.getOrPut(owner) { LinkedHashMap() }
        return entries.getOrPut(key) { PlayerBackgroundPlaybackSession() }.also {
            while (entries.size > 16) entries.remove(entries.keys.first())
        }
    }

    @Synchronized
    fun selection(owner: Any?, key: String?): Boolean? =
        if (owner == null || key == null) null else owners[owner]?.get(key)?.selection?.value

    @Synchronized
    fun clear(owner: Any?) { owners[owner]?.values?.forEach { it.clear() } }

    @Synchronized
    fun effective(owner: Any?, key: String?, default: Boolean): Boolean =
        if (owner == null || key == null) default else owners[owner]?.get(key)?.effective(default) ?: default
}

@Composable
internal fun rememberPlayerBackgroundPlaybackSession(owner: Any?, key: String): PlayerBackgroundPlaybackSession =
    remember(owner, key) {
        if (owner == null) PlayerBackgroundPlaybackSession() else PlayerBackgroundPlaybackSessions.forContent(owner, key)
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
/** 番剧在后台按播放偏好暂停，长期闲置时释放解码资源，画中画继续使用当前播放器。 */
=======
/** 番剧与离线视频在后台按播放偏好暂停，长期闲置时释放解码资源，画中画继续使用当前播放器。 */
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
/** 番剧与离线视频在后台按播放偏好暂停，长期闲置时释放解码资源，画中画继续使用当前播放器。 */
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
/** 番剧与离线视频在后台按播放偏好暂停，长期闲置时释放解码资源，画中画继续使用当前播放器。 */
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
/** 番剧与离线视频在后台按播放偏好暂停，长期闲置时释放解码资源，画中画继续使用当前播放器。 */
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
/** 番剧与离线视频在后台按播放偏好暂停，长期闲置时释放解码资源，画中画继续使用当前播放器。 */
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
/** 番剧与离线视频在后台按播放偏好暂停，长期闲置时释放解码资源，画中画继续使用当前播放器。 */
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
/** 番剧与离线视频在后台按播放偏好暂停，长期闲置时释放解码资源，画中画继续使用当前播放器。 */
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
@Composable
internal fun PlayerBackgroundPlaybackLifecycleEffect(
    player: ExoPlayer,
    key: String,
    isInPipMode: Boolean,
    sleepDeadlineMs: () -> Long?,
) {
    val context = LocalContext.current
    val activity = context.findActivity()
    val lifecycleOwner = LocalLifecycleOwner.current
    val scope = rememberCoroutineScope()
    val latestKey by rememberUpdatedState(key)
    val latestPip by rememberUpdatedState(isInPipMode)
    val latestSleepDeadline by rememberUpdatedState(sleepDeadlineMs)
    DisposableEffect(player, lifecycleOwner, activity, context) {
        var savedBackgroundPlaybackEnabled: Boolean? = null
        var resumeItem: MediaItem? = null
        var timerVersionAtPause = 0L
        var pauseRequestedByLifecycle = false
        var releaseJob: Job? = null
        var releasedItem: MediaItem? = null

        fun isStopped() = !lifecycleOwner.lifecycle.currentState.isAtLeast(Lifecycle.State.STARTED)
        fun isInPip() = latestPip || activity?.isInPictureInPictureMode == true
        fun canRelease() = isStopped() && !isInPip() && !player.playWhenReady &&
            player.currentMediaItem != null && player.playbackState != Player.STATE_IDLE

        fun prepareReleasedItem() {
            val item = releasedItem ?: return
            releasedItem = null
            if (player.currentMediaItem == item && player.playbackState == Player.STATE_IDLE) {
                player.prepare()
            }
        }

        fun updateBackgroundPlayback() {
            if (!isStopped()) return
            val enabled = PlayerBackgroundPlaybackSessions.selection(player, latestKey)
                ?: savedBackgroundPlaybackEnabled
            if (isInPip() || (player.playWhenReady && enabled != false)) {
                releaseJob?.cancel()
                if (player.playWhenReady) prepareReleasedItem()
                return
            }
            if (player.playWhenReady) {
                if (player.playbackState != Player.STATE_ENDED) {
                    resumeItem = player.currentMediaItem
                    timerVersionAtPause = PlayerBackgroundPlaybackSessions.timerPauseVersion(player)
                }
                pauseRequestedByLifecycle = true
                player.pause()
            }
            if (canRelease() && releaseJob?.isActive != true) {
                releaseJob = scope.launch {
                    delay(SHORT_BACKGROUND_LIGHT_MODE_MS)
                    if (canRelease()) {
                        releasedItem = player.currentMediaItem
                        // MediaItem 和当前进度留在播放器中，回到前台可重新准备。
                        player.stop()
                    }
                }
            }
        }

        val playerListener = object : Player.Listener {
            override fun onPlayWhenReadyChanged(playWhenReady: Boolean, reason: Int) {
                if (!playWhenReady) {
                    if (pauseRequestedByLifecycle) {
                        pauseRequestedByLifecycle = false
                        return
                    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    if (reason == Player.PLAY_WHEN_READY_CHANGE_REASON_USER_REQUEST) resumeItem = null
=======
                    resumeItem = null
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                    resumeItem = null
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    resumeItem = null
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    resumeItem = null
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    resumeItem = null
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    resumeItem = null
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    resumeItem = null
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                }
                updateBackgroundPlayback()
            }

            override fun onPlaybackStateChanged(playbackState: Int) {
                updateBackgroundPlayback()
            }
        }
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_STOP -> updateBackgroundPlayback()
                Lifecycle.Event.ON_START -> {
                    releaseJob?.cancel()
                    prepareReleasedItem()
                    val shouldResume = resumeItem != null && resumeItem == player.currentMediaItem
                    resumeItem = null
                    val sleepDue = latestSleepDeadline()?.let { it <= SystemClock.elapsedRealtime() } == true
                    if (shouldResume && !sleepDue &&
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                        player.playbackSuppressionReason == Player.PLAYBACK_SUPPRESSION_REASON_NONE &&
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                        player.playbackSuppressionReason == Player.PLAYBACK_SUPPRESSION_REASON_NONE &&
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                        player.playbackSuppressionReason == Player.PLAYBACK_SUPPRESSION_REASON_NONE &&
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                        player.playbackSuppressionReason == Player.PLAYBACK_SUPPRESSION_REASON_NONE &&
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        player.playbackSuppressionReason == Player.PLAYBACK_SUPPRESSION_REASON_NONE &&
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        player.playbackSuppressionReason == Player.PLAYBACK_SUPPRESSION_REASON_NONE &&
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        player.playbackSuppressionReason == Player.PLAYBACK_SUPPRESSION_REASON_NONE &&
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        timerVersionAtPause == PlayerBackgroundPlaybackSessions.timerPauseVersion(player)
                    ) {
                        player.play()
                    }
                }
                else -> Unit
            }
        }
        player.addListener(playerListener)
        lifecycleOwner.lifecycle.addObserver(observer)
        val settingsJob = scope.launch {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            combine(SettingsManager.getBackgroundPlaybackEnabled(context), snapshotFlow { latestPip }) { enabled, _ ->
=======
            combine(SettingsManager.effectiveBackgroundPlayback(context), snapshotFlow { latestPip to latestKey }) { enabled, _ ->
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
            combine(SettingsManager.effectiveBackgroundPlayback(context), snapshotFlow { latestPip to latestKey }) { enabled, _ ->
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            combine(SettingsManager.effectiveBackgroundPlayback(context), snapshotFlow { latestPip to latestKey }) { enabled, _ ->
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            combine(SettingsManager.effectiveBackgroundPlayback(context), snapshotFlow { latestPip to latestKey }) { enabled, _ ->
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            combine(SettingsManager.effectiveBackgroundPlayback(context), snapshotFlow { latestPip to latestKey }) { enabled, _ ->
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            combine(SettingsManager.effectiveBackgroundPlayback(context), snapshotFlow { latestPip to latestKey }) { enabled, _ ->
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            combine(SettingsManager.effectiveBackgroundPlayback(context), snapshotFlow { latestPip to latestKey }) { enabled, _ ->
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                enabled
            }.collect { enabled ->
                savedBackgroundPlaybackEnabled = enabled
                updateBackgroundPlayback()
            }
        }
        onDispose {
            settingsJob.cancel()
            releaseJob?.cancel()
            lifecycleOwner.lifecycle.removeObserver(observer)
            player.removeListener(playerListener)
        }
    }
}
