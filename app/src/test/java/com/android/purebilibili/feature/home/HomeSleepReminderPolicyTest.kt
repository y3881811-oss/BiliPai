package com.android.purebilibili.feature.home

import java.time.LocalDateTime
import java.time.LocalTime
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class HomeSleepReminderPolicyTest {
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
    fun countdownTracksVisibleTimeAndStopsAtZero() {
        val duration = SLEEP_REMINDER_AUTO_DISMISS_DELAY_MS
        assertEquals(1f, sleepReminderRemainingFraction(0L, duration))
        assertEquals(0.5f, sleepReminderRemainingFraction(2_500L, duration))
        assertEquals(0f, sleepReminderRemainingFraction(5_000L, duration))
        assertEquals(0f, sleepReminderRemainingFraction(5_100L, duration))
        assertEquals(0.5f, sleepReminderRemainingFraction(5_000L, 10_000L))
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

    @Test
    fun `default bedtime window runs from 22_30 until 05_00`() {
        val config = SleepReminderConfig(enabled = true, bedtimeMinutesOfDay = -1)
        assertFalse(isWithinSleepReminderWindow(config, LocalTime.of(22, 29)))
        assertTrue(isWithinSleepReminderWindow(config, LocalTime.of(22, 30)))
        assertTrue(isWithinSleepReminderWindow(config, LocalTime.of(0, 3)))
        assertTrue(isWithinSleepReminderWindow(config, LocalTime.of(4, 59)))
        assertFalse(isWithinSleepReminderWindow(config, LocalTime.of(5, 0)))
        assertFalse(isWithinSleepReminderWindow(config, LocalTime.of(14, 0)))
    }

    @Test
    fun `post midnight bedtime stays inside same night until 05_00`() {
        val config = SleepReminderConfig(enabled = true, bedtimeMinutesOfDay = 30) // 00:30
        assertFalse(isWithinSleepReminderWindow(config, LocalTime.of(23, 59)))
        assertFalse(isWithinSleepReminderWindow(config, LocalTime.of(0, 29)))
        assertTrue(isWithinSleepReminderWindow(config, LocalTime.of(0, 30)))
        assertTrue(isWithinSleepReminderWindow(config, LocalTime.of(3, 15)))
        assertFalse(isWithinSleepReminderWindow(config, LocalTime.of(5, 0)))
    }

    @Test
    fun `logical night key groups post midnight dismissal with previous evening`() {
        val beforeMidnight = LocalDateTime.of(2026, 12, 8, 23, 45)
        val afterMidnight = LocalDateTime.of(2026, 12, 9, 0, 10)
        val nextNight = LocalDateTime.of(2026, 12, 9, 23, 0)

        assertEquals("2026-12-08", resolveSleepReminderNightKey(beforeMidnight))
        assertEquals("2026-12-08", resolveSleepReminderNightKey(afterMidnight))
        assertEquals("2026-12-09", resolveSleepReminderNightKey(nextNight))

        val dismissedTonight = SleepReminderConfig(
            enabled = true,
            bedtimeMinutesOfDay = -1,
            dismissedNightKey = "2026-12-08",
        )
        assertFalse(shouldShowHomeSleepReminderBanner(dismissedTonight, afterMidnight))
        assertTrue(shouldShowHomeSleepReminderBanner(dismissedTonight, nextNight))
    }

    @Test
    fun `disabled reminder never shows banner`() {
        val config = SleepReminderConfig(enabled = false, bedtimeMinutesOfDay = -1)
        assertFalse(shouldShowHomeSleepReminderBanner(config, LocalDateTime.of(2026, 12, 9, 0, 3)))
    }
}
