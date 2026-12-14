package com.android.purebilibili.feature.settings.webdav

internal const val WEBDAV_AUTO_BACKUP_INTERVAL_HOURS = 24L
internal const val WEBDAV_AUTO_BACKUP_FLEX_HOURS = 2L

<<<<<<< HEAD
<<<<<<< HEAD
internal fun shouldScheduleWebDavAutoBackup(config: WebDavBackupConfig): Boolean {
    return config.enabled &&
        normalizeWebDavBaseUrl(config.baseUrl).isNotBlank() &&
        config.username.trim().isNotBlank() &&
        config.password.isNotBlank()
}
=======
=======
>>>>>>> 5accaa04c995f4793b83f28375225fc3a7d4dc94
internal fun WebDavBackupConfig.isComplete(): Boolean =
    validWebDavBaseUrl(baseUrl) && username.isNotBlank() && password.isNotBlank()

internal fun shouldScheduleWebDavAutoBackup(config: WebDavBackupConfig): Boolean =
    config.enabled && config.isComplete()
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
>>>>>>> 5accaa04c995f4793b83f28375225fc3a7d4dc94
