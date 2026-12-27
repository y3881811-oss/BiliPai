package com.android.purebilibili.feature.home

import java.time.LocalDateTime
import java.time.LocalTime
import java.util.Locale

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
internal const val SLEEP_REMINDER_AUTO_DISMISS_DELAY_MS = 5_000L

internal fun sleepReminderRemainingFraction(elapsedMs: Long, timeoutMs: Long): Float =
    if (timeoutMs <= 0L) 0f else 1f - elapsedMs.coerceIn(0L, timeoutMs).toFloat() / timeoutMs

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
internal const val SLEEP_REMINDER_WINDOW_END_HOUR = 5
internal const val SLEEP_REMINDER_DEFAULT_START_MINUTES = 22 * 60 + 30

internal val SLEEP_REMINDER_PRESET_MINUTES = listOf(
    -1, // 默认深夜时段 (22:30)
    22 * 60 + 30,
    23 * 60,
    23 * 60 + 30,
    0,
    30,
    60,
)

/** 首页深夜睡眠提醒配置。 */
data class SleepReminderConfig(
<<<<<<< HEAD
<<<<<<< HEAD
    val enabled: Boolean = true,
=======
    val enabled: Boolean = false,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val enabled: Boolean = false,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val bedtimeMinutesOfDay: Int = -1,
    val dismissedNightKey: String = "",
)

internal fun resolveSleepReminderNightKey(
    now: LocalDateTime = LocalDateTime.now(),
): String {
    val logicalDate = if (now.hour < SLEEP_REMINDER_WINDOW_END_HOUR) {
        now.toLocalDate().minusDays(1)
    } else {
        now.toLocalDate()
    }
    return logicalDate.toString()
}

internal fun resolveSleepReminderStartMinutes(bedtimeMinutesOfDay: Int): Int =
    if (bedtimeMinutesOfDay in 0 until 24 * 60) bedtimeMinutesOfDay else SLEEP_REMINDER_DEFAULT_START_MINUTES

internal fun isWithinSleepReminderWindow(
    config: SleepReminderConfig,
    now: LocalTime = LocalTime.now(),
): Boolean {
    if (!config.enabled) return false
    val startMinutes = resolveSleepReminderStartMinutes(config.bedtimeMinutesOfDay)
    val endMinutes = SLEEP_REMINDER_WINDOW_END_HOUR * 60
    val nowMinutes = now.hour * 60 + now.minute
    return if (startMinutes >= endMinutes) {
        nowMinutes >= startMinutes || nowMinutes < endMinutes
    } else {
        nowMinutes in startMinutes until endMinutes
    }
}

internal fun shouldShowHomeSleepReminderBanner(
    config: SleepReminderConfig,
    now: LocalDateTime = LocalDateTime.now(),
): Boolean {
    if (!isWithinSleepReminderWindow(config, now.toLocalTime())) return false
    return config.dismissedNightKey != resolveSleepReminderNightKey(now)
}

internal fun formatSleepReminderTime(minutesOfDay: Int): String {
    val normalized = ((minutesOfDay % (24 * 60)) + 24 * 60) % (24 * 60)
    return String.format(Locale.US, "%02d:%02d", normalized / 60, normalized % 60)
}
