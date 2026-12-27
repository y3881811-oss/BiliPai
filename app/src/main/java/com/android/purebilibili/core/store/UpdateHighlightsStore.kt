package com.android.purebilibili.core.store

import android.content.Context
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.feature.web.ANNUAL_REPORT_INVITE
import com.android.purebilibili.feature.web.annualReportAvailable
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.feature.web.ANNUAL_REPORT_INVITE
import com.android.purebilibili.feature.web.annualReportAvailable
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.feature.web.ANNUAL_REPORT_INVITE
import com.android.purebilibili.feature.web.annualReportAvailable
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.feature.web.ANNUAL_REPORT_INVITE
import com.android.purebilibili.feature.web.annualReportAvailable
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.feature.web.ANNUAL_REPORT_INVITE
import com.android.purebilibili.feature.web.annualReportAvailable
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.feature.web.ANNUAL_REPORT_INVITE
import com.android.purebilibili.feature.web.annualReportAvailable
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import com.android.purebilibili.feature.settings.highlights.UpdateHighlightHistory
import com.android.purebilibili.feature.settings.highlights.prepareUpdateHighlights
import kotlinx.coroutines.flow.map

/** Installation-local history: exclude these keys from settings export/import. */
internal object UpdateHighlightsStore {
    private val version = intPreferencesKey("update_highlights_last_version")
    private val pending = stringSetPreferencesKey("update_highlights_pending_ids")
    private val handled = stringSetPreferencesKey("update_highlights_handled_ids")

    fun history(context: Context) = context.settingsDataStore.data.map { preferences ->
        UpdateHighlightHistory(preferences[version] ?: 0, preferences[pending].orEmpty(), preferences[handled].orEmpty())
    }

    suspend fun prepare(context: Context, currentVersion: Int, existingInstall: Boolean) {
        context.settingsDataStore.edit { preferences ->
            val old = UpdateHighlightHistory(preferences[version] ?: 0, preferences[pending].orEmpty(), preferences[handled].orEmpty())
            val next = prepareUpdateHighlights(old, currentVersion, existingInstall)
            preferences[version] = next.lastVersionCode
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            preferences[pending] = next.pendingIds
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
            val invite = existingInstall && currentVersion > old.lastVersionCode &&
                annualReportAvailable() && ANNUAL_REPORT_INVITE !in next.handledIds
            preferences[pending] = when {
                invite -> next.pendingIds + ANNUAL_REPORT_INVITE
                !annualReportAvailable() -> next.pendingIds - ANNUAL_REPORT_INVITE
                else -> next.pendingIds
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
            preferences[handled] = next.handledIds
        }
    }

    suspend fun markPresented(context: Context, ids: Set<String>) {
        context.settingsDataStore.edit { preferences ->
            preferences[handled] = preferences[handled].orEmpty() + ids
            preferences[pending] = preferences[pending].orEmpty() - ids
        }
    }
}
