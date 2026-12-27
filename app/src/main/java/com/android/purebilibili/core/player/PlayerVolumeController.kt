package com.android.purebilibili.core.player

import androidx.media3.common.Player
<<<<<<< HEAD
<<<<<<< HEAD

object PlayerVolumeController {
    // 系统媒体流是唯一的用户音量来源，播放器自身只承担临时静音与恢复。
    fun preferredVolumeSync(): Float = 1f
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

object PlayerVolumeController {
    private val _isMuted = MutableStateFlow(false)

    /** 播放器级临时静音状态，独立于系统媒体音量流。 */
    val isMuted: StateFlow<Boolean> = _isMuted.asStateFlow()

    val isMutedSync: Boolean
        get() = _isMuted.value

    // 系统媒体流是唯一的用户音量来源，播放器自身只承担临时静音与恢复。
    fun preferredVolumeSync(): Float = if (_isMuted.value) 0f else 1f
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    fun applyPreferredVolume(player: Player) {
        player.volume = preferredVolumeSync()
    }
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    /** 结束临时静音片段（如空降助手）时尊重用户主动静音状态，避免误恢复声音。 */
    fun resolveRestoredVolume(originalVolume: Float): Float =
        minOf(originalVolume.coerceIn(0f, 1f), preferredVolumeSync())

    fun setMuted(muted: Boolean, player: Player? = null) {
        _isMuted.value = muted
        player?.let(::applyPreferredVolume)
    }

    fun toggleMuted(player: Player? = null): Boolean {
        val next = !_isMuted.value
        _isMuted.value = next
        player?.let(::applyPreferredVolume)
        return next
    }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
}
