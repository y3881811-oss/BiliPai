@file:androidx.annotation.OptIn(androidx.media3.common.util.UnstableApi::class)

package com.android.purebilibili.feature.video.player

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Notification
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.ServiceCompat
import com.android.purebilibili.core.store.SettingsManager
import com.android.purebilibili.core.util.Logger
import androidx.media3.session.MediaSession
import androidx.media3.session.MediaSessionService
import androidx.media3.session.MediaStyleNotificationHelper

internal fun shouldStartForegroundWithFallback(primaryNotification: Any?): Boolean {
    return primaryNotification == null
}

internal fun shouldRefreshPlaybackServiceForeground(
    action: String?,
    isForegroundStarted: Boolean
): Boolean {
    return action == PlaybackService.ACTION_START_FOREGROUND ||
        action == PlaybackService.ACTION_MEDIA_CONTROL
}

internal fun shouldStopPlaybackServiceForStartId(
    stopActionStartId: Int,
    latestHandledStartId: Int
): Boolean {
    return stopActionStartId >= latestHandledStartId
}

internal fun resolvePlaybackServiceFallbackIconRes(iconKey: String): Int {
    return resolveNotificationSmallIconRes(iconKey)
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
internal const val MEDIA3_SELF_INTENT_UID_KEY = "androidx.media3.session.intent.uid"
internal const val PLAYBACK_SERVICE_RESTORE_WINDOW_MS = 3_000L
internal const val MAX_PLAYBACK_SERVICE_RESTORES_PER_WINDOW = 2
internal const val PLAYBACK_SERVICE_DESTROY_RESTORE_MIN_DELAY_MS = 250L

internal enum class PlaybackServiceSelfIntentAction {
    DELEGATE_TO_SUPER,
    IGNORE_ALREADY_FOREGROUND,
    PROMOTE_ACTIVE_PLAYBACK,
    STOP_STALE_SELF_INTENT,
}

internal fun resolvePlaybackServiceSelfIntentAction(
    action: String?,
    hasMedia3SelfIntentUid: Boolean,
    isForegroundStarted: Boolean,
    playbackServiceRequested: Boolean,
): PlaybackServiceSelfIntentAction {
    if (action != null || !hasMedia3SelfIntentUid) {
        return PlaybackServiceSelfIntentAction.DELEGATE_TO_SUPER
    }
    if (isForegroundStarted) {
        return PlaybackServiceSelfIntentAction.IGNORE_ALREADY_FOREGROUND
    }
    return if (playbackServiceRequested) {
        PlaybackServiceSelfIntentAction.PROMOTE_ACTIVE_PLAYBACK
    } else {
        PlaybackServiceSelfIntentAction.STOP_STALE_SELF_INTENT
    }
}

internal data class PlaybackServiceRestoreDecision(
    val allowRestore: Boolean,
    val nextWindowStartMs: Long,
    val nextAttemptsInWindow: Int,
)

internal fun resolvePlaybackServiceRestoreAttempt(
    nowMs: Long,
    windowStartMs: Long,
    attemptsInWindow: Int,
    windowDurationMs: Long = PLAYBACK_SERVICE_RESTORE_WINDOW_MS,
    maxAttempts: Int = MAX_PLAYBACK_SERVICE_RESTORES_PER_WINDOW,
): PlaybackServiceRestoreDecision {
    val withinWindow = windowStartMs > 0L && nowMs >= windowStartMs && (nowMs - windowStartMs) < windowDurationMs
    val currentAttempts = if (withinWindow) attemptsInWindow else 0
    val nextWindowStart = if (withinWindow) windowStartMs else nowMs
    if (currentAttempts >= maxAttempts) {
        return PlaybackServiceRestoreDecision(
            allowRestore = false,
            nextWindowStartMs = nextWindowStart,
            nextAttemptsInWindow = currentAttempts,
        )
    }
    return PlaybackServiceRestoreDecision(
        allowRestore = true,
        nextWindowStartMs = nextWindowStart,
        nextAttemptsInWindow = currentAttempts + 1,
    )
}

internal fun shouldRestorePlaybackService(
    requested: Boolean,
    active: Boolean,
    remote: Boolean,
    playWhenReady: Boolean,
    playbackState: Int,
): Boolean = requested && active && !remote && playWhenReady &&
    (playbackState == androidx.media3.common.Player.STATE_READY ||
        playbackState == androidx.media3.common.Player.STATE_BUFFERING)

internal fun shouldThrottleForegroundServiceStart(
    playbackServiceRequested: Boolean,
    isInBackground: Boolean,
    serviceBound: Boolean,
    forceIfNotBound: Boolean,
    nowMs: Long,
    lastForegroundStartAtMs: Long,
    debounceMs: Long,
): Boolean {
    if (playbackServiceRequested && isInBackground && serviceBound) return true
    if (forceIfNotBound && !serviceBound) return false
    return lastForegroundStartAtMs > 0L &&
        nowMs >= lastForegroundStartAtMs &&
        (nowMs - lastForegroundStartAtMs) < debounceMs
}

internal fun resolvePlaybackServiceRestoreDelayMs(
    nowMs: Long,
    lastForegroundStartAtMs: Long,
    debounceMs: Long,
    minDelayMs: Long = PLAYBACK_SERVICE_DESTROY_RESTORE_MIN_DELAY_MS,
): Long {
    val remainingDebounce = if (lastForegroundStartAtMs > 0L && nowMs >= lastForegroundStartAtMs) {
        (debounceMs - (nowMs - lastForegroundStartAtMs)).coerceAtLeast(0L)
    } else {
        0L
    }
    return maxOf(minDelayMs, remainingDebounce)
}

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
/** 媒体服务负责会话通知的状态、动作和前台生命周期，启动阶段保留准备通知。 */
class PlaybackService : MediaSessionService() {

    companion object {
        private const val TAG = "PlaybackService"
        private const val CHANNEL_ID = "mini_player_channel"
        const val ACTION_START_FOREGROUND = "com.android.purebilibili.action.START_FOREGROUND"
        const val ACTION_STOP_FOREGROUND = "com.android.purebilibili.action.STOP_FOREGROUND"
        const val ACTION_MEDIA_CONTROL = "com.android.purebilibili.action.MEDIA_CONTROL"
        const val NOTIFICATION_ID = 1002 // 必须与 MiniPlayerManager 中的 ID 一致
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        @Volatile private var isForegroundStarted = false
        @Volatile private var latestHandledStartId = 0
    }

    private var notificationOwner: MiniPlayerManager? = null
    private val refreshNotification: () -> Unit = {
        bindCurrentSession()
        triggerNotificationUpdate()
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
    }

    private var isForegroundStarted = false
    private var isStoppingForStaleSelfIntent = false
    private var latestHandledStartId = 0

    private var notificationReadySession: MediaSession? = null
    private var notificationOwner: MiniPlayerManager? = null
    private val refreshNotification: () -> Unit = {
        if (!isStoppingForStaleSelfIntent) {
            refreshCurrentSession()
        }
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
    }

    override fun onCreate() {
        super.onCreate()
        ensureNotificationChannel()
        bindNotificationOwner(MiniPlayerManager.getInstance(applicationContext))
    }

    private fun bindNotificationOwner(owner: MiniPlayerManager?) {
        if (notificationOwner === owner) return
        notificationOwner?.let { previous ->
            if (previous.onNotificationRefreshRequested === refreshNotification) {
                previous.onNotificationRefreshRequested = null
            }
        }
        notificationOwner = owner
        if (owner != null) {
            owner.onNotificationRefreshRequested = refreshNotification
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            setMediaNotificationProvider(PlaybackMediaNotificationProvider(this, owner::decoratePlaybackNotification))
        }
    }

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
            setMediaNotificationProvider(
                PlaybackMediaNotificationProvider(
                    context = this,
                    onNotificationCreated = { session ->
                        if (session === notificationOwner?.mediaSession && isSessionAdded(session)) {
                            notificationReadySession = session
                        }
                    },
                    decorateAppearance = owner::decoratePlaybackNotification,
                )
            )
        }
    }

    private fun detachAllSessions() {
        // MiniPlayerManager 的 MediaSession 寿命长于单次服务实例；停止/销毁前必须解绑，
        // 避免已销毁实例遗留的 MediaNotificationManager 控制器继续监听播放态并发送过期自启动 Intent。
        notificationReadySession = null
        sessions.forEach(::removeSession)
    }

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
    private fun bindCurrentSession() {
        // 播放器管理器释放后可重新创建，存活的服务不能继续绑定旧实例。
        bindNotificationOwner(MiniPlayerManager.getInstanceOrNull())
        val current = notificationOwner?.mediaSession
        sessions.filter { it !== current }.forEach(::removeSession)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        if (current != null && !isSessionAdded(current)) addSession(current)
    }

    override fun onGetSession(controllerInfo: MediaSession.ControllerInfo): MediaSession? {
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
        if (current == null || !isSessionAdded(current)) {
            notificationReadySession = null
            if (current != null) addSession(current)
        }
    }

    private fun refreshCurrentSession() {
        bindCurrentSession()
        // addSession 异步连接通知控制器。首条由 Media3 在连接完成后发布，
        // 提前强制刷新会因控制器尚不可用而撤掉前台通知。
        val ready = notificationReadySession ?: return
        if (ready === notificationOwner?.mediaSession) triggerNotificationUpdate()
    }

    override fun onGetSession(controllerInfo: MediaSession.ControllerInfo): MediaSession? {
        if (isStoppingForStaleSelfIntent) return null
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
        bindCurrentSession()
        return notificationOwner?.mediaSession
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
    private fun promoteForeground(
        action: String,
        intent: Intent?,
        attachSessionAndNotify: Boolean = true,
    ) {
        try {
            val owner = MiniPlayerManager.getInstance(applicationContext)
            bindNotificationOwner(owner)
            // 启动时复用最近的媒体通知；尚未生成时使用带 MediaStyle 的准备通知。
            val primaryNotification = owner.currentNotification
            val notification = if (shouldStartForegroundWithFallback(primaryNotification)) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                Logger.w(TAG, "Primary notification missing, starting foreground with fallback notification")
=======
                Logger.d(TAG, "媒体通知尚未就绪，先用占位通知启动前台服务")
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                Logger.d(TAG, "媒体通知尚未就绪，先用占位通知启动前台服务")
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                Logger.d(TAG, "媒体通知尚未就绪，先用占位通知启动前台服务")
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                Logger.d(TAG, "媒体通知尚未就绪，先用占位通知启动前台服务")
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                buildFallbackNotification()
            } else {
                primaryNotification as Notification
            }
            startAsForeground(notification)
            isForegroundStarted = true
            if (attachSessionAndNotify) {
                refreshCurrentSession()
            }
            // A notification action must promote the service before resuming audio.
            if (action == ACTION_MEDIA_CONTROL) {
                resolveMediaControlType(
                    intent?.getIntExtra(MiniPlayerManager.EXTRA_CONTROL_TYPE, 0) ?: 0
                )?.let { control ->
                    owner.performMediaControl(control)
                }
            }
        } catch (e: Exception) {
            isForegroundStarted = false
            Logger.e(TAG, "Failed to start foreground service", e)
            detachAllSessions()
            stopSelf()
        }
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val action = intent?.action
        latestHandledStartId = maxOf(latestHandledStartId, startId)
        Logger.d(TAG, "onStartCommand: action=$action")
=======
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val action = intent?.action
        latestHandledStartId = maxOf(latestHandledStartId, startId)
        Logger.d(TAG, "收到前台服务命令：action=${action ?: "none"}")
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

        when (action) {
            ACTION_START_FOREGROUND, ACTION_MEDIA_CONTROL -> {
                if (shouldRefreshPlaybackServiceForeground(action, isForegroundStarted)) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    try {
                        // 启动时复用最近的媒体通知；尚未生成时使用带 MediaStyle 的准备通知。
                        val primaryNotification = MiniPlayerManager.getInstance(applicationContext).currentNotification
                        val notification = if (shouldStartForegroundWithFallback(primaryNotification)) {
                            Logger.w(TAG, "Primary notification missing, starting foreground with fallback notification")
                            buildFallbackNotification()
                        } else {
                            primaryNotification as Notification
                        }
                        startAsForeground(notification)
                        isForegroundStarted = true
                        bindCurrentSession()
                        triggerNotificationUpdate()
                        // A notification action must promote the service before resuming audio.
                        if (action == ACTION_MEDIA_CONTROL) {
                            resolveMediaControlType(
                                intent?.getIntExtra(MiniPlayerManager.EXTRA_CONTROL_TYPE, 0) ?: 0
                            )?.let { control ->
                                MiniPlayerManager.getInstance(applicationContext).performMediaControl(control)
                            }
                        }
                    } catch (e: Exception) {
                        isForegroundStarted = false
                        Logger.e(TAG, "Failed to start foreground service", e)
                        stopSelf()
                    }
                }
            }
            ACTION_STOP_FOREGROUND -> {
                Logger.d(TAG, "Stopping foreground service")
                isForegroundStarted = false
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
                    // 若当前实例已被 Media3 标记停机，仅满足前台时限并在 onDestroy 移交新实例，
                    // 不再绑定会话触发新的自启动 Intent。
                    promoteForeground(
                        action = action,
                        intent = intent,
                        attachSessionAndNotify = !isStoppingForStaleSelfIntent,
                    )
                }
                return START_NOT_STICKY
            }
            ACTION_STOP_FOREGROUND -> {
                // 暂停或播完时排队的停止命令可能晚于恢复播放或切集。
                if (MiniPlayerManager.getInstanceOrNull()?.playbackServiceRequested == true) {
                    return START_NOT_STICKY
                }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                Logger.d(TAG, "Stopping foreground service")
                isForegroundStarted = false
                detachAllSessions()
                bindNotificationOwner(null)
<<<<<<< HEAD
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                Logger.d(TAG, "停止前台播放服务")
                isForegroundStarted = false
                detachAllSessions()
                bindNotificationOwner(null)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                stopForeground(STOP_FOREGROUND_REMOVE)
                val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
                notificationManager.cancel(NOTIFICATION_ID)
                if (shouldStopPlaybackServiceForStartId(startId, latestHandledStartId)) {
                    stopSelfResult(startId)
                }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            }
        }

        return super.onStartCommand(intent, flags, startId)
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
                return START_NOT_STICKY
            }
        }

        return when (
            resolvePlaybackServiceSelfIntentAction(
                action = action,
                hasMedia3SelfIntentUid = intent?.hasExtra(MEDIA3_SELF_INTENT_UID_KEY) == true,
                isForegroundStarted = isForegroundStarted,
                playbackServiceRequested = MiniPlayerManager.getInstanceOrNull()?.playbackServiceRequested == true,
            )
        ) {
            PlaybackServiceSelfIntentAction.IGNORE_ALREADY_FOREGROUND -> START_NOT_STICKY
            PlaybackServiceSelfIntentAction.PROMOTE_ACTIVE_PLAYBACK -> {
                promoteForeground(
                    action = ACTION_START_FOREGROUND,
                    intent = intent,
                    attachSessionAndNotify = !isStoppingForStaleSelfIntent,
                )
                START_NOT_STICKY
            }
            PlaybackServiceSelfIntentAction.STOP_STALE_SELF_INTENT -> {
                isStoppingForStaleSelfIntent = true
                detachAllSessions()
                super.onStartCommand(intent, flags, startId)
            }
            PlaybackServiceSelfIntentAction.DELEGATE_TO_SUPER -> {
                super.onStartCommand(intent, flags, startId)
            }
        }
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
    }

    override fun onTaskRemoved(rootIntent: Intent?) {
        // 切后台继续播放；只有从最近任务移除时才关闭当前播放会话。
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        MiniPlayerManager.getInstanceOrNull()?.dismissForTaskRemoval()
        isForegroundStarted = false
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
        isForegroundStarted = false
        detachAllSessions()
        bindNotificationOwner(null)
        MiniPlayerManager.getInstanceOrNull()?.dismissForTaskRemoval()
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
        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    override fun onDestroy() {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        bindNotificationOwner(null)
        super.onDestroy()
        isForegroundStarted = false
        latestHandledStartId = 0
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
        // 通知服务可能晚于页面恢复播放才销毁，只有任务移除才应清空播放会话。
        val owner = notificationOwner?.takeIf {
            isForegroundStarted && it.onNotificationRefreshRequested === refreshNotification
        }
        detachAllSessions()
        bindNotificationOwner(null)
        super.onDestroy()
        isForegroundStarted = false
        isStoppingForStaleSelfIntent = false
        latestHandledStartId = 0
        owner?.onPlaybackServiceDestroyed()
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
        Logger.d(TAG, "onDestroy")
    }

    private fun startAsForeground(notification: Notification) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            ServiceCompat.startForeground(
                this,
                NOTIFICATION_ID,
                notification,
                ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK
            )
        } else {
            startForeground(NOTIFICATION_ID, notification)
        }
    }

    private fun buildFallbackNotification(): Notification {
        ensureNotificationChannel()
        val owner = notificationOwner ?: MiniPlayerManager.getInstanceOrNull()
        val title = owner?.currentTitle?.takeIf { it.isNotBlank() } ?: "BiliPai"
        val text = owner?.currentOwner?.takeIf { it.isNotBlank() }
            ?: getString(com.android.purebilibili.R.string.w10b_preparing_playback_controls)
        val builder = NotificationCompat.Builder(this, CHANNEL_ID)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            .setSmallIcon(resolveNotificationIconRes(SettingsManager.getAppIconSync(this)))
=======
            .setSmallIcon(resolveNotificationIconRes(SettingsManager.getEffectiveAppIconSync(this)))
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            .setSmallIcon(resolveNotificationIconRes(SettingsManager.getEffectiveAppIconSync(this)))
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            .setSmallIcon(resolveNotificationIconRes(SettingsManager.getEffectiveAppIconSync(this)))
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            .setSmallIcon(resolveNotificationIconRes(SettingsManager.getEffectiveAppIconSync(this)))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            .setSmallIcon(resolveNotificationIconRes(SettingsManager.getEffectiveAppIconSync(this)))
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            .setContentTitle(title)
            .setContentText(text)
            .setOnlyAlertOnce(true)
            .setOngoing(true)
            .setSilent(true)
        owner?.mediaSession?.let { session ->
            builder.setStyle(MediaStyleNotificationHelper.MediaStyle(session))
        }
        return builder.build()
    }

    private fun ensureNotificationChannel() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (notificationManager.getNotificationChannel(CHANNEL_ID) != null) return
        val channel = NotificationChannel(
            CHANNEL_ID,
            getString(com.android.purebilibili.R.string.w10b_pip_playback),
            NotificationManager.IMPORTANCE_LOW
        ).apply {
            description = getString(com.android.purebilibili.R.string.w10b_pip_playback_desc)
            setShowBadge(false)
            setSound(null, null)
        }
        notificationManager.createNotificationChannel(channel)
    }
}
