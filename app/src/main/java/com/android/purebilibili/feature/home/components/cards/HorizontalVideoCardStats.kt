package com.android.purebilibili.feature.home.components.cards

import com.android.purebilibili.core.ui.AppContentColors

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.PlayCircleOutline
import androidx.compose.material.icons.outlined.Subtitles
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.platform.LocalFontFamilyResolver
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.TextMeasurer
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.android.purebilibili.core.ui.components.AppIcon
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.ui.feedContentTypography

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
// 共享空格布局缓存，测量参数仍取卡片所在的字体、密度和书写方向。
internal val LocalVideoStatTextMeasurer = compositionLocalOf<TextMeasurer?> { null }

>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
// 共享空格布局缓存，测量参数仍取卡片所在的字体、密度和书写方向。
internal val LocalVideoStatTextMeasurer = compositionLocalOf<TextMeasurer?> { null }

>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
// 共享空格布局缓存，测量参数仍取卡片所在的字体、密度和书写方向。
internal val LocalVideoStatTextMeasurer = compositionLocalOf<TextMeasurer?> { null }

>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
// 共享空格布局缓存，测量参数仍取卡片所在的字体、密度和书写方向。
internal val LocalVideoStatTextMeasurer = compositionLocalOf<TextMeasurer?> { null }

>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
// 共享空格布局缓存，测量参数仍取卡片所在的字体、密度和书写方向。
internal val LocalVideoStatTextMeasurer = compositionLocalOf<TextMeasurer?> { null }

>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
// 共享空格布局缓存，测量参数仍取卡片所在的字体、密度和书写方向。
internal val LocalVideoStatTextMeasurer = compositionLocalOf<TextMeasurer?> { null }

>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
/**
 * Shared statistics row for every horizontal video card.
 *
 * FlowRow lets the second metric move to the next line when the information column is narrow;
 * a plain Row would clip the trailing number or force the owner name out of the card.
 */
@Composable
@OptIn(ExperimentalLayoutApi::class)
internal fun HorizontalVideoStatRow(
    playText: String,
    danmakuText: String,
    playIcon: ImageVector = Icons.Outlined.PlayCircleOutline,
    danmakuIcon: ImageVector = Icons.Outlined.Subtitles,
    modifier: Modifier = Modifier,
    contentColor: Color = AppContentColors.secondaryText(),
    textStyle: TextStyle = feedContentTypography().statistic,
    singleLine: Boolean = false,
) {
    if (com.android.purebilibili.core.ui.LocalAppThemeConfig.current.focusViewingHideStatsEnabled) return
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val textMeasurer = rememberTextMeasurer(cacheSize = 1)
    val spacing = with(LocalDensity.current) {
        textMeasurer.measure(" ", style = textStyle, maxLines = 1).size.width.toDp()
    }
    if (singleLine) {
        Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(spacing)) {
            if (playText.isNotBlank()) {
                HorizontalVideoStatItem(playIcon, playText, Modifier.weight(1f, fill = false), contentColor, textStyle, constrainText = true)
            }
            if (danmakuText.isNotBlank()) {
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
    val hasPlay = playText.isNotBlank()
    val hasDanmaku = danmakuText.isNotBlank()
    val spacing = if (hasPlay && hasDanmaku) {
        val measurer = LocalVideoStatTextMeasurer.current ?: rememberTextMeasurer(cacheSize = 1)
        val density = LocalDensity.current
        val width = measurer.measure(
            text = " ",
            style = textStyle,
            maxLines = 1,
            density = density,
            layoutDirection = LocalLayoutDirection.current,
            fontFamilyResolver = LocalFontFamilyResolver.current,
        ).size.width
        with(density) { width.toDp() }
    } else {
        0.dp
    }
    if (singleLine) {
        Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(spacing)) {
            if (hasPlay) {
                HorizontalVideoStatItem(playIcon, playText, Modifier.weight(1f, fill = false), contentColor, textStyle, constrainText = true)
            }
            if (hasDanmaku) {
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
                HorizontalVideoStatItem(danmakuIcon, danmakuText, Modifier.weight(1f, fill = false), contentColor, textStyle, constrainText = true)
            }
        }
        return
    }
    FlowRow(
        modifier = modifier,
        itemVerticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(spacing),
        verticalArrangement = Arrangement.spacedBy(HORIZONTAL_VIDEO_STAT_WRAP_SPACING_DP.dp),
    ) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        if (playText.isNotBlank()) {
=======
        if (hasPlay) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        if (hasPlay) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        if (hasPlay) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        if (hasPlay) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        if (hasPlay) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        if (hasPlay) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            HorizontalVideoStatItem(
                icon = playIcon,
                text = playText,
                contentColor = contentColor,
                textStyle = textStyle,
            )
        }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        if (danmakuText.isNotBlank()) {
=======
        if (hasDanmaku) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        if (hasDanmaku) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        if (hasDanmaku) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        if (hasDanmaku) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        if (hasDanmaku) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        if (hasDanmaku) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            HorizontalVideoStatItem(
                icon = danmakuIcon,
                text = danmakuText,
                contentColor = contentColor,
                textStyle = textStyle,
            )
        }
    }
}

@Composable
internal fun HorizontalVideoStatItem(
    icon: ImageVector,
    text: String,
    modifier: Modifier = Modifier,
    contentColor: Color = AppContentColors.secondaryText(),
    textStyle: TextStyle = feedContentTypography().statistic,
    constrainText: Boolean = false,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(HORIZONTAL_VIDEO_STAT_ICON_TEXT_GAP_DP.dp),
    ) {
        AppIcon(
            imageVector = icon,
            contentDescription = null,
            tint = contentColor,
            modifier = Modifier.size(HORIZONTAL_VIDEO_STAT_ICON_SIZE_DP.dp),
        )
        AppText(
            text = text,
            modifier = if (constrainText) Modifier.weight(1f, fill = false) else Modifier,
            style = textStyle,
            color = contentColor,
            maxLines = 1,
            softWrap = false,
            overflow = if (constrainText) TextOverflow.Ellipsis else TextOverflow.Clip,
        )
    }
}
