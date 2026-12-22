package com.android.purebilibili.core.plugin

/**
 * 内置插件首次安装时的默认启用策略。
 *
<<<<<<< HEAD
 * 投屏与签名 CDN 智能选线默认可用，已保存的启用状态优先。
=======
 * 投屏、签名 CDN 智能选线与设置助手入口默认可用，已保存的启用状态优先。
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
 */
internal fun resolvePluginDefaultEnabled(pluginId: String): Boolean {
    return pluginId in BUILTIN_DEFAULT_ENABLED_PLUGIN_IDS
}

private val BUILTIN_DEFAULT_ENABLED_PLUGIN_IDS = setOf(
<<<<<<< HEAD
=======
    BuiltinPluginIds.SETTINGS_ASSISTANT,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
    BuiltinPluginIds.DLNA_CAST,
    BuiltinPluginIds.GOOGLE_CAST,
    BuiltinPluginIds.PLAYBACK_CDN,
)
