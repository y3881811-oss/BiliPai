package com.android.purebilibili.feature.home.components

import com.android.purebilibili.core.ui.components.PageAwareAsyncImage
import androidx.compose.ui.res.stringResource
import com.android.purebilibili.R
import com.android.purebilibili.core.ui.AppContentColors

import coil3.request.crossfade

import com.android.purebilibili.core.ui.AppSpacingTokens

import com.android.purebilibili.core.ui.OpticalContrastPalette

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import com.android.purebilibili.core.ui.components.AppIcon
import com.android.purebilibili.core.ui.components.AppPressShiftContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import com.android.purebilibili.core.ui.components.AppText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.request.ImageRequest
import com.android.purebilibili.core.util.FormatUtils
import com.android.purebilibili.feature.home.UserState

@Composable
internal fun HomeTopAvatarContent(
    user: UserState,
    shape: Shape,
    fallbackBackgroundColor: Color,
    modifier: Modifier = Modifier
) {
    val displayFace = user.face
    if (user.isLogin && displayFace.isNotEmpty()) {
        val imageFallbackColor = fallbackBackgroundColor.takeIf { it.alpha > 0.01f }
            ?: MaterialTheme.colorScheme.surfaceVariant
        val avatarContext = LocalContext.current
        val avatarRequest = remember(avatarContext, displayFace) {
            ImageRequest.Builder(avatarContext)
                .data(FormatUtils.fixImageUrl(displayFace))
                .size(128, 128)
                // 共享元素回收时首帧必须直接绘制缓存头像，淡入会露出黑色底。
                .crossfade(false)
                .build()
        }
        androidx.compose.foundation.layout.Box(
            modifier = modifier
                .fillMaxSize()
                .clip(shape)
                .background(imageFallbackColor),
        ) {
            PageAwareAsyncImage(
                model = avatarRequest,
                contentDescription = stringResource(R.string.home_user_avatar),
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
            )
        }
    } else {
        androidx.compose.foundation.layout.Box(
            modifier = modifier
                .fillMaxSize()
                .clip(shape)
                .background(fallbackBackgroundColor),
            contentAlignment = Alignment.Center
        ) {
            AppIcon(
                imageVector = Icons.Filled.Person,
                contentDescription = stringResource(
                    if (user.isLogin) R.string.home_user_avatar else R.string.home_not_logged_in_tap
                ),
                tint = AppContentColors.accent(),
                modifier = Modifier.fillMaxSize(0.6f),
            )
        }
    }
}

@Composable
internal fun HomeTopSearchPillContent(
    searchIcon: ImageVector,
    contentColor: Color,
    modifier: Modifier = Modifier,
    pressed: Boolean = false,
    searchIconOpticalScale: Float = 1f,
) {
    AppPressShiftContent(
        pressed = pressed,
        modifier = modifier,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppIcon(
                imageVector = searchIcon,
                contentDescription = stringResource(R.string.common_search),
                tint = contentColor,
                modifier = Modifier
                    .size(AppSpacingTokens.Large + AppSpacingTokens.Micro)
                    .graphicsLayer {
                        scaleX = searchIconOpticalScale
                        scaleY = searchIconOpticalScale
                    }
            )
        }
    }
}

@Composable
internal fun HomeTopUnreadBadge(
    text: String,
    layout: HomeTopRightUnreadBadgeLayout,
    borderColor: Color,
    modifier: Modifier = Modifier
) {
    androidx.compose.foundation.layout.Box(
        modifier = modifier
            .defaultMinSize(
                minWidth = layout.minWidth,
                minHeight = layout.minHeight
            )
            .background(AppContentColors.error(), CircleShape)
            .border(width = AppSpacingTokens.Micro / 2, color = borderColor, shape = CircleShape)
            .padding(
                horizontal = layout.horizontalPadding,
                vertical = layout.verticalPadding
            ),
        contentAlignment = Alignment.Center
    ) {
        AppText(
            text = text,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            tapToCopyEnabled = false,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            tapToCopyEnabled = false,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            tapToCopyEnabled = false,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            tapToCopyEnabled = false,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            tapToCopyEnabled = false,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            tapToCopyEnabled = false,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            color = OpticalContrastPalette.Highlight,
            fontSize = MaterialTheme.typography.labelSmall.fontSize,
            lineHeight = MaterialTheme.typography.labelSmall.lineHeight,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1
        )
    }
}
