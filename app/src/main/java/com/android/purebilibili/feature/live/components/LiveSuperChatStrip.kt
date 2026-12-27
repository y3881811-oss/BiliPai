package com.android.purebilibili.feature.live.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.widthIn
import com.android.purebilibili.core.ui.components.AppLazyRow as LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import com.android.purebilibili.core.ui.components.appVerticalScroll as verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.platform.WindowInfo
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.purebilibili.core.ui.AppAlertDialog
import com.android.purebilibili.core.ui.AppDialogAction
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.core.ui.LocalComponentMotionEnabled
import com.android.purebilibili.core.ui.LocalSystemReduceMotion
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
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.ui.resolveAppContentDialogLayoutPolicy
import com.android.purebilibili.core.ui.rememberDecorativeAnimationGate
import com.android.purebilibili.feature.live.LiveDanmakuItem
import com.android.purebilibili.feature.live.resolveLiveSuperChatColor
import com.android.purebilibili.feature.live.resolveLiveSuperChatDurationSec
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import com.android.purebilibili.R
import androidx.compose.ui.res.stringResource

@Composable
internal fun LiveSuperChatStrip(
    items: List<LiveDanmakuItem>,
    persistent: Boolean,
    countdownEnabled: Boolean,
    remainingSeconds: (LiveDanmakuItem, Long) -> Int,
    maxCardWidthDp: Int,
    opacity: Float,
    scale: Float,
    onUserClick: (Long) -> Unit,
    onReport: (LiveDanmakuItem) -> Unit,
    onCountdownPauseChange: (LiveDanmakuItem, Boolean) -> Unit,
    onDialogWindowChanged: (WindowInfo, Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    var selected by remember { mutableStateOf<LiveDanmakuItem?>(null) }
    if (items.isEmpty()) return

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val countdownGate = rememberDecorativeAnimationGate()
    val showProgress = !persistent && LocalComponentMotionEnabled.current && !LocalSystemReduceMotion.current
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
    val countdownGate = rememberDecorativeAnimationGate(
        respectComponentMotion = false,
        respectSystemReduceMotion = false,
    )
    val showProgress = !persistent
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
    val ticking = countdownEnabled && showProgress && countdownGate.active
    val nowEpochSeconds = remember { mutableLongStateOf(System.currentTimeMillis() / 1_000L) }
    LaunchedEffect(ticking) {
        if (!ticking) return@LaunchedEffect
        while (isActive) {
            val nowMillis = System.currentTimeMillis()
            nowEpochSeconds.longValue = nowMillis / 1_000L
            delay(1_000L - nowMillis % 1_000L)
        }
    }

    BoxWithConstraints(modifier) {
        val edgePadding = 8.dp
        val maxBadgeWidth = (maxWidth - edgePadding * 2).coerceAtLeast(0.dp)
        LazyRow(
            modifier = Modifier.fillMaxWidth().then(countdownGate.modifier),
            contentPadding = PaddingValues(horizontal = edgePadding),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            itemsIndexed(items, key = { index, item ->
                if (item.superChatId > 0L) item.superChatId else "unidentified:$index"
            }) { _, item ->
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                val duration = resolveLiveSuperChatDurationSec(item.superChatDuration).toFloat()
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
                val duration = resolveLiveSuperChatDurationSec(
                    item.superChatDuration,
                    item.superChatPrice,
                ).toFloat()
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
                LiveSuperChatBadge(
                    item = item,
                    opacity = opacity,
                    scale = scale,
                    remainingFraction = {
                        if (showProgress) {
                            (remainingSeconds(item, nowEpochSeconds.longValue) / duration).coerceIn(0f, 1f)
                        } else 1f
                    },
                    onClick = { selected = item },
                    modifier = Modifier.widthIn(max = maxBadgeWidth),
                )
            }
        }
    }

    val item = selected?.let { selection ->
        items.firstOrNull { candidate ->
            if (selection.superChatId > 0L) candidate.superChatId == selection.superChatId
            else candidate == selection
        }
    } ?: return
    val dismiss = { selected = null }
    AppAlertDialog(
        onDismissRequest = dismiss,
        title = {
            val windowInfo = LocalWindowInfo.current
            DisposableEffect(windowInfo, onDialogWindowChanged) {
                onDialogWindowChanged(windowInfo, true)
                onDispose { onDialogWindowChanged(windowInfo, false) }
            }
            AppText(stringResource(R.string.w12_live_super_chat))
        },
        text = {
            Box(Modifier.verticalScroll(rememberScrollState())) {
                LiveSuperChatCard(
                    item = item,
                    persistent = persistent,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                    remainingSeconds = remainingSeconds,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    remainingSeconds = remainingSeconds,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    remainingSeconds = remainingSeconds,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    remainingSeconds = remainingSeconds,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    remainingSeconds = remainingSeconds,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    remainingSeconds = remainingSeconds,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    onExpired = dismiss,
                    onUserClick = {
                        dismiss()
                        onUserClick(item.uid)
                    },
                    onReport = {
                        dismiss()
                        onReport(item)
                    },
                    onCountdownPauseChange = { paused -> onCountdownPauseChange(item, paused) },
                )
            }
        },
        confirmButton = { AppDialogAction(onClick = dismiss) { AppText(stringResource(R.string.w12_close)) } },
        contentLayout = resolveAppContentDialogLayoutPolicy(maxWidthDp = maxCardWidthDp, minWidthDp = 260),
    )
}

@Composable
private fun LiveSuperChatBadge(
    item: LiveDanmakuItem,
    opacity: Float,
    scale: Float,
    remainingFraction: () -> Float,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val background = resolveLiveSuperChatColor(item.superChatBackgroundColor)
    val amountColor = if (item.superChatMessageColor != 0) Color(item.superChatMessageColor) else Color.White
    Box(
        modifier = modifier
            .sizeIn(minWidth = 44.dp, minHeight = 44.dp)
            .semantics { contentDescription = item.uname }
            .clickable(role = Role.Button, onClickLabel = stringResource(R.string.w12_live_view_sc_cd), onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            modifier = Modifier
                .alpha(opacity)
                .clip(RoundedCornerShape(12.dp))
                .drawBehind {
                    val remainingWidth = size.width * remainingFraction()
                    drawRect(background, size = Size(remainingWidth, size.height))
                    if (remainingWidth < size.width) {
                        drawRect(
                            color = background.copy(alpha = background.alpha * 0.55f),
                            topLeft = Offset(remainingWidth, 0f),
                            size = Size(size.width - remainingWidth, size.height),
                        )
                    }
                }
                .padding(horizontal = 8.dp * scale, vertical = 5.dp * scale),
            horizontalArrangement = Arrangement.spacedBy(6.dp * scale),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            LiveViewerAvatar(item.superChatFace, Modifier.size(26.dp * scale))
            AppText(
                text = item.superChatPrice,
                color = amountColor,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp * scale,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                tapToCopyEnabled = false,
            )
        }
    }
}
