package com.android.purebilibili.core.plugin

/**
 * 内置插件首次安装时的默认启用策略。
 *
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
 * 投屏与签名 CDN 智能选线默认可用，已保存的启用状态优先。
=======
 * 投屏、签名 CDN 智能选线与设置助手入口默认可用，已保存的启用状态优先。
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
 * 投屏、签名 CDN 智能选线与设置助手入口默认可用，已保存的启用状态优先。
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
 * 投屏、签名 CDN 智能选线与设置助手入口默认可用，已保存的启用状态优先。
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
 * 投屏、签名 CDN 智能选线与设置助手入口默认可用，已保存的启用状态优先。
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
 */
internal fun resolvePluginDefaultEnabled(pluginId: String): Boolean {
    return pluginId in BUILTIN_DEFAULT_ENABLED_PLUGIN_IDS
}

private val BUILTIN_DEFAULT_ENABLED_PLUGIN_IDS = setOf(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    BuiltinPluginIds.SETTINGS_ASSISTANT,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    BuiltinPluginIds.SETTINGS_ASSISTANT,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    BuiltinPluginIds.SETTINGS_ASSISTANT,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    BuiltinPluginIds.SETTINGS_ASSISTANT,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    BuiltinPluginIds.DLNA_CAST,
    BuiltinPluginIds.GOOGLE_CAST,
    BuiltinPluginIds.PLAYBACK_CDN,
)
