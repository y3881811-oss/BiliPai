package com.android.purebilibili.core.store.home

import com.android.purebilibili.core.ui.wallpaper.WallpaperTransform

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
/** URI and both device transforms are published as one persisted selection. */
=======
/** URI and device transforms for default (light) and optional dark-theme wallpapers. */
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
/** URI and device transforms for default (light) and optional dark-theme wallpapers. */
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
/** URI and device transforms for default (light) and optional dark-theme wallpapers. */
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
data class HomeWallpaperSelection(
    val uri: String = "",
    val mobileTransform: WallpaperTransform = WallpaperTransform(),
    val tabletTransform: WallpaperTransform = WallpaperTransform(),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
)
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val darkUri: String = "",
    val darkMobileTransform: WallpaperTransform = WallpaperTransform(),
    val darkTabletTransform: WallpaperTransform = WallpaperTransform(),
) {
    val hasDarkWallpaper: Boolean
        get() = darkUri.isNotBlank()

    fun activeUri(isDarkTheme: Boolean): String =
        if (isDarkTheme && darkUri.isNotBlank()) darkUri else uri

    fun activeTransform(isDarkTheme: Boolean, isTablet: Boolean): WallpaperTransform =
        if (isDarkTheme && darkUri.isNotBlank()) {
            if (isTablet) darkTabletTransform else darkMobileTransform
        } else {
            if (isTablet) tabletTransform else mobileTransform
        }

    fun resolveForTheme(isDarkTheme: Boolean): HomeWallpaperSelection =
        if (isDarkTheme && darkUri.isNotBlank()) {
            copy(
                uri = darkUri,
                mobileTransform = darkMobileTransform,
                tabletTransform = darkTabletTransform,
            )
        } else {
            this
        }
}
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
