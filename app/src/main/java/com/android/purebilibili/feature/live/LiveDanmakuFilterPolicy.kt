package com.android.purebilibili.feature.live

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.data.model.response.splitLiveMessageEmotes
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.data.model.response.splitLiveMessageEmotes
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.data.model.response.splitLiveMessageEmotes
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.data.model.response.splitLiveMessageEmotes
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.data.model.response.splitLiveMessageEmotes
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.data.model.response.splitLiveMessageEmotes
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.data.repository.LiveShieldInfo

private const val FORMAL_MEMBER_RANK = 10_000

/** Applies the live shield rules that can be evaluated from each incoming message. */
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
internal class LiveDanmakuFilterPolicy(info: LiveShieldInfo = LiveShieldInfo()) {
    private val keywords = info.keywords.map { it.keyword }.filter { it.isNotBlank() }
    private val userIds = info.users.map { it.uid }.filter { it > 0L }.toSet()
    private val level = info.level.coerceAtLeast(0)
    private val blockNonFormalMembers = info.rank > 0

    fun blocks(item: LiveDanmakuItem): Boolean {
        if (item.isSelf || item.isSystem || item.isSuperChat) return false
        if (item.uid in userIds) return true
        if (keywords.any { item.text.contains(it) }) return true
        val privileged = item.isAdmin || item.guardLevel > 0
        if (!privileged && level > 0 && item.userLevelKnown && item.userLevel < level) return true
        if (!privileged && blockNonFormalMembers &&
            item.userRankKnown && item.userRank < FORMAL_MEMBER_RANK
        ) return true
        return false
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
internal class LiveDanmakuFilterPolicy(
    info: LiveShieldInfo = LiveShieldInfo(),
    blockImageOnlyDanmaku: Boolean = false,
) {
    private val keywords = info.keywords.map { it.keyword }.filter { it.isNotBlank() }
    private val userIds = info.users.map { it.uid }.filter { it > 0L }.toSet()
    private val level = info.level.coerceAtLeast(0)
    private val blockImageOnlyDanmaku = blockImageOnlyDanmaku
    private val blockNonFormalMembers = info.rank > 0

    /** 返回命中的规则；null 表示放行。用于过滤历史只记录关键词/用户命中。 */
    fun matchedRule(item: LiveDanmakuItem): LiveDanmakuMatchedRule? {
        if (item.isSelf || item.isSystem || item.isSuperChat) return null
        if (blockImageOnlyDanmaku && isImageOnlyLiveDanmaku(item)) {
            return LiveDanmakuMatchedRule.ImageOnly
        }
        if (item.uid in userIds) return LiveDanmakuMatchedRule.User(item.uid)
        keywords.firstOrNull { item.text.contains(it) }
            ?.let { return LiveDanmakuMatchedRule.Keyword(it) }
        val privileged = item.isAdmin || item.guardLevel > 0
        if (!privileged && level > 0 && item.userLevelKnown && item.userLevel < level) {
            return LiveDanmakuMatchedRule.Level(level)
        }
        if (!privileged && blockNonFormalMembers &&
            item.userRankKnown && item.userRank < FORMAL_MEMBER_RANK
        ) {
            return LiveDanmakuMatchedRule.Rank
        }
        return null
    }

    fun blocks(item: LiveDanmakuItem): Boolean = matchedRule(item) != null
}

/** 直播弹幕命中类型；过滤历史当前只展示关键词和屏蔽用户。 */
internal sealed interface LiveDanmakuMatchedRule {
    data class Keyword(val word: String) : LiveDanmakuMatchedRule
    data class User(val uid: Long) : LiveDanmakuMatchedRule
    data class Level(val threshold: Int) : LiveDanmakuMatchedRule
    data object Rank : LiveDanmakuMatchedRule
    data object ImageOnly : LiveDanmakuMatchedRule
}

/** 整条弹幕都是表情图片或表情占位，没有真实文字。 */
internal fun isImageOnlyLiveDanmaku(item: LiveDanmakuItem): Boolean {
    if (item.isSystem || item.isSuperChat) return false
    val resources = buildMap {
        putAll(item.inlineEmotes)
        item.emoticon?.takeIf { it.url.isNotBlank() }?.let { putIfAbsent(item.text, it) }
    }
    if (resources.isEmpty()) return false
    if (!item.text.isBlank()) {
        val nonEmoteText = splitLiveMessageEmotes(item.text, resources.keys)
            .filterNot { it.second }
            .joinToString("") { it.first.trim() }
        if (nonEmoteText.isNotEmpty()) return false
    }
    return true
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
