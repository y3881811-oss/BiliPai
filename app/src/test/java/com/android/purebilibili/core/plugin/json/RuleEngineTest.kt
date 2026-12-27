package com.android.purebilibili.core.plugin.json

import android.app.Application
import com.android.purebilibili.plugin.sdk.DanmakuItem
import java.io.File
import kotlinx.serialization.json.Json
import com.android.purebilibili.data.model.response.Owner
import com.android.purebilibili.data.model.response.Stat
import com.android.purebilibili.data.model.response.VideoItem
import kotlinx.serialization.json.JsonPrimitive
import org.junit.Test
import kotlin.test.assertFalse
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], manifest = Config.NONE, application = Application::class)
class RuleEngineTest {

    @Test
    fun shouldShowVideo_exposesAdditionalFeedFieldsForFiltering() {
        val video = VideoItem(
            bvid = "BV1",
            title = "测试视频",
            owner = Owner(mid = 42L, name = "UP-A"),
            stat = Stat(view = 1_000, reply = 8),
            tid = 36,
            tname = "知识"
        )
        val rules = listOf(
            Rule(field = "stat.reply", op = "ge", value = JsonPrimitive(5), action = "hide"),
            Rule(field = "tid", op = "eq", value = JsonPrimitive(36), action = "hide"),
            Rule(field = "tname", op = "eq", value = JsonPrimitive("知识"), action = "hide")
        )

        assertFalse(RuleEngine.shouldShowVideo(video, rules))
    }

    @Test
    fun cleanerSampleFiltersSpamAndHighlightsTranslations() {
        val sample = sequenceOf(
            File("plugins/samples/danmaku_cleaner.json"),
            File("../plugins/samples/danmaku_cleaner.json")
        ).first { it.isFile }
        val plugin = Json.decodeFromString<JsonRulePlugin>(sample.readText())
        assertFalse(RuleEngine.shouldShowDanmaku(item("哈哈哈哈哈"), plugin.rules))
        val translation = item("【翻译】")
        assertTrue(RuleEngine.shouldShowDanmaku(translation, plugin.rules))
        val style = assertNotNull(RuleEngine.getDanmakuHighlightStyle(translation, plugin.rules))
        assertEquals(0xFFFFD700.toInt(), style.textColor)
        assertTrue(style.bold)
        assertNull(RuleEngine.getDanmakuHighlightStyle(item("普通弹幕"), plugin.rules))
    }

    @Test
    fun highlightColorParsingPreservesAlphaAndDistinguishesTransparentFromUnspecified() {
        fun color(value: String?) = assertNotNull(
            RuleEngine.getDanmakuHighlightStyle(
                item("【翻译】"),
                listOf(
                    Rule(
                        field = "content", op = "startsWith", value = JsonPrimitive("【"),
                        action = "highlight", style = HighlightStyle(color = value)
                    )
                )
            )
        ).textColor

        assertEquals(0x80000000.toInt(), color("#80000000"))
        assertEquals(0, color("#00000000"))
        assertNull(color(null))
        assertNull(color("not-a-color"))
    }

    @Test
    fun typeRulesSupportAdvancedAndBasModes() {
        val rules = listOf(
            Rule(field = "type", op = "eq", value = JsonPrimitive(9), action = "hide")
        )
        assertFalse(RuleEngine.shouldShowDanmaku(item("script").copy(type = 9), rules))
        assertTrue(RuleEngine.shouldShowDanmaku(item("advanced").copy(type = 7), rules))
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
    @Test
    fun excessiveConditionDepthStopsSafelyAndDeclickbaitRuleStillWorks() {
        var condition: Condition = Condition.Simple("content", RuleOperator.EQ, JsonPrimitive("hit"))
        repeat(RuleRegexBudget.MAX_CONDITION_DEPTH + 4) {
            condition = Condition.And(listOf(condition))
        }
        assertTrue(
            RuleEngine.shouldShowDanmaku(
                item("hit"),
                listOf(Rule(condition = condition, action = RuleAction.HIDE)),
            )
        )

        val video = VideoItem(bvid = "BV2", title = "震惊！这竟然是真的")
        val rewriteRule = Rule(
            condition = Condition.Simple("title", RuleOperator.REGEX, JsonPrimitive("^(震惊[！!])")),
            action = RuleAction.REWRITE_TITLE,
            pattern = "^(震惊[！!])\\s*",
            replacement = "",
        )
        assertEquals("这竟然是真的", RuleEngine.transformVideo(video, listOf(rewriteRule)).title)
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
    private fun item(content: String) = DanmakuItem(id = 1, content = content, timeMs = 0)
}
