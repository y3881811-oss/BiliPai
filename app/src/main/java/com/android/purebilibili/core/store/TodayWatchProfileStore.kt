package com.android.purebilibili.core.store

import android.content.Context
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
import com.android.purebilibili.core.plugin.BuiltinPluginIds
import com.android.purebilibili.core.plugin.PluginManager
import com.android.purebilibili.data.repository.watchHistoryAccountScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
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
import kotlinx.serialization.Serializable
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlin.math.ln
import com.android.purebilibili.R
import com.android.purebilibili.core.util.localizedString

data class CreatorSignalSnapshot(
    val mid: Long,
    val name: String,
    val score: Double,
    val watchCount: Int
)

@Serializable
private data class TodayWatchCreatorProfile(
    val mid: Long,
    val name: String = "",
    val totalWatchSec: Long = 0L,
    val engagementEvents: Int = 0,
    val lastWatchAtSec: Long = 0L
)

@Serializable
private data class TodayWatchProfilePayload(
    val creators: List<TodayWatchCreatorProfile> = emptyList()
)

object TodayWatchProfileStore {
    private const val PREFS_NAME = "today_watch_profile"
    private const val KEY_PAYLOAD = "creator_profile_payload_v1"
    private const val MAX_CREATORS = 160

    private val lock = Any()
    private val json = Json {
        ignoreUnknownKeys = true
        encodeDefaults = true
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun recordWatchProgress(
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
    private val collection = TodayWatchCollection()

    internal suspend fun setCollectionEnabled(enabled: Boolean) = withContext(Dispatchers.IO) {
        if (enabled) watchHistoryAccountScope() // 预热观看历史用途账号的内存快照。
        synchronized(lock) { collection.setEnabled(enabled) }
    }

    internal fun currentSession(): TodayWatchSession? {
        val account = TokenManager.accountIdentity.value
        return collection.session(PluginManager.isEnabled(BuiltinPluginIds.TODAY_WATCH), account) {
            watchHistoryAccountScope().purposeMid ?: account.mid ?: 0L
        }
    }

    internal fun recordWatchProgress(
        session: TodayWatchSession,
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
        context: Context,
        mid: Long,
        creatorName: String,
        deltaWatchSec: Long,
        watchedAtSec: Long = System.currentTimeMillis() / 1000L
    ) {
        if (mid <= 0L) return
        val normalizedDelta = deltaWatchSec.coerceAtLeast(0L)
        if (normalizedDelta <= 0L) return

        synchronized(lock) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            val profiles = loadProfiles(context)
=======
            if (session != currentSession()) return
            val profiles = loadProfiles(context, session.historyMid)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            if (session != currentSession()) return
            val profiles = loadProfiles(context, session.historyMid)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            if (session != currentSession()) return
            val profiles = loadProfiles(context, session.historyMid)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            if (session != currentSession()) return
            val profiles = loadProfiles(context, session.historyMid)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            if (session != currentSession()) return
            val profiles = loadProfiles(context, session.historyMid)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            if (session != currentSession()) return
            val profiles = loadProfiles(context, session.historyMid)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                .associateBy { it.mid }
                .toMutableMap()
            val old = profiles[mid]
            val updated = TodayWatchCreatorProfile(
                mid = mid,
                name = creatorName.ifBlank { old?.name.orEmpty() },
                totalWatchSec = (old?.totalWatchSec ?: 0L) + normalizedDelta,
                engagementEvents = (old?.engagementEvents ?: 0) + 1,
                lastWatchAtSec = watchedAtSec
            )
            profiles[mid] = updated

            val trimmed = profiles.values
                .sortedWith(
                    compareByDescending<TodayWatchCreatorProfile> { it.lastWatchAtSec }
                        .thenByDescending { it.totalWatchSec }
                )
                .take(MAX_CREATORS)

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            saveProfiles(context, trimmed)
=======
            if (session == currentSession()) saveProfiles(context, session.historyMid, trimmed)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            if (session == currentSession()) saveProfiles(context, session.historyMid, trimmed)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            if (session == currentSession()) saveProfiles(context, session.historyMid, trimmed)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            if (session == currentSession()) saveProfiles(context, session.historyMid, trimmed)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            if (session == currentSession()) saveProfiles(context, session.historyMid, trimmed)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            if (session == currentSession()) saveProfiles(context, session.historyMid, trimmed)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        }
    }

    fun getCreatorSignals(
        context: Context,
        nowEpochSec: Long = System.currentTimeMillis() / 1000L,
        limit: Int = 20
    ): List<CreatorSignalSnapshot> {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val normalizedLimit = limit.coerceIn(1, 60)
        return synchronized(lock) {
            loadProfiles(context)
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
        val session = currentSession() ?: return emptyList()
        val normalizedLimit = limit.coerceIn(1, 60)
        return synchronized(lock) {
            if (session != currentSession()) return emptyList()
            loadProfiles(context, session.historyMid)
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
                .map { profile ->
                    val engagementScore =
                        ln(profile.totalWatchSec.toDouble() + 1.0) * 0.92 +
                            ln(profile.engagementEvents.toDouble() + 1.0) * 0.66
                    val recencyScore = when (val days = ((nowEpochSec - profile.lastWatchAtSec).coerceAtLeast(0L) / 86_400.0)) {
                        in 0.0..1.0 -> 1.15
                        in 1.0..3.0 -> 0.85
                        in 3.0..7.0 -> 0.55
                        in 7.0..30.0 -> 0.2
                        else -> -0.1
                    }

                    CreatorSignalSnapshot(
                        mid = profile.mid,
                        name = profile.name.ifBlank { localizedString(R.string.w17_up_mid_fmt, "UP主${profile.mid}", profile.mid) },
                        score = engagementScore + recencyScore,
                        watchCount = profile.engagementEvents.coerceAtLeast(1)
                    )
                }
                .sortedByDescending { it.score }
                .take(normalizedLimit)
        }
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    private fun loadProfiles(context: Context): List<TodayWatchCreatorProfile> {
        val raw = context
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_PAYLOAD, null)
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
    private fun loadProfiles(context: Context, historyMid: Long): List<TodayWatchCreatorProfile> {
        val raw = context
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString("$KEY_PAYLOAD:$historyMid", null)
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
            .orEmpty()
        if (raw.isBlank()) return emptyList()
        return runCatching {
            json.decodeFromString<TodayWatchProfilePayload>(raw).creators
        }.getOrElse {
            emptyList()
        }
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    private fun saveProfiles(context: Context, creators: List<TodayWatchCreatorProfile>) {
=======
    private fun saveProfiles(context: Context, historyMid: Long, creators: List<TodayWatchCreatorProfile>) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    private fun saveProfiles(context: Context, historyMid: Long, creators: List<TodayWatchCreatorProfile>) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    private fun saveProfiles(context: Context, historyMid: Long, creators: List<TodayWatchCreatorProfile>) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    private fun saveProfiles(context: Context, historyMid: Long, creators: List<TodayWatchCreatorProfile>) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    private fun saveProfiles(context: Context, historyMid: Long, creators: List<TodayWatchCreatorProfile>) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    private fun saveProfiles(context: Context, historyMid: Long, creators: List<TodayWatchCreatorProfile>) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val raw = json.encodeToString(TodayWatchProfilePayload(creators = creators))
        context
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            .putString(KEY_PAYLOAD, raw)
            .apply()
    }

    fun clear(context: Context) {
        synchronized(lock) {
            context
                .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .edit()
                .remove(KEY_PAYLOAD)
                .apply()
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
            .putString("$KEY_PAYLOAD:$historyMid", raw)
            .apply()
    }

    internal fun clear(context: Context, account: AccountSessionIdentity, historyMid: Long): Boolean {
        synchronized(lock) {
            if (account != TokenManager.accountIdentity.value ||
                historyMid != (watchHistoryAccountScope().purposeMid ?: account.mid ?: 0L)
            ) return false
            collection.invalidate()
            // 旧版本的共享画像没有账号归属，只允许显式清空，不自动归给当前账号。
            return context
                .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .edit()
                .remove("$KEY_PAYLOAD:$historyMid")
                .remove(KEY_PAYLOAD)
                .commit()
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
    }
}
