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
=======
    @Synchronized
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    @Synchronized
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
    fun init(context: Context) {
        if (initialized) return
        val loaded = load(context.applicationContext)
        cached = loaded
        mutableSettings.value = loaded
        initialized = true
    }

<<<<<<< HEAD
<<<<<<< HEAD
    fun getSync(): GithubMirrorSettings = cached
=======
=======
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
    /** 网络工作线程首个请求可能早于后台预热，必须先恢复配置再选路。UI 订阅 settings。 */
    fun getSync(): GithubMirrorSettings {
        if (!initialized) com.android.purebilibili.core.network.NetworkModule.appContext?.let(::init)
        return cached
    }
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c

    fun getSync(context: Context): GithubMirrorSettings {
        if (!initialized) {
            init(context)
        }
        return cached
    }

<<<<<<< HEAD
<<<<<<< HEAD
=======
    @Synchronized
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    @Synchronized
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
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
=======
        initialized = true
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        initialized = true
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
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
