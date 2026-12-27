package com.android.purebilibili.core.plugin.json

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class CompiledRegexCacheTest {
    @Test fun repeatedAndMalformedRulesCompileOnlyOnce() {
        var compilations = 0
        val cache = CompiledRegexCache { pattern -> compilations++; Regex(pattern) }
        repeat(500) {
            assertTrue(cache.get("广告|推广")!!.containsMatchIn("这是推广内容"))
            assertNull(cache.get("["))
        }
        assertEquals(2, compilations)
    }

    @Test fun editedPatternsTakeEffectAndOldPatternsAreEvicted() {
        var compilations = 0
        val cache = CompiledRegexCache(capacity = 2) { pattern -> compilations++; Regex(pattern) }
        assertTrue(cache.get("广告")!!.containsMatchIn("广告"))
        assertFalse(cache.get("游戏")!!.containsMatchIn("广告"))
        cache.get("广告") // Most recently used rule survives.
        cache.get("音乐")
        cache.get("广告")
        assertEquals(3, compilations)
        cache.get("游戏")
        assertEquals(4, compilations)
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    @Test fun oversizedPatternIsRejectedWithoutCompiling() {
        var compilations = 0
        val cache = CompiledRegexCache { pattern -> compilations++; Regex(pattern) }
        assertNull(cache.get("a".repeat(RuleRegexBudget.MAX_PATTERN_LENGTH + 1)))
        assertEquals(0, compilations)
    }

    @Test fun regexBudgetStopsCatastrophicBacktrackingAndHandlesInvalidReplacement() {
        val evil = Regex("(a+)+$")
        val payload = "a".repeat(40) + "!"
        assertFalse(RuleRegexBudget.containsMatch(evil, payload, maxSteps = 5_000))
        assertEquals(payload, RuleRegexBudget.replace(evil, payload, "", maxSteps = 5_000))

        val normal = Regex("^震惊[！!]\\s*")
        assertTrue(RuleRegexBudget.containsMatch(normal, "震惊！快来看"))
        assertEquals("快来看", RuleRegexBudget.replace(normal, "震惊！快来看", ""))
        assertEquals("震惊！快来看", RuleRegexBudget.replace(normal, "震惊！快来看", "$9"))

        val longTitle = "prefix " + "a".repeat(RuleRegexBudget.MAX_INPUT_LENGTH + 10)
        assertEquals(longTitle, RuleRegexBudget.replace(Regex("prefix "), longTitle, ""))
        assertFalse(RuleRegexBudget.containsMatch(Regex("tail$"), "x".repeat(RuleRegexBudget.MAX_INPUT_LENGTH) + "tail"))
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
