package com.android.purebilibili.feature.live.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.foundation.layout.offset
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.runtime.mutableIntStateOf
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
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.purebilibili.core.ui.AppSpacingTokens
import com.android.purebilibili.core.ui.components.AppIcon
import com.android.purebilibili.core.ui.components.AppSurface
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.feature.live.LiveDanmakuItem
import com.android.purebilibili.feature.live.formatLiveSuperChatCountdown
import com.android.purebilibili.feature.live.resolveLiveSuperChatColor
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.feature.live.remainingLiveSuperChatSeconds
import com.android.purebilibili.feature.live.resolveLiveSuperChatFlashEndTime
import kotlinx.coroutines.delay
=======
import com.android.purebilibili.feature.live.resolveLiveSuperChatFlashEndTime
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.feature.live.resolveLiveSuperChatFlashEndTime
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.feature.live.resolveLiveSuperChatFlashEndTime
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.feature.live.resolveLiveSuperChatFlashEndTime
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.feature.live.resolveLiveSuperChatFlashEndTime
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.feature.live.resolveLiveSuperChatFlashEndTime
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import kotlinx.coroutines.flow.SharedFlow
import com.android.purebilibili.R
import androidx.compose.ui.res.stringResource

/**
 * SC 左下角浮层与列表复用同一张留言卡片
 *
 * 仅响应实时到达的新 SC（[flashFlow]）：
 * 在画面左下角以 SC 主题色展示 用户名 + 价格 + 内容 + 实时倒计时，
 * 右上角提供独立关闭按钮。不阻塞全屏画面触控与视线，按倒计时自动消失。
 */
@Composable
fun LiveSuperChatFlashOverlay(
    flashFlow: SharedFlow<LiveDanmakuItem>,
    modifier: Modifier = Modifier,
    onUserClick: (Long) -> Unit = {},
    onReport: (LiveDanmakuItem) -> Unit = {},
    persistUntilDismiss: Boolean = false,
    maxWidthDp: Int = 360,
    onCountdownPauseChange: (LiveDanmakuItem, Boolean) -> Unit = { _, _ -> },
    opacity: Float = 1f,
    cardScale: Float = 1f,
) {
    var current by remember { mutableStateOf<LiveDanmakuItem?>(null) }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    var remainingSec by remember { mutableIntStateOf(0) }
    var flashEndTime by remember { mutableLongStateOf(0L) }
    var menuPaused by remember { mutableStateOf(false) }
=======
    var pausedAt by remember { mutableLongStateOf(0L) }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    var pausedAt by remember { mutableLongStateOf(0L) }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    var pausedAt by remember { mutableLongStateOf(0L) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    var pausedAt by remember { mutableLongStateOf(0L) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    var pausedAt by remember { mutableLongStateOf(0L) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    var pausedAt by remember { mutableLongStateOf(0L) }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    LaunchedEffect(flashFlow) {
        flashFlow.collect { item ->
            val now = System.currentTimeMillis() / 1_000L
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            flashEndTime = resolveLiveSuperChatFlashEndTime(item.superChatEndTime, now)
            remainingSec = remainingLiveSuperChatSeconds(flashEndTime, now)
            current = item
        }
    }

    // 倒计时与自动消失
    LaunchedEffect(current, flashEndTime, persistUntilDismiss, menuPaused) {
        if (current == null || persistUntilDismiss || menuPaused) return@LaunchedEffect
        while (remainingSec > 0) {
            delay(1_000L)
            remainingSec -= 1
        }
        current = null
    }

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
            pausedAt = 0L
            current = item.copy(superChatEndTime = resolveLiveSuperChatFlashEndTime(item.superChatEndTime, now))
        }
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
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.BottomStart
    ) {
        AnimatedVisibility(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            visible = current != null && (persistUntilDismiss || remainingSec > 0),
=======
            visible = current != null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            visible = current != null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            visible = current != null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            visible = current != null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            visible = current != null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            visible = current != null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            enter = fadeIn() + slideInVertically { it / 2 },
            exit = fadeOut() + slideOutVertically { it / 2 },
            modifier = Modifier
                .padding(start = 25.dp, bottom = 25.dp)
                .widthIn(max = maxWidthDp.coerceIn(260, 640).dp)
        ) {
            val item = current ?: return@AnimatedVisibility
            Box(Modifier.liveSuperChatAppearance(opacity, cardScale)) {
                LiveSuperChatCard(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    item = item.copy(superChatEndTime = flashEndTime),
=======
                    item = item,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    item = item,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    item = item,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    item = item,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    item = item,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    item = item,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    onExpired = { current = null },
                    onUserClick = { onUserClick(item.uid) },
                    onReport = { onReport(item) },
                    persistent = persistUntilDismiss,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    onMenuVisibilityChange = { menuPaused = it },
                    onCountdownPauseChange = { paused -> onCountdownPauseChange(item, paused) },
                )
                Box(
                    modifier = Modifier.align(Alignment.TopEnd).offset(x = 6.dp, y = (-6).dp)
                        .size(24.dp).clip(CircleShape).background(Color.White)
                        .clickable { current = null },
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
                    onCountdownPauseChange = { paused ->
                        onCountdownPauseChange(item, paused)
                        if (current?.superChatId == item.superChatId) {
                            val now = System.currentTimeMillis() / 1_000L
                            if (paused) pausedAt = now
                            else if (pausedAt > 0L) {
                                current = item.copy(superChatEndTime = item.superChatEndTime + (now - pausedAt).coerceAtLeast(0))
                                pausedAt = 0L
                            }
                        }
                    },
                )
                Box(
                    modifier = Modifier.align(Alignment.TopEnd).size(48.dp)
                        .clickable { current = null }.padding(12.dp).clip(CircleShape).background(Color.White),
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
                    contentAlignment = Alignment.Center,
                ) {
                    AppIcon(Icons.Filled.Close, stringResource(R.string.w12_close), tint = Color.Black, modifier = Modifier.size(14.dp))
                }
            }
        }
    }
}

@Composable
internal fun LiveSuperChatPreview(
    maxWidthDp: Int,
    opacity: Float,
    cardScale: Float,
    modifier: Modifier = Modifier,
) {
    val sampleText = stringResource(R.string.w12_live_sc_sample_text)
    val sampleUname = stringResource(R.string.w12_live_sc_sample_uname)
    val example = remember(sampleText, sampleUname) {
        LiveDanmakuItem(
            text = sampleText,
            uname = sampleUname,
            isSuperChat = true,
            superChatPrice = "¥30",
        )
    }
    BoxWithConstraints(modifier, contentAlignment = Alignment.BottomStart) {
        Box(Modifier.width(minOf(maxWidth, maxWidthDp.dp)).liveSuperChatAppearance(opacity, cardScale)) {
            LiveSuperChatCard(
                item = example,
                persistent = true,
                interactive = false,
                onExpired = {},
                onUserClick = {},
                onReport = {},
            )
        }
    }
}

private fun Modifier.liveSuperChatAppearance(opacity: Float, scale: Float): Modifier = graphicsLayer {
    alpha = opacity
    scaleX = scale
    scaleY = scale
    transformOrigin = TransformOrigin(0f, 1f)
    compositingStrategy = CompositingStrategy.ModulateAlpha
}
