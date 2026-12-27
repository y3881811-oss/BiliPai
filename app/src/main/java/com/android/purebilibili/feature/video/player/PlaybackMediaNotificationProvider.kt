@file:androidx.annotation.OptIn(androidx.media3.common.util.UnstableApi::class)

package com.android.purebilibili.feature.video.player

import android.app.Notification
import android.content.Context
import android.os.Bundle
import androidx.core.app.NotificationCompat
import androidx.media3.common.Player
import androidx.media3.session.CommandButton
import androidx.media3.session.DefaultMediaNotificationProvider
import androidx.media3.session.MediaNotification
import androidx.media3.session.MediaSession
import com.android.purebilibili.R
<<<<<<< HEAD
=======
import com.android.purebilibili.core.store.SettingsManager
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.google.common.collect.ImmutableList

/** 复用标准媒体通知及动作，只保留应用外观和原有的下一曲、播放、上一曲顺序。 */
internal class PlaybackMediaNotificationProvider(
<<<<<<< HEAD
    context: Context,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    private val onNotificationCreated: (MediaSession) -> Unit,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    private val onNotificationCreated: (MediaSession) -> Unit,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    private val onNotificationCreated: (MediaSession) -> Unit,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    private val onNotificationCreated: (MediaSession) -> Unit,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    private val onNotificationCreated: (MediaSession) -> Unit,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    private val context: Context,
    private val onNotificationCreated: (MediaSession) -> Unit,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    private val decorateAppearance: (Notification) -> Notification,
) : MediaNotification.Provider {
    private val delegate = object : DefaultMediaNotificationProvider(
        context, { PlaybackService.NOTIFICATION_ID }, "mini_player_channel",
        R.string.mini_player_notification_channel,
    ) {
        override fun addNotificationActions(
            mediaSession: MediaSession,
            mediaButtons: ImmutableList<CommandButton>,
            builder: NotificationCompat.Builder,
            actionFactory: MediaNotification.ActionFactory,
        ): IntArray {
            val transportOrder = resolveExternalTransportActionOrder().toList()
            val ordered = ImmutableList.copyOf(mediaButtons.sortedBy { button ->
                val action = when (button.playerCommand) {
                    Player.COMMAND_SEEK_TO_NEXT, Player.COMMAND_SEEK_TO_NEXT_MEDIA_ITEM -> MiniPlayerManager.ACTION_NEXT
                    Player.COMMAND_PLAY_PAUSE -> MiniPlayerManager.ACTION_PLAY_PAUSE
                    Player.COMMAND_SEEK_TO_PREVIOUS, Player.COMMAND_SEEK_TO_PREVIOUS_MEDIA_ITEM -> MiniPlayerManager.ACTION_PREVIOUS
                    else -> null
                }
                action?.let(transportOrder::indexOf)?.takeIf { it >= 0 } ?: Int.MAX_VALUE
            })
            super.addNotificationActions(mediaSession, ordered, builder, actionFactory)
            return IntArray(ordered.size.coerceAtMost(3)) { it }
        }
    }

    override fun createNotification(
        mediaSession: MediaSession,
        mediaButtonPreferences: ImmutableList<CommandButton>,
        actionFactory: MediaNotification.ActionFactory,
        onNotificationChangedCallback: MediaNotification.Provider.Callback,
<<<<<<< HEAD
    ): MediaNotification = decorate(delegate.createNotification(
        mediaSession, mediaButtonPreferences, actionFactory,
        { updated -> onNotificationChangedCallback.onNotificationChanged(decorate(updated)) },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    ))
=======
    )).also { onNotificationCreated(mediaSession) }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    )).also { onNotificationCreated(mediaSession) }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    )).also { onNotificationCreated(mediaSession) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    )).also { onNotificationCreated(mediaSession) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    )).also { onNotificationCreated(mediaSession) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    ): MediaNotification {
        delegate.setSmallIcon(resolveNotificationIconRes(SettingsManager.getEffectiveAppIconSync(context)))
        return decorate(delegate.createNotification(
            mediaSession, mediaButtonPreferences, actionFactory,
            { updated -> onNotificationChangedCallback.onNotificationChanged(decorate(updated)) },
        )).also { onNotificationCreated(mediaSession) }
    }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    private fun decorate(notification: MediaNotification): MediaNotification =
        MediaNotification(notification.notificationId, decorateAppearance(notification.notification))

    override fun handleCustomCommand(session: MediaSession, action: String, extras: Bundle): Boolean =
        delegate.handleCustomCommand(session, action, extras)

    override fun getNotificationChannelInfo(): MediaNotification.Provider.NotificationChannelInfo =
        delegate.notificationChannelInfo
}
