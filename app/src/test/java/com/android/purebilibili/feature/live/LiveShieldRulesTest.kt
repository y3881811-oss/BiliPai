package com.android.purebilibili.feature.live

import com.android.purebilibili.data.repository.LiveShieldInfo
import com.android.purebilibili.data.repository.LiveShieldKeyword
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import org.junit.Assert.assertFalse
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
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class LiveShieldRulesTest {
    @Test
    fun `enable writes both rules before reading once and retains successful writes on stale response`() = runBlocking {
        val calls = mutableListOf<String>()
        val update = saveLiveShieldRules(
            linkedMapOf(LiveShieldRule.RANK to 1, LiveShieldRule.VERIFY to 1),
            write = { rule, value ->
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                calls += "${rule.apiType}=$value"
=======
                calls += "${rule.localLabel}=$value"
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                calls += "${rule.localLabel}=$value"
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                calls += "${rule.localLabel}=$value"
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                calls += "${rule.localLabel}=$value"
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                calls += "${rule.localLabel}=$value"
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                calls += "${rule.localLabel}=$value"
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                Result.success(Unit)
            },
            read = {
                calls += "read"
                Result.success(LiveShieldInfo(keywords = listOf(LiveShieldKeyword(keyword = "广告"))))
            },
        )

        assertEquals(listOf("rank=1", "verify=1", "read"), calls)
        assertNull(update.firstFailure)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        assertFalse(update.confirmed)
=======
        assertTrue(update.confirmed)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        assertTrue(update.confirmed)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        assertTrue(update.confirmed)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        assertTrue(update.confirmed)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        assertTrue(update.confirmed)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        assertTrue(update.confirmed)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        assertEquals(
            LiveShieldInfo(rank = 1, verify = 1, keywords = listOf(LiveShieldKeyword(keyword = "广告"))),
            update.mergeWith(null),
        )
    }

    @Test
    fun `partial failure with failed read changes only the saved rule`() = runBlocking {
        val failure = IllegalStateException("write failed")
        val update = saveLiveShieldRules(
            linkedMapOf(LiveShieldRule.RANK to 0, LiveShieldRule.VERIFY to 0),
            write = { rule, _ ->
                if (rule == LiveShieldRule.RANK) Result.success(Unit) else Result.failure(failure)
            },
            read = { Result.failure(IllegalStateException("read failed")) },
        )

        assertEquals(failure, update.firstFailure)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        assertFalse(update.confirmed)
=======
        assertTrue(update.confirmed)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        assertTrue(update.confirmed)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        assertTrue(update.confirmed)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        assertTrue(update.confirmed)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        assertTrue(update.confirmed)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        assertTrue(update.confirmed)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        assertEquals(LiveShieldInfo(level = 12, verify = 1), update.mergeWith(LiveShieldInfo(level = 12, rank = 1, verify = 1)))
    }

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun `matched readback confirms the successful changes`() = runBlocking {
        val update = saveLiveShieldRules(
            mapOf(LiveShieldRule.RANK to 1),
            write = { _, _ -> Result.success(Unit) },
            read = { Result.success(LiveShieldInfo(rank = 1)) },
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
    fun `local persistence treats successful writes as confirmed`() = runBlocking {
        val update = saveLiveShieldRules(
            mapOf(LiveShieldRule.RANK to 1),
            write = { _, _ -> Result.success(Unit) },
            read = { Result.success(LiveShieldInfo(rank = 0)) },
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
        )

        assertTrue(update.confirmed)
    }

    @Test
    fun `saving or disabling level requires no cloud readback`() = runBlocking {
        for (level in listOf(60, 0)) {
            val update = saveLiveShieldRules(
                mapOf(LiveShieldRule.LEVEL to level),
                write = { _, _ -> Result.success(Unit) },
                read = { error("local level triggered a cloud read") },
            )

            assertTrue(update.confirmed)
            assertEquals(level, update.mergeWith(LiveShieldInfo(level = 12)).level)
        }
    }

    @Test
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
    fun `turning global shield off keeps independent user level threshold`() = runBlocking {
        val calls = mutableListOf<String>()
        val update = saveLiveShieldRules(
            linkedMapOf(LiveShieldRule.RANK to 0, LiveShieldRule.VERIFY to 0),
            write = { rule, value ->
                calls += "${rule.localLabel}=$value"
                Result.success(Unit)
            },
            read = {
                calls += "read"
                Result.success(LiveShieldInfo(level = 12, rank = 0, verify = 0))
            },
        )

        assertEquals(listOf("rank=0", "verify=0", "read"), calls)
        assertEquals(12, update.mergeWith(LiveShieldInfo(level = 12, rank = 1, verify = 1)).level)
    }
    @Test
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
    fun `a failed batch does not read back or change any rules`() = runBlocking {
        val failure = IllegalStateException("write failed")
        val update = saveLiveShieldRules(
            mapOf(LiveShieldRule.RANK to 1, LiveShieldRule.VERIFY to 1),
            write = { _, _ -> Result.failure(failure) },
            read = { error("read called after all writes failed") },
        )

        assertTrue(update.saved.isEmpty())
        assertEquals(failure, update.firstFailure)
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
    fun `explicit local off overrides cloud rank and verify`() {
        val flags = LiveShieldLocalFlags(rank = false, verify = false)

        assertEquals(0, flags.resolveRank(cloudRank = 1))
        assertEquals(0, flags.resolveVerify(cloudVerify = 1))
    }

    @Test
    fun `unset local flags default on while unreadable flags keep cloud values`() {
        val unset = LiveShieldLocalFlags(rank = null, verify = null)
        assertEquals(1, unset.resolveRank(cloudRank = 0))
        assertEquals(1, unset.resolveVerify(cloudVerify = 0))
        assertEquals(3, (null as LiveShieldLocalFlags?).resolveRank(cloudRank = 3))
        assertEquals(2, (null as LiveShieldLocalFlags?).resolveVerify(cloudVerify = 2))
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
