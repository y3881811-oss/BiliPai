package com.android.purebilibili.feature.live

import com.android.purebilibili.data.repository.LiveShieldInfo

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
internal enum class LiveShieldRule(val apiType: String) {
=======
internal enum class LiveShieldRule(val localLabel: String) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
internal enum class LiveShieldRule(val localLabel: String) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
internal enum class LiveShieldRule(val localLabel: String) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
internal enum class LiveShieldRule(val localLabel: String) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
internal enum class LiveShieldRule(val localLabel: String) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
internal enum class LiveShieldRule(val localLabel: String) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    LEVEL("level"),
    RANK("rank"),
    VERIFY("verify");

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val isCloudSynced: Boolean get() = this != LEVEL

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
    fun valueIn(info: LiveShieldInfo): Int = when (this) {
        LEVEL -> info.level
        RANK -> info.rank
        VERIFY -> info.verify
    }

    fun update(info: LiveShieldInfo, value: Int): LiveShieldInfo = when (this) {
        LEVEL -> info.copy(level = value)
        RANK -> info.copy(rank = value)
        VERIFY -> info.copy(verify = value)
    }
}

internal data class LiveShieldRuleUpdate(
    val saved: Map<LiveShieldRule, Int>,
    val firstFailure: Throwable?,
    val refreshed: LiveShieldInfo?,
) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val confirmed: Boolean
        get() = saved.all { (rule, value) ->
            !rule.isCloudSynced || refreshed?.let(rule::valueIn) == value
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
    /** 所有规则均已本地持久化；只要有成功写入即视为确认。 */
    val confirmed: Boolean get() = saved.isNotEmpty()

    /** 云端回读只用于补充关键词/用户列表；规则值以本地写入为准。 */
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
    fun mergeWith(previous: LiveShieldInfo?): LiveShieldInfo =
        saved.entries.fold(refreshed ?: previous ?: LiveShieldInfo()) { info, (rule, value) ->
            rule.update(info, value)
        }
}

internal suspend fun saveLiveShieldRules(
    changes: Map<LiveShieldRule, Int>,
    write: suspend (LiveShieldRule, Int) -> Result<Unit>,
    read: suspend () -> Result<LiveShieldInfo>,
): LiveShieldRuleUpdate {
    val saved = mutableMapOf<LiveShieldRule, Int>()
    var firstFailure: Throwable? = null
    for ((rule, value) in changes) {
        write(rule, value).fold(
            onSuccess = { saved[rule] = value },
            onFailure = { if (firstFailure == null) firstFailure = it },
        )
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val refreshed = if (saved.keys.any { it.isCloudSynced }) read().getOrNull() else null
=======
    // 等级阈值完全本地化；rank/verify 变更后仍读取一次云端以刷新关键词和屏蔽用户列表。
    val refreshed = if (saved.keys.any { it != LiveShieldRule.LEVEL }) read().getOrNull() else null
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    // 等级阈值完全本地化；rank/verify 变更后仍读取一次云端以刷新关键词和屏蔽用户列表。
    val refreshed = if (saved.keys.any { it != LiveShieldRule.LEVEL }) read().getOrNull() else null
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    // 等级阈值完全本地化；rank/verify 变更后仍读取一次云端以刷新关键词和屏蔽用户列表。
    val refreshed = if (saved.keys.any { it != LiveShieldRule.LEVEL }) read().getOrNull() else null
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    // 等级阈值完全本地化；rank/verify 变更后仍读取一次云端以刷新关键词和屏蔽用户列表。
    val refreshed = if (saved.keys.any { it != LiveShieldRule.LEVEL }) read().getOrNull() else null
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    // 等级阈值完全本地化；rank/verify 变更后仍读取一次云端以刷新关键词和屏蔽用户列表。
    val refreshed = if (saved.keys.any { it != LiveShieldRule.LEVEL }) read().getOrNull() else null
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    // 等级阈值完全本地化；rank/verify 变更后仍读取一次云端以刷新关键词和屏蔽用户列表。
    val refreshed = if (saved.keys.any { it != LiveShieldRule.LEVEL }) read().getOrNull() else null
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    return LiveShieldRuleUpdate(saved, firstFailure, refreshed)
}
