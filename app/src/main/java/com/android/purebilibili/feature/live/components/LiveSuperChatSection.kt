package com.android.purebilibili.feature.live.components

import com.android.purebilibili.core.ui.components.PageAwareAsyncImage
import com.android.purebilibili.core.ui.adaptive.onSecondaryClick
import com.android.purebilibili.feature.live.encodeLiveDanmakuInfo
import com.android.purebilibili.feature.live.resolveLiveMessageMedal
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import com.android.purebilibili.core.ui.common.AppSelectedTextAction
import com.android.purebilibili.core.ui.common.AppSelectionContainer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.Spacer
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.layer.GraphicsLayer
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.platform.LocalGraphicsContext
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import android.content.ClipData
import android.content.ClipboardManager
import androidx.compose.foundation.clickable
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import com.android.purebilibili.core.ui.components.AppLazyColumn as LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.runtime.LongState
import androidx.compose.runtime.mutableLongStateOf
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.runtime.LongState
import androidx.compose.runtime.mutableLongStateOf
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.runtime.LongState
import androidx.compose.runtime.mutableLongStateOf
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.runtime.LongState
import androidx.compose.runtime.mutableLongStateOf
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.runtime.LongState
import androidx.compose.runtime.mutableLongStateOf
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.runtime.LongState
import androidx.compose.runtime.mutableLongStateOf
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.platform.WindowInfo
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.android.purebilibili.core.ui.AppShapes
import com.android.purebilibili.core.ui.AppSpacingTokens
import com.android.purebilibili.core.ui.ContainerLevel
import com.android.purebilibili.core.ui.components.AppSurface
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.ui.components.AppDropdownMenu
import com.android.purebilibili.core.ui.components.AppDropdownMenuItem
import com.android.purebilibili.feature.live.LiveDanmakuItem
import com.android.purebilibili.feature.live.formatLiveSuperChatCountdown
import com.android.purebilibili.feature.live.rememberLiveChromePalette
import com.android.purebilibili.feature.live.resolveLiveSuperChatColor
import com.android.purebilibili.feature.live.remainingLiveSuperChatSeconds
import kotlinx.coroutines.delay
import com.android.purebilibili.R
import androidx.compose.ui.res.stringResource
import com.android.purebilibili.core.ui.AppStatusPillBus

internal val LocalLiveSuperChatSelectionActions =
    staticCompositionLocalOf<(String) -> List<AppSelectedTextAction>> { { emptyList() } }

@Composable
fun LiveSuperChatSection(
    items: List<LiveDanmakuItem>,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    persistent: Boolean = false,
    listState: androidx.compose.foundation.lazy.LazyListState = androidx.compose.foundation.lazy.rememberLazyListState(),
    modifier: Modifier = Modifier,
    onExpired: (LiveDanmakuItem) -> Unit = {},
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
    active: Boolean = true,
    persistent: Boolean = false,
    listState: androidx.compose.foundation.lazy.LazyListState = androidx.compose.foundation.lazy.rememberLazyListState(),
    modifier: Modifier = Modifier,
    remainingSeconds: (LiveDanmakuItem, Long) -> Int,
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
    onUserClick: (Long) -> Unit = {},
    onReport: (LiveDanmakuItem) -> Unit = {},
    onCountdownPauseChange: (LiveDanmakuItem, Boolean) -> Unit = { _, _ -> },
) {
    val palette = rememberLiveChromePalette()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val clock = rememberLiveSuperChatClock(!persistent && items.isNotEmpty() && active)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val clock = rememberLiveSuperChatClock(!persistent && items.isNotEmpty() && active)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val clock = rememberLiveSuperChatClock(!persistent && items.isNotEmpty() && active)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val clock = rememberLiveSuperChatClock(!persistent && items.isNotEmpty() && active)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val clock = rememberLiveSuperChatClock(!persistent && items.isNotEmpty() && active)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val clock = rememberLiveSuperChatClock(!persistent && items.isNotEmpty() && active)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    LazyColumn(
        state = listState,
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            items = items,
            key = { "${it.superChatId}_${it.uid}_${it.text}_${it.superChatPrice}" },
            contentType = { "super_chat" },
        ) { item ->
            LiveSuperChatCard(
                item = item,
                persistent = persistent,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                onCountdownPauseChange = { paused -> onCountdownPauseChange(item, paused) },
                onExpired = { onExpired(item) },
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
                countdownClock = clock,
                onCountdownPauseChange = { paused -> onCountdownPauseChange(item, paused) },
                remainingSeconds = remainingSeconds,
                onExpired = {},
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
                onUserClick = { onUserClick(item.uid) },
                onReport = { onReport(item) },
            )
        }
        if (items.isEmpty()) {
            item(key = "empty", contentType = "super_chat_empty") {
                AppText(
                    text = stringResource(R.string.w12_live_sc_empty),
                    color = Color.White.copy(alpha = 0.6f),
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(vertical = AppSpacingTokens.Large),
                )
            }
        }
    }
}

