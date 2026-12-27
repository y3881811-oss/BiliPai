package com.android.purebilibili.core.store

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
/** 只作用于本地直播列表展示。两个字段分别存储，关键词按字面包含匹配。 */
enum class LiveBlockField(val reason: ContentFilterReason, key: String) {
    TITLE(ContentFilterReason.LIVE_TITLE, "content.live_title_terms"),
    UP_NAME(ContentFilterReason.LIVE_UP_NAME, "content.live_up_name_terms");
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
/** 只作用于本地直播列表展示。各字段分别存储，关键词按字面包含匹配。 */
enum class LiveBlockField(val reason: ContentFilterReason, key: String) {
    TITLE(ContentFilterReason.LIVE_TITLE, "content.live_title_terms"),
    UP_NAME(ContentFilterReason.LIVE_UP_NAME, "content.live_up_name_terms"),
    AREA(ContentFilterReason.LIVE_AREA, "content.live_area_terms");
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    internal val preference = stringSetPreferencesKey(key)
}

private fun String.oneLine(): String = trim().replace('\r', ' ').replace('\n', ' ')

data class LiveBlockRules(
    val titles: Set<String> = emptySet(),
    val upNames: Set<String> = emptySet(),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val areas: Set<String> = emptySet(),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val areas: Set<String> = emptySet(),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val areas: Set<String> = emptySet(),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
) {
    fun entries(field: LiveBlockField): Set<String> = when (field) {
        LiveBlockField.TITLE -> titles
        LiveBlockField.UP_NAME -> upNames
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    }

    fun firstMatch(title: String, upName: String): Pair<LiveBlockField, String>? {
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
        LiveBlockField.AREA -> areas
    }

    fun firstMatch(title: String, upName: String, areaName: String = ""): Pair<LiveBlockField, String>? {
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        LiveBlockField.AREA -> areas
    }

    fun firstMatch(
        title: String,
        upName: String,
        areaName: String = "",
        parentAreaName: String = "",
    ): Pair<LiveBlockField, String>? {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        if (titles.isNotEmpty()) {
            val text = title.oneLine()
            titles.firstOrNull { it.isNotBlank() && text.contains(it, ignoreCase = true) }
                ?.let { return LiveBlockField.TITLE to it }
        }
        if (upNames.isNotEmpty()) {
            val name = upName.oneLine()
            upNames.firstOrNull { it.isNotBlank() && name.contains(it, ignoreCase = true) }
                ?.let { return LiveBlockField.UP_NAME to it }
        }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
        if (areas.isNotEmpty()) {
            val area = areaName.oneLine()
            areas.firstOrNull { it.isNotBlank() && area.contains(it, ignoreCase = true) }
                ?.let { return LiveBlockField.AREA to it }
        }
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        if (areas.isNotEmpty()) {
            val area = areaName.oneLine()
            val parentArea = parentAreaName.oneLine()
            areas.firstOrNull {
                it.isNotBlank() && (
                    area.contains(it, ignoreCase = true) ||
                        parentArea.contains(it, ignoreCase = true)
                    )
            }?.let { return LiveBlockField.AREA to it }
        }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        return null
    }

    companion object {
        internal fun read(prefs: Preferences) = LiveBlockRules(
            titles = prefs[LiveBlockField.TITLE.preference].orEmpty(),
            upNames = prefs[LiveBlockField.UP_NAME.preference].orEmpty(),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            areas = prefs[LiveBlockField.AREA.preference].orEmpty(),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            areas = prefs[LiveBlockField.AREA.preference].orEmpty(),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            areas = prefs[LiveBlockField.AREA.preference].orEmpty(),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        )
    }
}

/** 以最新偏好为准应用增删差量，避免管理窗口覆盖同时新增的规则。 */
internal suspend fun DataStore<Preferences>.editLiveBlocks(
    field: LiveBlockField,
    added: Set<String> = emptySet(),
    removed: Set<String> = emptySet(),
): Boolean {
    var changed = false
    edit { prefs ->
        val old = prefs[field.preference].orEmpty()
        val next = old.toMutableSet()
        val deletions = removed.map { it.oneLine() }
        next.removeAll { word -> deletions.any { it.equals(word, ignoreCase = true) } }
        for (raw in added) {
            val word = raw.oneLine()
            if (word.isNotBlank() && next.none { it.equals(word, ignoreCase = true) }) next.add(word)
        }
        changed = next != old
        if (changed) prefs[field.preference] = next
    }
    return changed
}
