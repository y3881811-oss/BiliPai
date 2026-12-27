package com.android.purebilibili.feature.live

/**
 * SC 期限在消息进入状态层时归一化一次；仅在菜单暂停结束时补偿暂停时长，不因页面重入续期。
 */
internal const val DEFAULT_LIVE_SUPER_CHAT_DURATION_SEC = 60
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD

internal fun resolveLiveSuperChatDurationSec(durationSec: Int): Int {
    return durationSec.takeIf { it > 0 } ?: DEFAULT_LIVE_SUPER_CHAT_DURATION_SEC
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
internal const val SHORT_LIVE_SUPER_CHAT_DURATION_SEC = 5
private const val SHORT_LIVE_SUPER_CHAT_PRICE = 2

internal fun resolveLiveSuperChatDurationSec(durationSec: Int, price: String = ""): Int {
    if (durationSec > 0) return durationSec
    if (parseLiveSuperChatPrice(price) == SHORT_LIVE_SUPER_CHAT_PRICE) {
        return SHORT_LIVE_SUPER_CHAT_DURATION_SEC
    }
    return DEFAULT_LIVE_SUPER_CHAT_DURATION_SEC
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

internal fun resolveLiveSuperChatEndTime(
    endTime: Long,
    startTime: Long,
    duration: Int,
    nowEpochSeconds: Long,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
): Long {
    if (endTime > 0L) return endTime
    if (startTime > 0L && duration > 0) return startTime + duration
    return nowEpochSeconds + resolveLiveSuperChatDurationSec(duration)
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
    price: String = "",
): Long {
    if (endTime > 0L) return endTime
    val resolvedDuration = resolveLiveSuperChatDurationSec(duration, price)
    if (startTime > 0L) return startTime + resolvedDuration
    return nowEpochSeconds + resolvedDuration
}

private fun parseLiveSuperChatPrice(price: String): Int? =
    price.trim().removePrefix("¥").removePrefix("￥").toIntOrNull()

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
internal fun remainingLiveSuperChatSeconds(
    endTime: Long,
    nowEpochSeconds: Long,
): Int = (endTime - nowEpochSeconds).coerceIn(0L, Int.MAX_VALUE.toLong()).toInt()

internal fun shouldExpireLiveSuperChat(
    endTime: Long,
    nowEpochSeconds: Long,
): Boolean = remainingLiveSuperChatSeconds(endTime, nowEpochSeconds) == 0

/** 普通实时浮层最多显示 10 秒，截止时间在接收消息时固定。常驻模式不使用此期限。 */
internal fun resolveLiveSuperChatFlashEndTime(endTime: Long, receivedAt: Long): Long =
    minOf(endTime, receivedAt + 10L)

<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
/**
 * SC 聊天卡按消息身份去重：同一 superChatId 只保留首次入列记录。
 * 覆盖 SUPER_CHAT_MESSAGE 与 JPN 重复推送、历史预取与实时事件竞态、重连重放。
 */
internal fun isDuplicateLiveSuperChat(
    incoming: LiveDanmakuItem,
    existing: Iterable<LiveDanmakuItem>,
): Boolean = incoming.isSuperChat && incoming.superChatId > 0L &&
    existing.any { it.isSuperChat && it.superChatId == incoming.superChatId }

<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
internal fun formatLiveSuperChatCountdown(remainingSec: Int): String {
    if (remainingSec <= 0) return "0s"
    val minutes = remainingSec / 60
    val seconds = remainingSec % 60
    return if (minutes > 0) {
        "%d:%02d".format(minutes, seconds)
    } else {
        "${seconds}s"
    }
}

/** 横屏留言条独立显示，竖屏实时弹窗跟随普通弹幕开关。 */
internal fun shouldShowLiveSuperChatFlash(
    showMediaOverlays: Boolean,
    isLandscape: Boolean,
    isDanmakuEnabled: Boolean,
    flashEnabled: Boolean,
): Boolean = showMediaOverlays && flashEnabled && (isLandscape || isDanmakuEnabled)
