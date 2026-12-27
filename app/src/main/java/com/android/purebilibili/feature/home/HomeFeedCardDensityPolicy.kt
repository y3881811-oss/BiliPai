package com.android.purebilibili.feature.home

import com.android.purebilibili.core.store.HomeFeedCardStyle
import com.android.purebilibili.core.util.WindowWidthSizeClass

/** Information-density decisions kept separate from the selected visual card style. */
internal data class HomeFeedCardDensityPolicy(
    val compactMetadata: Boolean,
    val titleMinLines: Int,
    val titleMaxLines: Int,
    val compactStatsOnCover: Boolean,
)

internal fun resolveHomeFeedCardDensityPolicy(
    style: HomeFeedCardStyle,
    gridColumns: Int,
    widthSizeClass: WindowWidthSizeClass,
): HomeFeedCardDensityPolicy {
    val denseLargeGrid = widthSizeClass >= WindowWidthSizeClass.Expanded && gridColumns >= 6
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val styleUsesCompactMetadata = style != HomeFeedCardStyle.CURRENT
=======
    val styleUsesCompactMetadata = style == HomeFeedCardStyle.OFFICIAL
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val styleUsesCompactMetadata = style == HomeFeedCardStyle.OFFICIAL
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val styleUsesCompactMetadata = style == HomeFeedCardStyle.OFFICIAL
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val styleUsesCompactMetadata = style == HomeFeedCardStyle.OFFICIAL
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val styleUsesCompactMetadata = style == HomeFeedCardStyle.OFFICIAL
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val styleUsesCompactMetadata = style == HomeFeedCardStyle.OFFICIAL
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    return HomeFeedCardDensityPolicy(
        compactMetadata = styleUsesCompactMetadata || denseLargeGrid,
        // Do not reserve a blank second line for short titles on dense tablet grids.
        titleMinLines = if (denseLargeGrid) 1 else 2,
        titleMaxLines = 2,
        // Counts remain available on the cover while the redundant metadata row is removed.
        compactStatsOnCover = denseLargeGrid,
    )
}