@Composable
internal fun LiveSuperChatCard(
    item: LiveDanmakuItem,
    onExpired: () -> Unit,
    onUserClick: () -> Unit,
    onReport: () -> Unit,
    persistent: Boolean = false,
    onMenuVisibilityChange: (Boolean) -> Unit = {},
    onCountdownPauseChange: (Boolean) -> Unit = {},
    interactive: Boolean = true,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    onMenuWindowChanged: ((WindowInfo, Boolean) -> Unit)? = null,
) {
    val palette = rememberLiveChromePalette()
    val scope = rememberCoroutineScope()
    val graphicsContext = LocalGraphicsContext.current
    var cardLayer by remember(item.superChatId, graphicsContext) { mutableStateOf<GraphicsLayer?>(null) }
    var saving by remember { mutableStateOf(false) }
    val context = LocalContext.current
    var menuExpanded by remember(item.superChatId) { mutableStateOf(false) }
    val needsCaptureLayer = menuExpanded || saving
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
    countdownClock: LongState? = null,
    remainingSeconds: (LiveDanmakuItem, Long) -> Int = { message, now ->
        remainingLiveSuperChatSeconds(message.superChatEndTime, now)
    },
    onMenuWindowChanged: ((WindowInfo, Boolean) -> Unit)? = null,
) {
    val palette = rememberLiveChromePalette()
    val scope = androidx.compose.runtime.key(item.superChatId) { rememberCoroutineScope() }
    val graphicsContext = LocalGraphicsContext.current
    var cardLayer by remember(item.superChatId, graphicsContext) { mutableStateOf<GraphicsLayer?>(null) }
    var captureRequest by remember(item.superChatId) {
        mutableStateOf<kotlinx.coroutines.CompletableDeferred<GraphicsLayer>?>(null)
    }
    val saving = captureRequest != null
    val context = LocalContext.current
    var menuExpanded by remember(item.superChatId) { mutableStateOf(false) }
    val needsCaptureLayer = saving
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
    androidx.compose.runtime.DisposableEffect(needsCaptureLayer, item.superChatId, graphicsContext) {
        if (needsCaptureLayer) {
            val layer = graphicsContext.createGraphicsLayer()
            cardLayer = layer
            onDispose {
                if (cardLayer === layer) cardLayer = null
                if (!layer.isReleased) {
                    if (layer.size.width > 1 || layer.size.height > 1) {
                        layer.record(
                            density = androidx.compose.ui.unit.Density(1f),
                            layoutDirection = androidx.compose.ui.unit.LayoutDirection.Ltr,
                            size = androidx.compose.ui.unit.IntSize(1, 1),
                        ) {}
                    }
                    graphicsContext.releaseGraphicsLayer(layer)
                }
            }
        } else {
            onDispose {}
        }
    }
    var previewFiles by remember(item.superChatId) { mutableStateOf<List<java.io.File>>(emptyList()) }
    if (previewFiles.isNotEmpty()) {
        com.android.purebilibili.feature.share.ShareImagePreviewSheet(
            document = com.android.purebilibili.feature.share.ShareImageDocument(
                key = "sc:${item.superChatId}", title = stringResource(R.string.w12_live_super_chat), url = "", blocks = emptyList(),
            ),
            capturedFiles = previewFiles,
            onDismiss = { previewFiles = emptyList() },
        )
    }

    val latestOnMenuVisibilityChange by rememberUpdatedState(onMenuVisibilityChange)
    androidx.compose.runtime.DisposableEffect(item.superChatId, menuExpanded) {
        latestOnMenuVisibilityChange(menuExpanded)
        onDispose { if (menuExpanded) latestOnMenuVisibilityChange(false) }
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    androidx.compose.runtime.DisposableEffect(item.superChatId, menuExpanded, persistent, previewFiles.isNotEmpty()) {
        val holdsCountdown = (menuExpanded || previewFiles.isNotEmpty()) && !persistent
=======
    androidx.compose.runtime.DisposableEffect(item.superChatId, menuExpanded || saving || previewFiles.isNotEmpty(), persistent) {
        val holdsCountdown = (menuExpanded || saving || previewFiles.isNotEmpty()) && !persistent
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    androidx.compose.runtime.DisposableEffect(item.superChatId, menuExpanded || saving || previewFiles.isNotEmpty(), persistent) {
        val holdsCountdown = (menuExpanded || saving || previewFiles.isNotEmpty()) && !persistent
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    androidx.compose.runtime.DisposableEffect(item.superChatId, menuExpanded || saving || previewFiles.isNotEmpty(), persistent) {
        val holdsCountdown = (menuExpanded || saving || previewFiles.isNotEmpty()) && !persistent
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    androidx.compose.runtime.DisposableEffect(item.superChatId, menuExpanded || saving || previewFiles.isNotEmpty(), persistent) {
        val holdsCountdown = (menuExpanded || saving || previewFiles.isNotEmpty()) && !persistent
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    androidx.compose.runtime.DisposableEffect(item.superChatId, menuExpanded || saving || previewFiles.isNotEmpty(), persistent) {
        val holdsCountdown = (menuExpanded || saving || previewFiles.isNotEmpty()) && !persistent
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    androidx.compose.runtime.DisposableEffect(item.superChatId, menuExpanded || saving || previewFiles.isNotEmpty(), persistent) {
        val holdsCountdown = (menuExpanded || saving || previewFiles.isNotEmpty()) && !persistent
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val notifyPause = onCountdownPauseChange
        if (holdsCountdown) notifyPause(true)
        onDispose { if (holdsCountdown) notifyPause(false) }
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val endTime = item.superChatEndTime
    val currentOnExpired by rememberUpdatedState(onExpired)
    var remainingSec by remember(item.superChatId, endTime, item.text) {
        mutableIntStateOf(remainingLiveSuperChatSeconds(endTime, System.currentTimeMillis() / 1_000L))
    }

    LaunchedEffect(item.superChatId, endTime, item.text, persistent, menuExpanded, previewFiles.isNotEmpty()) {
        if (persistent || menuExpanded || previewFiles.isNotEmpty()) return@LaunchedEffect
        while (remainingSec > 0) {
            delay(1_000)
            remainingSec -= 1
        }
        currentOnExpired()
    }
    if (!persistent && remainingSec <= 0) return

=======
    val paused = menuExpanded || saving || previewFiles.isNotEmpty()
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val paused = menuExpanded || saving || previewFiles.isNotEmpty()
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val paused = menuExpanded || saving || previewFiles.isNotEmpty()
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val paused = menuExpanded || saving || previewFiles.isNotEmpty()
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val paused = menuExpanded || saving || previewFiles.isNotEmpty()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val paused = menuExpanded || saving || previewFiles.isNotEmpty()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    Box {
      val bottom = resolveLiveSuperChatColor(item.superChatBackgroundColor)
      val header = if (item.superChatHeaderColor != 0) Color(item.superChatHeaderColor) else Color.White
      val messageColor = if (item.superChatMessageColor != 0) Color(item.superChatMessageColor) else Color.White
      val nameColor = if (item.superChatNameColor != 0) Color(item.superChatNameColor) else Color.Black
      AppSurface(
          shape = RoundedCornerShape(8.dp),
          color = bottom,
          border = BorderStroke(1.dp, bottom),
          modifier = Modifier.fillMaxWidth().drawWithContent {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
              val activeLayer = cardLayer
              if (activeLayer != null && !activeLayer.isReleased) {
                  activeLayer.record { this@drawWithContent.drawContent() }
                  drawLayer(activeLayer)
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
              val captured = captureRequest
              val activeLayer = cardLayer
              if (captured != null && activeLayer != null && !activeLayer.isReleased && !captured.isCompleted) {
                  activeLayer.record { this@drawWithContent.drawContent() }
                  drawLayer(activeLayer)
                  captured.complete(activeLayer)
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
              } else {
                  drawContent()
              }
          },
      ) {
          Column {
              Box(Modifier.fillMaxWidth().background(header)) {
              if (item.superChatHeaderImage.isNotBlank()) PageAwareAsyncImage(
                  model = item.superChatHeaderImage, contentDescription = null,
                  modifier = Modifier.matchParentSize(), alignment = Alignment.TopEnd, contentScale = ContentScale.Inside,
              )
              Row(
                  modifier = Modifier.fillMaxWidth()
                      .then(if (interactive) {
                          Modifier.onSecondaryClick { menuExpanded = true }
                              .clickable(onClickLabel = stringResource(R.string.w12_live_sc_actions_cd)) { menuExpanded = true }
                      } else Modifier)
                      .padding(8.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(12.dp),
              ) {
                  Box(Modifier.size(45.dp), contentAlignment = Alignment.Center) {
                      val superChatContext = LocalContext.current
                      val faceRequest = remember(superChatContext, item.superChatFace) {
                          coil3.request.ImageRequest.Builder(superChatContext)
                              .data(item.superChatFace)
                              .size(160, 160)
                              .build()
                      }
                      PageAwareAsyncImage(model = faceRequest, contentDescription = null,
                          modifier = Modifier.fillMaxSize().clip(CircleShape), contentScale = ContentScale.Crop)
                      if (item.superChatFaceFrame.isNotBlank()) {
                          val frameRequest = remember(superChatContext, item.superChatFaceFrame) {
                              coil3.request.ImageRequest.Builder(superChatContext)
                                  .data(item.superChatFaceFrame)
                                  .size(192, 192)
                                  .build()
                          }
                          PageAwareAsyncImage(
                              model = frameRequest, contentDescription = null,
                              modifier = Modifier.size(52.2.dp), contentScale = ContentScale.Fit)
                      }
                  }
                  Column(Modifier.weight(1f)) {
                      Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                          resolveLiveMessageMedal(item)?.let { medal -> LiveMedalBadge(medal) }
                          AppText(item.uname, color = nameColor, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f))
                      }
                      Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                          AppText(item.superChatPrice, color = bottom)
                          if (persistent && item.superChatStartTime > 0L) AppText(
                              android.text.format.DateFormat.format("MM-dd HH:mm", item.superChatStartTime * 1_000L).toString(),
                              color = bottom, style = MaterialTheme.typography.bodySmall,
                          )
                      }
                  }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                  if (!persistent) AppText(remainingSec.toString(), color = Color.Gray, style = MaterialTheme.typography.bodyMedium)
=======
                  if (!persistent) LiveSuperChatCountdown(item, paused, countdownClock, remainingSeconds, onExpired)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                  if (!persistent) LiveSuperChatCountdown(item, paused, countdownClock, remainingSeconds, onExpired)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                  if (!persistent) LiveSuperChatCountdown(item, paused, countdownClock, remainingSeconds, onExpired)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                  if (!persistent) LiveSuperChatCountdown(item, paused, countdownClock, remainingSeconds, onExpired)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                  if (!persistent) LiveSuperChatCountdown(item, paused, countdownClock, remainingSeconds, onExpired)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                  if (!persistent) LiveSuperChatCountdown(item, paused, countdownClock, remainingSeconds, onExpired)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
              }
              }
              val message: @Composable () -> Unit = {
                  AppText(item.text, color = messageColor, modifier = Modifier.fillMaxWidth().padding(8.dp))
              }
              if (interactive) {
                  AppSelectionContainer(additionalActions = LocalLiveSuperChatSelectionActions.current, content = message)
              } else message()
          }
      }
      AppDropdownMenu(expanded = menuExpanded, onDismissRequest = { menuExpanded = false }) {
          LiveChatMenuWindowEffect(onMenuWindowChanged)
          AppDropdownMenuItem(
              text = { AppText(stringResource(R.string.w12_live_sc_visit_fmt, item.uname.ifBlank { stringResource(R.string.w12_live_sc_user_fallback) })) },
              enabled = item.uid > 0L,
              onClick = { menuExpanded = false; onUserClick() },
          )
          AppDropdownMenuItem(
              text = { AppText(stringResource(R.string.w12_live_sc_copy_info)) },
              onClick = {
                  menuExpanded = false
                  val clipboard = context.getSystemService(android.content.Context.CLIPBOARD_SERVICE) as ClipboardManager
                  clipboard.setPrimaryClip(
                      ClipData.newPlainText(
                          context.getString(R.string.w12_live_sc_clip_label),
                          item.superChatRawInfo.ifBlank { encodeLiveDanmakuInfo(item) },
                      ),
                  )
                  AppStatusPillBus.showOrToast(context, context.getString(R.string.w12_live_sc_copied))
              },
          )
          AppDropdownMenuItem(
              text = { AppText(stringResource(if (saving) R.string.w12_saving else R.string.w12_save_as_image)) },
              enabled = !saving,
              onClick = {
                  menuExpanded = false
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                  saving = true
                  scope.launch {
                      try {
                          val activeLayer = cardLayer ?: throw IllegalStateException("Capture layer unavailable")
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
                  val request = kotlinx.coroutines.CompletableDeferred<GraphicsLayer>()
                  captureRequest = request
                  scope.launch {
                      try {
                          val activeLayer = kotlinx.coroutines.withTimeoutOrNull(2_000L) {
                              request.await()
                          } ?: error("Capture layer unavailable")
                          kotlinx.coroutines.yield()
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
                          val bitmap = activeLayer.toImageBitmap().asAndroidBitmap()
                          val saved = com.android.purebilibili.feature.screenshot.saveAppScreenshotBitmapToGallery(
                              context, bitmap, "SC_${item.superChatId}_${System.currentTimeMillis()}.png",
                          )
                          AppStatusPillBus.showOrToast(context, context.getString(if (saved) R.string.w12_saved_to_gallery else R.string.w12_save_failed))
                      } catch (cancelled: kotlinx.coroutines.CancellationException) {
                          throw cancelled
                      } catch (_: Exception) {
                          AppStatusPillBus.showOrToast(context, context.getString(R.string.w12_save_failed))
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                      } finally { saving = false }
=======
                      } finally { captureRequest = null }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                      } finally { captureRequest = null }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                      } finally { captureRequest = null }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                      } finally { captureRequest = null }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                      } finally { captureRequest = null }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                      } finally { captureRequest = null }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                  }
              },
          )
          AppDropdownMenuItem(
              text = { AppText(stringResource(if (saving) R.string.w12_generating else R.string.w12_preview_share_image)) },
              enabled = !saving,
              onClick = {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                  saving = true
                  scope.launch {
                      try {
                          val activeLayer = cardLayer ?: throw IllegalStateException("Capture layer unavailable")
                          val bitmap = activeLayer.toImageBitmap().asAndroidBitmap()
                          previewFiles = listOf(com.android.purebilibili.feature.share.cacheCapturedShareImage(context, bitmap))
                          menuExpanded = false
                      } catch (cancelled: kotlinx.coroutines.CancellationException) { throw cancelled } catch (_: Exception) { AppStatusPillBus.showOrToast(context, context.getString(R.string.w12_generate_image_failed_retry)) } finally { saving = false }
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
                  val request = kotlinx.coroutines.CompletableDeferred<GraphicsLayer>()
                  captureRequest = request
                  scope.launch {
                      try {
                          val activeLayer = kotlinx.coroutines.withTimeoutOrNull(2_000L) {
                              request.await()
                          } ?: error("Capture layer unavailable")
                          kotlinx.coroutines.yield()
                          val bitmap = activeLayer.toImageBitmap().asAndroidBitmap()
                          previewFiles = listOf(com.android.purebilibili.feature.share.cacheCapturedShareImage(context, bitmap))
                          menuExpanded = false
                      } catch (cancelled: kotlinx.coroutines.CancellationException) { throw cancelled } catch (_: Exception) { AppStatusPillBus.showOrToast(context, context.getString(R.string.w12_generate_image_failed_retry)) } finally { captureRequest = null }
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
                  }
              },
          )
          AppDropdownMenuItem(
              text = { AppText(stringResource(R.string.w12_report)) },
              onClick = { menuExpanded = false; onReport() },
          )
      }
    }
}
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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

@Composable
private fun rememberLiveSuperChatClock(enabled: Boolean): LongState {
    val ticking = enabled && com.android.purebilibili.core.ui.rememberVisualWorkActive()
    val now = remember(ticking) { mutableLongStateOf(System.currentTimeMillis() / 1_000L) }
    LaunchedEffect(ticking) {
        if (!ticking) return@LaunchedEffect
        while (true) {
            val millis = System.currentTimeMillis()
            now.longValue = millis / 1_000L
            delay(1_000L - millis % 1_000L)
        }
    }
    return now
}

@Composable
private fun LiveSuperChatCountdown(
    item: LiveDanmakuItem,
    paused: Boolean,
    sharedClock: LongState?,
    remainingSeconds: (LiveDanmakuItem, Long) -> Int,
    onExpired: () -> Unit,
) {
    val end = item.superChatEndTime
    val now = if (paused) {
        remember(item.superChatId, end) { System.currentTimeMillis() / 1_000L }
    } else {
        val clock = sharedClock ?: rememberLiveSuperChatClock(enabled = true)
        clock.longValue
    }
    val seconds = remainingSeconds(item, now)
    if (!paused && seconds == 0) {
        LaunchedEffect(item.superChatId, end) { onExpired() }
    }
    AppText(seconds.toString(), color = Color.Gray, style = MaterialTheme.typography.bodyMedium)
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
