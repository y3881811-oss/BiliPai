package com.android.purebilibili.feature.dynamic

import com.android.purebilibili.core.store.ContentFilterReason
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.store.home.DynamicFeedTypeFilterPreferences
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.store.home.DynamicFeedTypeFilterPreferences
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.store.home.DynamicFeedTypeFilterPreferences
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.store.home.DynamicFeedTypeFilterPreferences
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.store.home.DynamicFeedTypeFilterPreferences
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.store.home.DynamicFeedTypeFilterPreferences
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.data.model.response.DynamicItem
import com.android.purebilibili.data.repository.recordFilteredDynamic

data class DynamicFeedFilterState(
    val selectedFollowGroupTagId: Long? = null,
    val hideForward: Boolean = false,
    val hideLottery: Boolean = false,
    val hideGoods: Boolean = false,
    val hideReserve: Boolean = false,
    val hideArticle: Boolean = false,
    val hideLiveRcmd: Boolean = false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val hideChargingExclusive: Boolean = false,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val hideChargingExclusive: Boolean = false,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val hideChargingExclusive: Boolean = false,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val hideChargingExclusive: Boolean = false,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val hideChargingExclusive: Boolean = false,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val hideChargingExclusive: Boolean = false,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
) {
    val hasTypeFilter: Boolean
        get() = hideForward ||
            hideLottery ||
            hideGoods ||
            hideReserve ||
            hideArticle ||
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            hideLiveRcmd
=======
            hideLiveRcmd ||
            hideChargingExclusive
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            hideLiveRcmd ||
            hideChargingExclusive
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            hideLiveRcmd ||
            hideChargingExclusive
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            hideLiveRcmd ||
            hideChargingExclusive
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            hideLiveRcmd ||
            hideChargingExclusive
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            hideLiveRcmd ||
            hideChargingExclusive
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    val isActive: Boolean
        get() = selectedFollowGroupTagId != null || hasTypeFilter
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
internal fun DynamicFeedTypeFilterPreferences.toFilterState(
    selectedFollowGroupTagId: Long?,
): DynamicFeedFilterState = DynamicFeedFilterState(
    selectedFollowGroupTagId = selectedFollowGroupTagId,
    hideForward = hideForward,
    hideLottery = hideLottery,
    hideGoods = hideGoods,
    hideReserve = hideReserve,
    hideArticle = hideArticle,
    hideLiveRcmd = hideLiveRcmd,
    hideChargingExclusive = hideChargingExclusive,
)

internal fun DynamicFeedFilterState.toPreferences(): DynamicFeedTypeFilterPreferences =
    DynamicFeedTypeFilterPreferences(
        hideForward = hideForward,
        hideLottery = hideLottery,
        hideGoods = hideGoods,
        hideReserve = hideReserve,
        hideArticle = hideArticle,
        hideLiveRcmd = hideLiveRcmd,
        hideChargingExclusive = hideChargingExclusive,
    )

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
internal fun filterDynamicFeedItems(
    items: List<DynamicItem>,
    filter: DynamicFeedFilterState,
    selectedGroupMemberMids: Set<Long>?,
): List<DynamicItem> {
    if (!filter.isActive || items.isEmpty()) return items
    return items.filter { item ->
        shouldKeepDynamicFeedItem(
            item = item,
            filter = filter,
            selectedGroupMemberMids = selectedGroupMemberMids,
        )
    }
}

internal fun resolveDynamicTypeFilterReason(
    item: DynamicItem,
    filter: DynamicFeedFilterState,
): ContentFilterReason? {
    if (filter.hideForward && item.type == "DYNAMIC_TYPE_FORWARD") return ContentFilterReason.DYNAMIC_FORWARD
    if (filter.hideArticle && (item.type == "DYNAMIC_TYPE_ARTICLE" || item.orig?.type == "DYNAMIC_TYPE_ARTICLE")) {
        return ContentFilterReason.DYNAMIC_ARTICLE
    }
    if (filter.hideLiveRcmd && (item.type == "DYNAMIC_TYPE_LIVE_RCMD" || item.orig?.type == "DYNAMIC_TYPE_LIVE_RCMD")) {
        return ContentFilterReason.DYNAMIC_LIVE
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    if (filter.hideChargingExclusive && (isChargingExclusiveDynamic(item) || item.orig?.let(::isChargingExclusiveDynamic) == true)) {
        return ContentFilterReason.DYNAMIC_CHARGING_EXCLUSIVE
    }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    if (filter.hideChargingExclusive && (isChargingExclusiveDynamic(item) || item.orig?.let(::isChargingExclusiveDynamic) == true)) {
        return ContentFilterReason.DYNAMIC_CHARGING_EXCLUSIVE
    }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    if (filter.hideChargingExclusive && (isChargingExclusiveDynamic(item) || item.orig?.let(::isChargingExclusiveDynamic) == true)) {
        return ContentFilterReason.DYNAMIC_CHARGING_EXCLUSIVE
    }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    if (filter.hideChargingExclusive && (isChargingExclusiveDynamic(item) || item.orig?.let(::isChargingExclusiveDynamic) == true)) {
        return ContentFilterReason.DYNAMIC_CHARGING_EXCLUSIVE
    }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    if (filter.hideChargingExclusive && (isChargingExclusiveDynamic(item) || item.orig?.let(::isChargingExclusiveDynamic) == true)) {
        return ContentFilterReason.DYNAMIC_CHARGING_EXCLUSIVE
    }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    if (filter.hideChargingExclusive && (isChargingExclusiveDynamic(item) || item.orig?.let(::isChargingExclusiveDynamic) == true)) {
        return ContentFilterReason.DYNAMIC_CHARGING_EXCLUSIVE
    }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    if (filter.hideGoods && (isGoodsDynamic(item) || item.orig?.let(::isGoodsDynamic) == true)) {
        return ContentFilterReason.GOODS_DYNAMIC
    }
    if (filter.hideReserve && (isReserveDynamic(item) || item.orig?.let(::isReserveDynamic) == true)) {
        return ContentFilterReason.DYNAMIC_RESERVE
    }
    if (filter.hideLottery && (isLotteryDynamic(item) || item.orig?.let(::isLotteryDynamic) == true)) {
        return ContentFilterReason.DYNAMIC_LOTTERY
    }
    return null
}

internal fun recordFilteredDynamicFeedTypeHits(
    items: List<DynamicItem>,
    filter: DynamicFeedFilterState,
) {
    if (!filter.hasTypeFilter || items.isEmpty()) return
    for (item in items) {
        val reason = resolveDynamicTypeFilterReason(item, filter) ?: continue
        recordFilteredDynamic(item, reason)
    }
}

internal fun shouldKeepDynamicFeedItem(
    item: DynamicItem,
    filter: DynamicFeedFilterState,
    selectedGroupMemberMids: Set<Long>?,
): Boolean {
    if (filter.selectedFollowGroupTagId != null && selectedGroupMemberMids != null) {
        val authorMid = item.modules.module_author?.mid ?: 0L
        if (authorMid !in selectedGroupMemberMids) return false
    }
    return resolveDynamicTypeFilterReason(item, filter) == null
}

internal fun extractDynamicFilterText(item: DynamicItem): String = buildString {
    appendDynamicOwnText(item)
    item.orig?.let { orig ->
        if (isNotEmpty()) append('\n')
        appendDynamicOwnText(orig)
    }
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
private fun isChargingExclusiveDynamic(item: DynamicItem): Boolean {
    // 视频/合集卡上的结构化标记，聚合 is_charging_arc / is_upower_exclusive / ugc_pay / badge。
    val major = item.modules.module_dynamic?.major
    if (major?.archive?.isChargingExclusive == true) return true
    if (major?.ugc_season?.archive?.isChargingExclusive == true) return true
    // 充电专属图文动态的 basic.is_only_fans 标记。
    return item.basic?.is_only_fans == true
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
private fun isGoodsDynamic(item: DynamicItem): Boolean {
    val additional = item.modules.module_dynamic?.additional ?: return false
    return additional.goods != null || additional.type == "ADDITIONAL_TYPE_GOODS"
}

private fun isReserveDynamic(item: DynamicItem): Boolean {
    val additional = item.modules.module_dynamic?.additional ?: return false
    return additional.reserve != null || additional.type == "ADDITIONAL_TYPE_RESERVE"
}

private fun isLotteryDynamic(item: DynamicItem): Boolean {
    val additional = item.modules.module_dynamic?.additional
    if (additional?.type == "ADDITIONAL_TYPE_LOTTERY") return true
    val desc = item.modules.module_dynamic?.desc?.text.orEmpty()
    return desc.contains("互动抽奖")
}

private fun StringBuilder.appendDynamicOwnText(item: DynamicItem) {
    val dynamic = item.modules.module_dynamic ?: return
    dynamic.desc?.text?.takeIf { it.isNotBlank() }?.let { append(it).append('\n') }
    dynamic.major?.archive?.title?.takeIf { it.isNotBlank() }?.let { append(it).append('\n') }
    dynamic.major?.opus?.title?.takeIf { it.isNotBlank() }?.let { append(it).append('\n') }
    dynamic.major?.opus?.summary?.text?.takeIf { it.isNotBlank() }?.let { append(it).append('\n') }
    dynamic.major?.article?.title?.takeIf { it.isNotBlank() }?.let { append(it).append('\n') }
}
