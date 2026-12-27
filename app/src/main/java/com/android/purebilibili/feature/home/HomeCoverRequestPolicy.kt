package com.android.purebilibili.feature.home

import com.android.purebilibili.core.util.FormatUtils
import com.android.purebilibili.data.model.response.VideoItem
import com.android.purebilibili.feature.home.components.cards.resolveVideoCardCoverCacheKey
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import kotlin.math.ceil
import kotlin.math.roundToInt

internal data class HomeCoverRequestSpec(
    val widthPx: Int,
    val heightPx: Int,
) {
    val cacheKeySuffix: String = "source_${widthPx}x$heightPx"

    // Keep the source image proportional. The card owns fitting or cropping to its frame.
    fun resolveUrl(url: String?): String = FormatUtils.buildSizedImageUrl(url, width = widthPx)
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
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.roundToInt

internal fun isOfficialFourByThreeCoverRatio(coverAspectRatio: Float): Boolean =
    abs(coverAspectRatio - HOME_FEED_OFFICIAL_COVER_ASPECT_RATIO) < 0.01f

/** 4:3 档位优先使用官方 pic_4_3 / cover43 封面，无专用封面或宽屏档位回退原 pic。 */
internal fun VideoItem.resolvePreferredCoverUrl(preferOfficial43: Boolean): String =
    if (preferOfficial43 && pic43.isNotBlank()) pic43 else pic

internal data class HomeCoverRequestSpec(
    val widthPx: Int,
    val heightPx: Int,
    val preferOfficial43Cover: Boolean = false,
<<<<<<< HEAD
<<<<<<< HEAD
) {
    val cacheKeySuffix: String = "source_${widthPx}x$heightPx"

    // 让 CDN 按卡片框比例裁切（_1c）。
    fun resolveUrl(url: String?): String =
        FormatUtils.buildSizedImageUrl(url, width = widthPx, height = heightPx, crop = true)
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
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val crop: Boolean = true,
) {
    val cacheKeySuffix: String = if (crop) "source_${widthPx}x$heightPx" else "source_full_${widthPx}x$heightPx"

    // 完整显示档不让 CDN 居中裁切（crop = false），其他档位按卡片框比例裁切（_1c）。
    fun resolveUrl(url: String?): String =
        FormatUtils.buildSizedImageUrl(url, width = widthPx, height = heightPx, crop = crop)
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
}

/** Shared identity for the visible cover and its ahead-of-scroll preload. */
internal data class HomeCoverImageSource(val url: String, val cacheKey: String)

internal fun resolveHomeCoverImageSource(
    video: VideoItem,
    useLowQualityCover: Boolean,
    requestSpec: HomeCoverRequestSpec? = null,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
): HomeCoverImageSource = HomeCoverImageSource(
    url = requestSpec?.resolveUrl(video.pic)
        ?: FormatUtils.resolveVideoCoverUrl(video.pic, useLowQuality = useLowQualityCover),
    cacheKey = resolveVideoCardCoverCacheKey(video, useLowQualityCover, requestSpec),
)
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
    coverAspectRatio: Float? = null,
): HomeCoverImageSource {
    val preferOfficial43 = requestSpec?.preferOfficial43Cover
        ?: (coverAspectRatio != null && isOfficialFourByThreeCoverRatio(coverAspectRatio))
    val rawCoverUrl = video.resolvePreferredCoverUrl(preferOfficial43)
    return HomeCoverImageSource(
        url = requestSpec?.resolveUrl(rawCoverUrl)
            ?: FormatUtils.resolveVideoCoverUrl(rawCoverUrl, useLowQuality = useLowQualityCover),
        cacheKey = resolveVideoCardCoverCacheKey(
            video = video,
            useLowQualityCover = useLowQualityCover,
            requestSpec = requestSpec,
            rawCoverUrl = rawCoverUrl,
        ),
    )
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

internal fun resolveHomeCoverRequestSpec(
    cardWidthDp: Float,
    density: Float,
    useLowQualityCover: Boolean,
    coverAspectRatio: Float,
): HomeCoverRequestSpec {
    val widthPx = if (useLowQualityCover) {
        240
    } else {
        val sampledWidthPx = ceil(cardWidthDp.coerceAtLeast(0f) * density.coerceAtLeast(0f)).toInt()
        // Small buckets preserve cache reuse across nearby viewport widths.
        (((sampledWidthPx + 31) / 32) * 32).coerceIn(64, 1280)
    }
    return HomeCoverRequestSpec(
        widthPx = widthPx,
        heightPx = (widthPx / coverAspectRatio).roundToInt(),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        preferOfficial43Cover = isOfficialFourByThreeCoverRatio(coverAspectRatio),
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        preferOfficial43Cover = isOfficialFourByThreeCoverRatio(coverAspectRatio),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        preferOfficial43Cover = isOfficialFourByThreeCoverRatio(coverAspectRatio),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        preferOfficial43Cover = isOfficialFourByThreeCoverRatio(coverAspectRatio),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        preferOfficial43Cover = isOfficialFourByThreeCoverRatio(coverAspectRatio),
        crop = coverAspectRatio != HOME_FEED_FULL_COVER_ASPECT_RATIO,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        preferOfficial43Cover = isOfficialFourByThreeCoverRatio(coverAspectRatio),
        crop = coverAspectRatio != HOME_FEED_FULL_COVER_ASPECT_RATIO,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    )
}
