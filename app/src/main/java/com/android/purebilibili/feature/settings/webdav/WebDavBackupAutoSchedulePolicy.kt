package com.android.purebilibili.feature.settings.webdav

internal const val WEBDAV_AUTO_BACKUP_INTERVAL_HOURS = 24L
internal const val WEBDAV_AUTO_BACKUP_FLEX_HOURS = 2L

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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
internal fun WebDavBackupConfig.isComplete(): Boolean =
    validWebDavBaseUrl(baseUrl) && username.isNotBlank() && password.isNotBlank()

internal fun shouldScheduleWebDavAutoBackup(config: WebDavBackupConfig): Boolean =
    config.enabled && config.isComplete()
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
