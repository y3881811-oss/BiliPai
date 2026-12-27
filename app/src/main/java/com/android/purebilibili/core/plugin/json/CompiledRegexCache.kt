package com.android.purebilibili.core.plugin.json

import androidx.collection.LruCache

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
/** Patterns are content keys: editing/deleting a rule cannot reuse another rule's matcher.
 * Invalid patterns are cached too; malformed rules must not throw once per video/danmaku.
 */
internal class CompiledRegexCache(
    private val capacity: Int = 128,
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
/**
 * 规则引擎正则安全与性能边界：
 * - 限制单条正则长度，避免超长恶意模式；
 * - 限制单次匹配的输入窗口长度，防止异常长文本放大回溯开销；
 * - 通过步数预算包装 `CharSequence`，阻断灾难性回溯（ReDoS）导致的高 CPU / 卡顿。
 */
internal object RuleRegexBudget {
    const val MAX_PATTERN_LENGTH = 512
    const val MAX_INPUT_LENGTH = 2_048
    const val MAX_MATCH_STEPS = 20_000
    const val MAX_CONDITION_DEPTH = 16
    const val MAX_RULES_PER_PLUGIN = 256

    private class BudgetExceededException : RuntimeException(null, null, false, false)

    private class StepBudget(private val limit: Int) {
        private var remaining = limit

        fun consume() {
            if (--remaining < 0) throw BudgetExceededException()
        }
    }

    private class BudgetedCharSequence(
        private val delegate: CharSequence,
        private val budget: StepBudget,
    ) : CharSequence {
        override val length: Int
            get() = delegate.length

        override fun get(index: Int): Char {
            budget.consume()
            return delegate[index]
        }

        override fun subSequence(startIndex: Int, endIndex: Int): CharSequence =
            BudgetedCharSequence(delegate.subSequence(startIndex, endIndex), budget)

        override fun toString(): String = delegate.toString()
    }

    fun containsMatch(
        regex: Regex,
        input: String,
        maxInputLength: Int = MAX_INPUT_LENGTH,
        maxSteps: Int = MAX_MATCH_STEPS,
    ): Boolean {
        if (maxSteps <= 0) return false
        val bounded = if (input.length > maxInputLength) input.substring(0, maxInputLength) else input
        val sequence = BudgetedCharSequence(bounded, StepBudget(maxSteps))
        return try {
            regex.containsMatchIn(sequence)
        } catch (_: BudgetExceededException) {
            false
        } catch (_: IllegalArgumentException) {
            false
        } catch (_: IndexOutOfBoundsException) {
            false
        }
    }

    fun replace(
        regex: Regex,
        input: String,
        replacement: String,
        maxInputLength: Int = MAX_INPUT_LENGTH,
        maxSteps: Int = MAX_MATCH_STEPS,
    ): String {
        if (maxSteps <= 0 || input.length > maxInputLength) return input
        val sequence = BudgetedCharSequence(input, StepBudget(maxSteps))
        return try {
            regex.replace(sequence, replacement)
        } catch (_: BudgetExceededException) {
            input
        } catch (_: IllegalArgumentException) {
            input
        } catch (_: IndexOutOfBoundsException) {
            input
        }
    }
}

/** Patterns are content keys: editing/deleting a rule cannot reuse another rule's matcher.
 * Invalid or oversized patterns are cached too; malformed rules must not throw once per video/danmaku.
 */
internal class CompiledRegexCache(
    private val capacity: Int = 128,
    private val maxPatternLength: Int = RuleRegexBudget.MAX_PATTERN_LENGTH,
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
    private val compile: (String) -> Regex = { Regex(it) },
) {
    private data class Entry(val regex: Regex?)
    private val entries = LruCache<String, Entry>(capacity.coerceAtLeast(1))

    @Synchronized
    fun get(pattern: String): Regex? {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        if (pattern.length > maxPatternLength) return null
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        if (pattern.length > maxPatternLength) return null
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        if (pattern.length > maxPatternLength) return null
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        if (pattern.length > maxPatternLength) return null
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        if (pattern.length > maxPatternLength) return null
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        entries.get(pattern)?.let { return it.regex }
        val compiled = try { compile(pattern) } catch (_: IllegalArgumentException) { null }
        entries.put(pattern, Entry(compiled))
        return compiled
    }
}
