package com.android.purebilibili.feature.settings

import com.android.purebilibili.core.ui.AppContentColors

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.CompositionLocalProvider
import com.android.purebilibili.core.ui.components.LocalAppTextSearchQuery
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.runtime.saveable.rememberSaveable
=======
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
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.delay
import com.android.purebilibili.R
import com.android.purebilibili.core.util.localizedString

@Composable
internal fun SettingsItemAnchor(
    settingId: String,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val request by SettingsSearchFocusController.request.collectAsStateWithLifecycle()
    val bringIntoView = remember { BringIntoViewRequester() }
    val keyboard = LocalSoftwareKeyboardController.current
    val view = LocalView.current
    val density = LocalDensity.current
    var rowSize by remember { mutableStateOf(IntSize.Zero) }
    var highlighted by remember { mutableStateOf(false) }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    var searchQuery by rememberSaveable(settingId) { mutableStateOf("") }
=======
    var searchQuery by remember(settingId) { mutableStateOf("") }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    var searchQuery by remember(settingId) { mutableStateOf("") }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    var searchQuery by remember(settingId) { mutableStateOf("") }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    var searchQuery by remember(settingId) { mutableStateOf("") }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    var searchQuery by remember(settingId) { mutableStateOf("") }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    var searchQuery by remember(settingId) { mutableStateOf("") }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    var searchQuery by remember(settingId) { mutableStateOf("") }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    LaunchedEffect(request?.token, settingId) {
        val current = request ?: return@LaunchedEffect
        if (current.settingId != settingId || !SettingsSearchFocusController.claim(current.token)) return@LaunchedEffect
        try {
            searchQuery = current.query
            keyboard?.hide()
            // 等待列表滚动与首帧测量落定后再请求带上下安全留白的可见定位，避免被顶部栏或底边遮挡。
            withFrameNanos { }
            withFrameNanos { }
            val currentSize = rowSize
            if (currentSize.width > 0 && currentSize.height > 0) {
                val safeMarginPx = with(density) { 84.dp.toPx() }
                bringIntoView.bringIntoView(
                    Rect(
                        left = 0f,
                        top = -safeMarginPx,
                        right = currentSize.width.toFloat(),
                        bottom = currentSize.height.toFloat() + safeMarginPx,
                    )
                )
            } else {
                bringIntoView.bringIntoView()
            }
            highlighted = true
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            view.announceForAccessibility(localizedString(R.string.w16a_a11y_located_fmt, "已定位到${settingsItemDirectory.firstOrNull { it.settingId == settingId }?.title.orEmpty()}", settingsItemDirectory.firstOrNull { it.settingId == settingId }?.title.orEmpty()))
            delay(SettingsSearchHighlightTiming.HOLD_MILLIS)
        } finally {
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
            settingsItemById(settingId)?.title?.let { title ->
                view.announceForAccessibility(localizedString(R.string.w16a_a11y_located_fmt, "已定位到$title", title))
            }
            delay(SettingsSearchHighlightTiming.HOLD_MILLIS)
        } finally {
            searchQuery = ""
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
            highlighted = false
            SettingsSearchFocusController.clear(current.token)
        }
    }
    val highlightProgress = animateFloatAsState(
        targetValue = if (highlighted) 1f else 0f,
        animationSpec = tween(SettingsSearchHighlightTiming.FADE_MILLIS),
        label = "settingsSearchRowHighlight",
    )
    val highlightColor = AppContentColors.accent()
    Column(
        modifier.fillMaxWidth()
            .onSizeChanged { rowSize = it }
            .bringIntoViewRequester(bringIntoView)
            .drawWithContent {
                drawContent()
                // Draw above the preference surface so native row backgrounds cannot hide it.
                val progress = highlightProgress.value
                if (progress > 0f) {
                    val radius = CornerRadius(12.dp.toPx())
                    drawRoundRect(color = highlightColor.copy(alpha = 0.12f * progress), cornerRadius = radius)
                    drawRoundRect(
                        color = highlightColor.copy(alpha = 0.45f * progress),
                        cornerRadius = radius,
                        style = Stroke(width = 1.dp.toPx()),
                    )
                }
            },
    ) {
        CompositionLocalProvider(LocalAppTextSearchQuery provides searchQuery) { content() }
    }
}
