package com.android.purebilibili.feature.profile

import com.android.purebilibili.data.model.response.SplashItem

internal const val ALPINE_PAGE_WALLPAPER_URI = "file:///android_asset/wallpapers/alpine_daylight.jpg"

enum class WallpaperPickerTarget {
    SPLASH,
    HOME,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    HOME_DARK,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    HOME_DARK,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    HOME_DARK,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    SUBSCRIPTION_ARTICLE
}

internal fun normalizeSplashWallpaperUrl(url: String?): String {
    if (url.isNullOrBlank()) return ""
    var normalized = url.trim()
    if (normalized.startsWith("//")) {
        normalized = "https:$normalized"
    } else if (normalized.startsWith("http://")) {
        normalized = normalized.replaceFirst("http://", "https://")
    }
    return normalized
}

internal fun isUserSelectedSplashWallpaperUri(uri: String?): Boolean {
    if (uri.isNullOrBlank()) return false
    val normalized = uri.trim()
    return normalized.startsWith("content://") ||
        (normalized.startsWith("file://") && !normalized.startsWith("file:///android_asset/"))
}

internal fun resolveVisibleSplashWallpaperPool(items: List<SplashItem>): List<String> {
    return items
        .asSequence()
        .map { item ->
            val raw = item.thumb.ifEmpty { item.image }
            normalizeSplashWallpaperUrl(raw)
        }
        .filter { it.isNotEmpty() }
        .distinct()
        .toList()
}
