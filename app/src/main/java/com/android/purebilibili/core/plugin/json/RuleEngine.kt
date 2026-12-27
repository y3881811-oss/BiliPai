// 文件路径: core/plugin/json/RuleEngine.kt
package com.android.purebilibili.core.plugin.json

import com.android.purebilibili.plugin.sdk.DanmakuItem
import com.android.purebilibili.plugin.sdk.DanmakuStyle
import com.android.purebilibili.core.util.Logger
import com.android.purebilibili.data.model.response.VideoItem
import kotlinx.serialization.json.*

private const val TAG = "RuleEngine"

/**
 * 🔧 规则引擎
 * 
 * 评估 JSON 规则并执行相应动作。
 *  支持 AND/OR 复合条件的递归评估。
 */
object RuleEngine {
    private val regexCache = CompiledRegexCache()

    /** Called by the serialized IO store so first use does not compile on a scrolling frame. */
    internal fun prepare(rules: List<Rule>) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        fun visit(condition: Condition) {
=======
        fun visit(condition: Condition, depth: Int) {
            if (depth > RuleRegexBudget.MAX_CONDITION_DEPTH) return
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        fun visit(condition: Condition, depth: Int) {
            if (depth > RuleRegexBudget.MAX_CONDITION_DEPTH) return
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        fun visit(condition: Condition, depth: Int) {
            if (depth > RuleRegexBudget.MAX_CONDITION_DEPTH) return
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        fun visit(condition: Condition, depth: Int) {
            if (depth > RuleRegexBudget.MAX_CONDITION_DEPTH) return
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        fun visit(condition: Condition, depth: Int) {
            if (depth > RuleRegexBudget.MAX_CONDITION_DEPTH) return
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            when (condition) {
                is Condition.Simple -> if (condition.op == RuleOperator.REGEX) {
                    (condition.value as? JsonPrimitive)?.contentOrNull?.let { regexCache.get(it) }
                }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                is Condition.And -> condition.conditions.forEach(::visit)
                is Condition.Or -> condition.conditions.forEach(::visit)
            }
        }
        rules.forEach { rule ->
            rule.toCondition()?.let(::visit)
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                is Condition.And -> condition.conditions.forEach { visit(it, depth + 1) }
                is Condition.Or -> condition.conditions.forEach { visit(it, depth + 1) }
            }
        }
        rules.forEach { rule ->
            rule.toCondition()?.let { visit(it, 0) }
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
            if (!rule.pattern.isNullOrBlank()) {
                regexCache.get(rule.pattern)
            }
        }
    }

    /**
     * 评估视频是否应该显示（hide 与 fold 在主列表收拢过滤）
     */
    fun shouldShowVideo(video: VideoItem, rules: List<Rule>): Boolean {
        for (rule in rules) {
            if (rule.action != RuleAction.HIDE && rule.action != RuleAction.FOLD) continue
            
            val condition = rule.toCondition() ?: continue
            if (evaluateCondition(condition) { field -> getVideoFieldValue(video, field) }) {
                Logger.d(TAG) { "🚫 隐藏/折叠视频: ${video.title} (规则匹配)" }
                return false
            }
        }
        return true
    }

    /**
     * 执行 `.bpx` feed.pipe 原地净化与语义标签动作（rewriteTitle / badge）
     */
    fun transformVideo(video: VideoItem, rules: List<Rule>): VideoItem {
        var currentTitle = video.title
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        var currentReason = video.recommendationReason
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        var currentReason = video.recommendationReason
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        var currentReason = video.recommendationReason
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        var currentReason = video.recommendationReason
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        var currentReason = video.recommendationReason
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        for (rule in rules) {
            if (rule.action != RuleAction.REWRITE_TITLE && rule.action != RuleAction.BADGE) continue
            val condition = rule.toCondition() ?: continue
            if (!evaluateCondition(condition) { field ->
                    if (field == "title") currentTitle else getVideoFieldValue(video, field)
                }
            ) continue
            when (rule.action) {
                RuleAction.REWRITE_TITLE -> {
                    val regex = rule.pattern?.takeIf { it.isNotBlank() }?.let(regexCache::get)
                    if (regex != null) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        val cleaned = regex.replace(currentTitle, rule.replacement.orEmpty()).trim()
=======
                        val cleaned = RuleRegexBudget.replace(regex, currentTitle, rule.replacement.orEmpty()).trim()
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                        val cleaned = RuleRegexBudget.replace(regex, currentTitle, rule.replacement.orEmpty()).trim()
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        val cleaned = RuleRegexBudget.replace(regex, currentTitle, rule.replacement.orEmpty()).trim()
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        val cleaned = RuleRegexBudget.replace(regex, currentTitle, rule.replacement.orEmpty()).trim()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        val cleaned = RuleRegexBudget.replace(regex, currentTitle, rule.replacement.orEmpty()).trim()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        if (cleaned.isNotEmpty()) currentTitle = cleaned
                    }
                }
                RuleAction.BADGE -> {
                    val badge = rule.text?.trim().orEmpty()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    if (badge.isNotEmpty() && !currentTitle.startsWith("[$badge]")) {
                        currentTitle = "[$badge] $currentTitle"
=======
                    if (badge.isNotEmpty()) {
                        currentReason = badge
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    if (badge.isNotEmpty()) {
                        currentReason = badge
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    if (badge.isNotEmpty()) {
                        currentReason = badge
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    if (badge.isNotEmpty()) {
                        currentReason = badge
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    if (badge.isNotEmpty()) {
                        currentReason = badge
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    }
                }
            }
        }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        return if (currentTitle == video.title) video else video.copy(title = currentTitle)
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        return if (currentTitle == video.title && currentReason == video.recommendationReason) {
            video
        } else {
            video.copy(title = currentTitle, recommendationReason = currentReason)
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
    
    /**
     * 评估弹幕是否应该显示
     */
    fun shouldShowDanmaku(danmaku: DanmakuItem, rules: List<Rule>): Boolean {
        for (rule in rules) {
            if (rule.action != RuleAction.HIDE) continue
            
            val condition = rule.toCondition() ?: continue
            if (evaluateCondition(condition) { field -> getDanmakuFieldValue(danmaku, field) }) {
                return false
            }
        }
        return true
    }
    
    /**
     * 获取弹幕高亮样式
     */
    fun getDanmakuHighlightStyle(danmaku: DanmakuItem, rules: List<Rule>): DanmakuStyle? {
        for (rule in rules) {
            if (rule.action != RuleAction.HIGHLIGHT) continue
            
            val condition = rule.toCondition() ?: continue
            if (evaluateCondition(condition) { field -> getDanmakuFieldValue(danmaku, field) }) {
                return rule.style?.toDanmakuStyle()
            }
        }
        return null
    }
    
    // ============  复合条件评估 ============
    
    /**
     * 递归评估条件表达式
     * 
     * @param condition 条件对象（Simple/And/Or）
     * @param fieldValueGetter 字段值获取函数
     * @return 条件是否满足
     */
    private fun evaluateCondition(
        condition: Condition,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        fieldValueGetter: (String) -> Any?
    ): Boolean {
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        depth: Int = 0,
        fieldValueGetter: (String) -> Any?,
    ): Boolean {
        if (depth > RuleRegexBudget.MAX_CONDITION_DEPTH) return false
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
        return when (condition) {
            is Condition.Simple -> {
                val fieldValue = fieldValueGetter(condition.field)
                evaluatePrimitive(fieldValue, condition.op, condition.value)
            }
            is Condition.And -> {
                // AND: 所有子条件都必须满足
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                condition.conditions.all { child -> evaluateCondition(child, fieldValueGetter) }
            }
            is Condition.Or -> {
                // OR: 任一子条件满足即可
                condition.conditions.any { child -> evaluateCondition(child, fieldValueGetter) }
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                condition.conditions.all { child -> evaluateCondition(child, depth + 1, fieldValueGetter) }
            }
            is Condition.Or -> {
                // OR: 任一子条件满足即可
                condition.conditions.any { child -> evaluateCondition(child, depth + 1, fieldValueGetter) }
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
        }
    }
    
    // ============ 字段值获取 ============
    
    /**
     * 获取视频字段值
     */
    private fun getVideoFieldValue(video: VideoItem, field: String): Any? {
        return when (field) {
            "title" -> video.title
            "duration", "durationSec" -> video.duration
            "bvid" -> video.bvid
            "tid" -> video.tid
            "tname", "zoneName" -> video.tname
            "owner.mid" -> video.owner.mid
            "owner.name" -> video.owner.name
            "stat.view" -> video.stat.view
            "stat.like" -> video.stat.like
            "stat.reply" -> video.stat.reply
            "stat.danmaku" -> video.stat.danmaku
            "stat.coin" -> video.stat.coin
            "stat.favorite" -> video.stat.favorite
            else -> null
        }
    }
    
    /**
     * 获取弹幕字段值
     */
    private fun getDanmakuFieldValue(danmaku: DanmakuItem, field: String): Any? {
        return when (field) {
            "content" -> danmaku.content
            "userId" -> danmaku.userId
            "type" -> danmaku.type
            else -> null
        }
    }
    
    // ============ 基础条件评估 ============
    
    /**
     * 评估基础条件（单个字段比较）
     */
    private fun evaluatePrimitive(fieldValue: Any?, op: String, ruleValue: JsonElement): Boolean {
        if (fieldValue == null) return false
        
        return when (op) {
            RuleOperator.EQ -> compareEquals(fieldValue, ruleValue)
            RuleOperator.NE -> !compareEquals(fieldValue, ruleValue)
            RuleOperator.LT -> compareNumber(fieldValue, ruleValue) { a, b -> a < b }
            RuleOperator.LE -> compareNumber(fieldValue, ruleValue) { a, b -> a <= b }
            RuleOperator.GT -> compareNumber(fieldValue, ruleValue) { a, b -> a > b }
            RuleOperator.GE -> compareNumber(fieldValue, ruleValue) { a, b -> a >= b }
            RuleOperator.CONTAINS -> fieldValue.toString().contains(ruleValue.jsonPrimitive.content, ignoreCase = true)
            RuleOperator.STARTS_WITH -> fieldValue.toString().startsWith(ruleValue.jsonPrimitive.content, ignoreCase = true)
            RuleOperator.ENDS_WITH -> fieldValue.toString().endsWith(ruleValue.jsonPrimitive.content, ignoreCase = true)
            RuleOperator.REGEX -> {
                try {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    regexCache.get(ruleValue.jsonPrimitive.content)?.containsMatchIn(fieldValue.toString()) == true
=======
                    val regex = regexCache.get(ruleValue.jsonPrimitive.content) ?: return false
                    RuleRegexBudget.containsMatch(regex, fieldValue.toString())
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    val regex = regexCache.get(ruleValue.jsonPrimitive.content) ?: return false
                    RuleRegexBudget.containsMatch(regex, fieldValue.toString())
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    val regex = regexCache.get(ruleValue.jsonPrimitive.content) ?: return false
                    RuleRegexBudget.containsMatch(regex, fieldValue.toString())
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    val regex = regexCache.get(ruleValue.jsonPrimitive.content) ?: return false
                    RuleRegexBudget.containsMatch(regex, fieldValue.toString())
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    val regex = regexCache.get(ruleValue.jsonPrimitive.content) ?: return false
                    RuleRegexBudget.containsMatch(regex, fieldValue.toString())
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                } catch (e: Exception) {
                    false
                }
            }
            RuleOperator.IN -> {
                if (ruleValue is JsonArray) {
                    ruleValue.any { compareEquals(fieldValue, it) }
                } else false
            }
            else -> false
        }
    }
    
    private fun compareEquals(fieldValue: Any, ruleValue: JsonElement): Boolean {
        return when (fieldValue) {
            is String -> fieldValue == ruleValue.jsonPrimitive.contentOrNull
            is Int -> fieldValue == ruleValue.jsonPrimitive.intOrNull
            is Long -> fieldValue == ruleValue.jsonPrimitive.longOrNull
            is Double -> fieldValue == ruleValue.jsonPrimitive.doubleOrNull
            is Boolean -> fieldValue == ruleValue.jsonPrimitive.booleanOrNull
            else -> fieldValue.toString() == ruleValue.jsonPrimitive.contentOrNull
        }
    }
    
    private fun compareNumber(fieldValue: Any, ruleValue: JsonElement, comparator: (Double, Double) -> Boolean): Boolean {
        val a = when (fieldValue) {
            is Int -> fieldValue.toDouble()
            is Long -> fieldValue.toDouble()
            is Double -> fieldValue
            is Float -> fieldValue.toDouble()
            else -> return false
        }
        val b = ruleValue.jsonPrimitive.doubleOrNull ?: return false
        return comparator(a, b)
    }
    
    /**
     * 转换高亮样式
     */
    private fun HighlightStyle.toDanmakuStyle(): DanmakuStyle {
        val textColor = color?.let { 
            try {
                android.graphics.Color.parseColor(it)
            } catch (e: Exception) { null }
        }
        return DanmakuStyle(
            textColor = textColor,
            borderColor = null,
            backgroundColor = null,
            bold = bold,
            scale = scale
        )
    }
}
