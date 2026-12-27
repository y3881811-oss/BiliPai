package com.android.purebilibili.core.store

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class ContentFilterReason {
    BLOCKED_USER, KEYWORD, TITLE_PATTERN, AD_TITLE, GOODS, GOODS_DYNAMIC, AI_BOT, REPEATED_REPLY,
    DURATION, PLAY_COUNT, LIKE_RATIO, CATEGORY, SPONSORED, CLICKBAIT, TAG, PLUGIN,
    DYNAMIC_FORWARD, DYNAMIC_LOTTERY, DYNAMIC_RESERVE, DYNAMIC_ARTICLE, DYNAMIC_LIVE,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
}

enum class FilteredContentKind { COMMENT, VIDEO, DYNAMIC }
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
    DYNAMIC_CHARGING_EXCLUSIVE, LOCAL_COMMENT_RULE,
    LIVE_DANMAKU_KEYWORD, LIVE_DANMAKU_USER,
    RECOMMEND_TITLE, RECOMMEND_UP_NAME, LIVE_TITLE, LIVE_UP_NAME,
}

enum class FilteredContentKind { COMMENT, VIDEO, DYNAMIC, LIVE }
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    DYNAMIC_CHARGING_EXCLUSIVE, LOCAL_COMMENT_RULE,
    LIVE_DANMAKU_KEYWORD, LIVE_DANMAKU_USER,
    RECOMMEND_TITLE, RECOMMEND_UP_NAME, LIVE_TITLE, LIVE_UP_NAME, LIVE_AREA,
}

enum class FilteredContentKind { COMMENT, VIDEO, DYNAMIC, LIVE }
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

data class ContentFilterHit(
    val id: String,
    val text: String,
    val author: String,
    val reason: ContentFilterReason,
    val pluginName: String = "",
    val authorMid: Long = 0L,
    val matchedRule: String = "",
)

const val CONTENT_FILTER_HISTORY_LIMIT = 100

/** 只保留当前登录会话最近命中的内容，不写入存储。 */
object ContentFilterHistory {
    private val comments = LinkedHashMap<String, ContentFilterHit>()
    private val videos = LinkedHashMap<String, ContentFilterHit>()
    private val dynamics = LinkedHashMap<String, ContentFilterHit>()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    private val lives = LinkedHashMap<String, ContentFilterHit>()
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    private val lives = LinkedHashMap<String, ContentFilterHit>()
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    private val lives = LinkedHashMap<String, ContentFilterHit>()
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    private val lives = LinkedHashMap<String, ContentFilterHit>()
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    private val lives = LinkedHashMap<String, ContentFilterHit>()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    private val lives = LinkedHashMap<String, ContentFilterHit>()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    private val mutableRevision = MutableStateFlow(0L)
    val revision = mutableRevision.asStateFlow()
    private var account = TokenManager.accountIdentity.value

    @Synchronized
    fun record(
        kind: FilteredContentKind,
        hit: ContentFilterHit,
        session: AccountSessionIdentity = TokenManager.accountIdentity.value,
    ) {
        if (session != TokenManager.accountIdentity.value) return
        if (account != session) {
            account = session
            comments.clear()
            videos.clear()
            dynamics.clear()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            lives.clear()
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            lives.clear()
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            lives.clear()
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            lives.clear()
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            lives.clear()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            lives.clear()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        }
        val entries = entries(kind)
        if (entries[hit.id] == hit) return
        entries.remove(hit.id)
        entries[hit.id] = hit
        if (entries.size > CONTENT_FILTER_HISTORY_LIMIT) entries.remove(entries.keys.first())
        mutableRevision.value++
    }

    @Synchronized
    fun snapshot(kind: FilteredContentKind): List<ContentFilterHit> =
        if (account == TokenManager.accountIdentity.value) entries(kind).values.toList().asReversed()
        else emptyList()

    @Synchronized
    fun remove(kind: FilteredContentKind, id: String) {
        if (entries(kind).remove(id) != null) {
            mutableRevision.value++
        }
    }

    @Synchronized
    fun clear(kind: FilteredContentKind) {
        val entries = entries(kind)
        if (entries.isNotEmpty()) {
            entries.clear()
            mutableRevision.value++
        }
    }

    private fun entries(kind: FilteredContentKind) = when (kind) {
        FilteredContentKind.COMMENT -> comments
        FilteredContentKind.VIDEO -> videos
        FilteredContentKind.DYNAMIC -> dynamics
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        FilteredContentKind.LIVE -> lives
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        FilteredContentKind.LIVE -> lives
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        FilteredContentKind.LIVE -> lives
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        FilteredContentKind.LIVE -> lives
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        FilteredContentKind.LIVE -> lives
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        FilteredContentKind.LIVE -> lives
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }
}
