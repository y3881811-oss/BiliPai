package com.android.purebilibili.core.store

import android.content.Context
import com.android.purebilibili.core.network.policy.GithubMirrorSettings
import com.android.purebilibili.core.network.policy.GithubMirrorSource
import com.android.purebilibili.core.network.policy.normalizeGithubMirrorPrefix
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Sync-readable GitHub mirror prefs for OkHttp interceptors.
 * SharedPreferences only — mirrors Settings DataStore without blocking network threads.
 */
object GithubMirrorStore {
    private const val PREFS = "github_mirror_prefs"
    private const val KEY_ENABLED = "enabled"
    private const val KEY_SOURCE = "source"
    private const val KEY_CUSTOM_PREFIX = "custom_prefix"

    @Volatile
    private var cached: GithubMirrorSettings = GithubMirrorSettings()

    @Volatile
    private var initialized: Boolean = false

    private val mutableSettings = MutableStateFlow(GithubMirrorSettings())

    val settings: StateFlow<GithubMirrorSettings> = mutableSettings.asStateFlow()

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    @Synchronized
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    @Synchronized
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    @Synchronized
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    @Synchronized
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    @Synchronized
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    @Synchronized
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    @Synchronized
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    fun init(context: Context) {
        if (initialized) return
        val loaded = load(context.applicationContext)
        cached = loaded
        mutableSettings.value = loaded
        initialized = true
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun getSync(): GithubMirrorSettings = cached
=======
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
    /** 网络工作线程首个请求可能早于后台预热，必须先恢复配置再选路。UI 订阅 settings。 */
    fun getSync(): GithubMirrorSettings {
        if (!initialized) com.android.purebilibili.core.network.NetworkModule.appContext?.let(::init)
        return cached
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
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

    fun getSync(context: Context): GithubMirrorSettings {
        if (!initialized) {
            init(context)
        }
        return cached
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    @Synchronized
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    @Synchronized
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    @Synchronized
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    @Synchronized
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    @Synchronized
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    @Synchronized
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    @Synchronized
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    fun save(context: Context, settings: GithubMirrorSettings) {
        val appContext = context.applicationContext
        val normalized = settings.copy(
            customPrefix = normalizeGithubMirrorPrefix(settings.customPrefix).orEmpty(),
        )
        appContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putBoolean(KEY_ENABLED, normalized.enabled)
            .putString(KEY_SOURCE, normalized.source.name)
            .putString(KEY_CUSTOM_PREFIX, normalized.customPrefix)
            .apply()
        cached = normalized
        mutableSettings.value = normalized
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        initialized = true
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        initialized = true
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        initialized = true
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        initialized = true
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        initialized = true
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        initialized = true
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        initialized = true
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    private fun load(context: Context): GithubMirrorSettings {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        return GithubMirrorSettings(
            enabled = prefs.getBoolean(KEY_ENABLED, false),
            source = GithubMirrorSource.fromValue(prefs.getString(KEY_SOURCE, null)),
            customPrefix = normalizeGithubMirrorPrefix(prefs.getString(KEY_CUSTOM_PREFIX, "").orEmpty()).orEmpty(),
        )
    }
}
