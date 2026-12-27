package com.android.purebilibili.feature.plugin

import android.content.Context
import com.android.purebilibili.core.plugin.BuiltinPluginIds
import com.android.purebilibili.core.plugin.PluginStore
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.data.repository.SponsorBlockRepository
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.data.repository.SponsorBlockRepository
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.data.repository.SponsorBlockRepository
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.data.repository.SponsorBlockRepository
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.data.repository.SponsorBlockRepository
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.data.repository.SponsorBlockRepository
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

private val SponsorBlockConfigJson = Json { ignoreUnknownKeys = true }
private val SponsorBlockConfigMutex = Mutex()

internal fun sponsorBlockPlaybackConfigFlow(context: Context): Flow<SponsorBlockConfig?> =
    PluginStore.isEnabledFlow(context, BuiltinPluginIds.SPONSOR_BLOCK)
        .combine(PluginStore.getConfigJsonFlow(context, BuiltinPluginIds.SPONSOR_BLOCK)) { enabled, raw ->
            if (!enabled) null else {
                val config = raw?.let { SponsorBlockConfigJson.decodeFromString<SponsorBlockConfig>(it) }
                    ?: SponsorBlockConfig.default()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                config.normalized(generateUserId = false)
=======
                config.normalized(generateUserId = false).also {
                    SponsorBlockRepository.syncFallbackServers(it.fallbackServerBaseUrls)
                }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                config.normalized(generateUserId = false).also {
                    SponsorBlockRepository.syncFallbackServers(it.fallbackServerBaseUrls)
                }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                config.normalized(generateUserId = false).also {
                    SponsorBlockRepository.syncFallbackServers(it.fallbackServerBaseUrls)
                }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                config.normalized(generateUserId = false).also {
                    SponsorBlockRepository.syncFallbackServers(it.fallbackServerBaseUrls)
                }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                config.normalized(generateUserId = false).also {
                    SponsorBlockRepository.syncFallbackServers(it.fallbackServerBaseUrls)
                }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                config.normalized(generateUserId = false).also {
                    SponsorBlockRepository.syncFallbackServers(it.fallbackServerBaseUrls)
                }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            }
        }.distinctUntilChanged()

/** Serialize the full read/migrate/write cycle so every consumer shares one persisted identity. */
internal suspend fun loadSponsorBlockConfig(
    context: Context,
    current: SponsorBlockConfig? = null,
): SponsorBlockConfig = SponsorBlockConfigMutex.withLock {
    val raw = PluginStore.getConfigJson(context, BuiltinPluginIds.SPONSOR_BLOCK)
    val decoded = raw?.let { SponsorBlockConfigJson.decodeFromString<SponsorBlockConfig>(it) }
    val loaded = decoded ?: current ?: SponsorBlockConfig.default()
    val normalized = loaded.copy(
        userId = loaded.userId.ifBlank { current?.userId.orEmpty() },
    ).normalized()
    if (decoded == null || decoded.userId.isBlank()) {
        PluginStore.setConfigJson(
            context,
            BuiltinPluginIds.SPONSOR_BLOCK,
            SponsorBlockConfigJson.encodeToString(normalized),
        )
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    SponsorBlockRepository.syncFallbackServers(normalized.fallbackServerBaseUrls)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    SponsorBlockRepository.syncFallbackServers(normalized.fallbackServerBaseUrls)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    SponsorBlockRepository.syncFallbackServers(normalized.fallbackServerBaseUrls)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    SponsorBlockRepository.syncFallbackServers(normalized.fallbackServerBaseUrls)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    SponsorBlockRepository.syncFallbackServers(normalized.fallbackServerBaseUrls)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    SponsorBlockRepository.syncFallbackServers(normalized.fallbackServerBaseUrls)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    normalized
}

internal data class SponsorBlockFeedBadgeConfig(
    val enabled: Boolean,
    val dataSourceMode: SponsorBlockDataSourceMode,
    val serverBaseUrl: String,
)

internal fun sponsorBlockFeedBadgeConfigFlow(context: Context): Flow<SponsorBlockFeedBadgeConfig> =
    PluginStore.getConfigJsonFlow(context, BuiltinPluginIds.SPONSOR_BLOCK).map { raw ->
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val config = raw?.let { SponsorBlockConfigJson.decodeFromString<SponsorBlockConfig>(it) }
            ?: SponsorBlockConfig()
        SponsorBlockFeedBadgeConfig(
            enabled = config.feedBadgeEnabled,
            dataSourceMode = config.dataSourceMode,
            serverBaseUrl = resolveSponsorBlockServerUrl(config.serverBaseUrl),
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
        val config = (raw?.let { SponsorBlockConfigJson.decodeFromString<SponsorBlockConfig>(it) }
            ?: SponsorBlockConfig()).normalized(generateUserId = false)
        SponsorBlockRepository.syncFallbackServers(config.fallbackServerBaseUrls)
        SponsorBlockFeedBadgeConfig(
            enabled = config.feedBadgeEnabled,
            dataSourceMode = config.dataSourceMode,
            serverBaseUrl = config.serverBaseUrl,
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
    }.distinctUntilChanged()
