package com.android.purebilibili.feature.video.danmaku

import android.content.Context
import kotlinx.coroutines.CoroutineScope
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
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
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

data class DanmakuSessionIdentity(
    val cid: Long,
    val playbackInstanceId: Int
)

/** Single construction and ownership point for playback-identity scoped sessions. */
object DanmakuSessionFactory {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    private data class Entry(
        val manager: DanmakuManager,
        var owners: Int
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
    private const val IDLE_RETENTION_MS = 15_000L
    private const val MAX_IDLE_SESSIONS = 2
    private val retentionScope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    private data class Entry(
        val manager: DanmakuManager,
        var owners: Int,
        var releaseJob: Job? = null,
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
    )

    private val sessions = LinkedHashMap<Any, Entry>()

    @Synchronized
    fun acquire(
        context: Context,
        scope: CoroutineScope,
        playbackIdentity: Any
    ): DanmakuManager {
        sessions[playbackIdentity]?.let { entry ->
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            entry.releaseJob?.cancel()
            entry.releaseJob = null
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            entry.releaseJob?.cancel()
            entry.releaseJob = null
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            entry.releaseJob?.cancel()
            entry.releaseJob = null
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            entry.releaseJob?.cancel()
            entry.releaseJob = null
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            entry.releaseJob?.cancel()
            entry.releaseJob = null
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            entry.releaseJob?.cancel()
            entry.releaseJob = null
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            entry.owners++
            return entry.manager
        }
        return DanmakuManager.createSession(context, scope).also { manager ->
            manager.bindSessionIdentity(
                DanmakuSessionIdentity(
                    cid = 0L,
                    playbackInstanceId = playbackIdentity.hashCode()
                )
            )
            sessions[playbackIdentity] = Entry(manager, owners = 1)
        }
    }

    @Synchronized
    fun release(playbackIdentity: Any, manager: DanmakuManager) {
        val entry = sessions[playbackIdentity] ?: return
        if (entry.manager !== manager) return
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        entry.owners--
        if (entry.owners <= 0) {
            sessions.remove(playbackIdentity)
            entry.manager.release()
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
        if (entry.owners <= 0) return
        entry.owners--
        if (entry.owners <= 0) {
            entry.releaseJob?.cancel()
            sessions.remove(playbackIdentity)
            sessions[playbackIdentity] = entry
            entry.releaseJob = retentionScope.launch {
                delay(IDLE_RETENTION_MS)
                releaseIdleSession(playbackIdentity, entry)
            }
            trimExcessIdleSessionsLocked()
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

    @Synchronized
    fun trimCachesForBackground(releaseParsedData: Boolean = false) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        sessions.values.forEach { it.manager.trimCachesForBackground(releaseParsedData = releaseParsedData) }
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
        val idleManagers = mutableListOf<DanmakuManager>()
        val iterator = sessions.entries.iterator()
        while (iterator.hasNext()) {
            val entry = iterator.next().value
            if (entry.owners <= 0) {
                entry.releaseJob?.cancel()
                entry.releaseJob = null
                iterator.remove()
                idleManagers.add(entry.manager)
            }
        }
        idleManagers.forEach { manager -> retentionScope.launch { manager.release() } }
        sessions.values.forEach { it.manager.trimCachesForBackground(releaseParsedData = releaseParsedData) }
    }

    private fun releaseIdleSession(playbackIdentity: Any, entry: Entry) {
        val manager = synchronized(this) {
            val current = sessions[playbackIdentity]
            if (current === entry && entry.owners <= 0) {
                sessions.remove(playbackIdentity)
                entry.releaseJob = null
                entry.manager
            } else {
                null
            }
        }
        manager?.release()
    }

    private fun trimExcessIdleSessionsLocked() {
        val idleEntries = sessions.entries.filter { it.value.owners <= 0 }
        if (idleEntries.size <= MAX_IDLE_SESSIONS) return
        idleEntries.dropLast(MAX_IDLE_SESSIONS).forEach { (identity, entry) ->
            entry.releaseJob?.cancel()
            entry.releaseJob = null
            if (sessions[identity] === entry) sessions.remove(identity)
            retentionScope.launch { entry.manager.release() }
        }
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
}
