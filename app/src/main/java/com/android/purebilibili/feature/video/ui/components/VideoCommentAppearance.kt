package com.android.purebilibili.feature.video.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.TextUnit
import com.android.purebilibili.core.theme.ACCESSIBLE_UI_MIN_CONTRAST
import com.android.purebilibili.core.theme.resolveAccessibleContainerColors

internal enum class VideoCommentTextRole { AUTHOR, METADATA, BODY, ACTION, ACTION_COUNT, SUB_REPLY }

internal fun resolveVideoCommentFontSize(typography: Typography, role: VideoCommentTextRole): TextUnit =
    when (role) {
        VideoCommentTextRole.AUTHOR -> typography.bodySmall.fontSize
        // 评论正文与楼中楼都是主要阅读内容，跟随页面正文的字阶。
        VideoCommentTextRole.SUB_REPLY,
        VideoCommentTextRole.BODY -> typography.bodyMedium.fontSize
        VideoCommentTextRole.METADATA, VideoCommentTextRole.ACTION_COUNT -> typography.labelSmall.fontSize
        VideoCommentTextRole.ACTION -> typography.labelMedium.fontSize
    }

internal object VideoCommentTypographyTokens {
    val author: TextUnit
        @Composable @ReadOnlyComposable
        get() = resolveVideoCommentFontSize(MaterialTheme.typography, VideoCommentTextRole.AUTHOR)
    val metadata: TextUnit
        @Composable @ReadOnlyComposable
        get() = resolveVideoCommentFontSize(MaterialTheme.typography, VideoCommentTextRole.METADATA)
    val body: TextUnit
        @Composable @ReadOnlyComposable
        get() = resolveVideoCommentFontSize(MaterialTheme.typography, VideoCommentTextRole.BODY)
    val action: TextUnit
        @Composable @ReadOnlyComposable
        get() = resolveVideoCommentFontSize(MaterialTheme.typography, VideoCommentTextRole.ACTION)
    val actionCount: TextUnit
        @Composable @ReadOnlyComposable
        get() = resolveVideoCommentFontSize(MaterialTheme.typography, VideoCommentTextRole.ACTION_COUNT)
    val subReply: TextUnit
        @Composable @ReadOnlyComposable
        get() = resolveVideoCommentFontSize(MaterialTheme.typography, VideoCommentTextRole.SUB_REPLY)
    val metadataLineHeight: TextUnit
        @Composable @ReadOnlyComposable
        get() = MaterialTheme.typography.labelSmall.lineHeight
}

internal data class VideoCommentAppearance(
    val panelColor: Color,
    val dividerColor: Color,
    val sectionDividerColor: Color,
    val primaryTextColor: Color,
    val secondaryTextColor: Color,
    val accentColor: Color,
    val actionTint: Color,
    val sortTint: Color,
    val auxiliaryTint: Color,
    val placeholderColor: Color,
    val composerHintBackgroundColor: Color,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val subReplyPreviewBackgroundColor: Color,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    val subReplyPreviewBackgroundColor: Color,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val subReplyPreviewBackgroundColor: Color,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val subReplyPreviewBackgroundColor: Color,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val subReplyPreviewBackgroundColor: Color,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val subReplyPreviewBackgroundColor: Color,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val subReplyPreviewBackgroundColor: Color,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val toggleCheckedBackgroundColor: Color,
    val toggleCheckedContentColor: Color,
    val toggleUncheckedBackgroundColor: Color,
    val toggleUncheckedContentColor: Color
)

internal fun resolveVideoCommentAppearance(
    surfaceColor: Color,
    surfaceVariantColor: Color,
    surfaceContainerHighColor: Color,
    outlineVariantColor: Color,
    onSurfaceColor: Color,
    onSurfaceVariantColor: Color,
    primaryColor: Color,
    onPrimaryColor: Color
): VideoCommentAppearance {
    return VideoCommentAppearance(
        panelColor = surfaceColor,
        dividerColor = outlineVariantColor,
        sectionDividerColor = surfaceContainerHighColor,
        primaryTextColor = onSurfaceColor,
        secondaryTextColor = onSurfaceVariantColor,
        accentColor = primaryColor,
        actionTint = onSurfaceVariantColor,
        sortTint = primaryColor.copy(alpha = 0.86f),
        auxiliaryTint = primaryColor.copy(alpha = 0.72f),
        placeholderColor = surfaceVariantColor,
        composerHintBackgroundColor = surfaceVariantColor.copy(alpha = 0.40f),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        subReplyPreviewBackgroundColor = surfaceContainerHighColor.copy(alpha = 0.68f),
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        subReplyPreviewBackgroundColor = surfaceContainerHighColor.copy(alpha = 0.68f),
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        subReplyPreviewBackgroundColor = surfaceContainerHighColor.copy(alpha = 0.68f),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        subReplyPreviewBackgroundColor = surfaceContainerHighColor.copy(alpha = 0.68f),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        subReplyPreviewBackgroundColor = surfaceContainerHighColor.copy(alpha = 0.68f),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        subReplyPreviewBackgroundColor = surfaceContainerHighColor.copy(alpha = 0.68f),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        subReplyPreviewBackgroundColor = surfaceContainerHighColor.copy(alpha = 0.68f),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        toggleCheckedBackgroundColor = primaryColor,
        toggleCheckedContentColor = onPrimaryColor,
        toggleUncheckedBackgroundColor = surfaceVariantColor.copy(alpha = 0.50f),
        toggleUncheckedContentColor = onSurfaceVariantColor
    )
}

internal fun VideoCommentAppearance.resolveThreadConnectorColor(): Color =
    resolveAccessibleContainerColors(
        containerColor = panelColor,
        contentColor = dividerColor,
        backgroundColor = panelColor,
        fallbackContentColors = listOf(
            secondaryTextColor.copy(alpha = 0.6f),
            secondaryTextColor,
            primaryTextColor,
            Color.Black,
            Color.White,
        ),
        minimumContrast = ACCESSIBLE_UI_MIN_CONTRAST,
    ).contentColor

@Composable
internal fun rememberVideoCommentAppearance(): VideoCommentAppearance {
    val colorScheme = MaterialTheme.colorScheme
    return remember(
        colorScheme.surface,
        colorScheme.surfaceVariant,
        colorScheme.surfaceContainerHigh,
        colorScheme.outlineVariant,
        colorScheme.onSurface,
        colorScheme.onSurfaceVariant,
        colorScheme.primary,
        colorScheme.onPrimary
    ) {
        resolveVideoCommentAppearance(
            surfaceColor = colorScheme.surface,
            surfaceVariantColor = colorScheme.surfaceVariant,
            surfaceContainerHighColor = colorScheme.surfaceContainerHigh,
            outlineVariantColor = colorScheme.outlineVariant,
            onSurfaceColor = colorScheme.onSurface,
            onSurfaceVariantColor = colorScheme.onSurfaceVariant,
            primaryColor = colorScheme.primary,
            onPrimaryColor = colorScheme.onPrimary
        )
    }
}
