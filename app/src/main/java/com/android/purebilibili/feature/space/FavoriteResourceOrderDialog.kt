package com.android.purebilibili.feature.space

import com.android.purebilibili.app.StatusBarScrollableContent

import androidx.compose.foundation.focusable
import androidx.compose.foundation.gestures.detectDragGesturesAfterLongPress
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DragHandle
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material.icons.outlined.KeyboardArrowUp
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.android.purebilibili.core.store.AccountSessionIdentity
import com.android.purebilibili.core.store.TokenManager
import com.android.purebilibili.core.ui.AppAlertDialog
import com.android.purebilibili.core.ui.components.*
import com.android.purebilibili.R
import androidx.compose.ui.res.stringResource
import com.android.purebilibili.core.util.localizedString
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.ui.AppDialogAction
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.ui.AppDialogAction
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.ui.AppDialogAction
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.ui.AppDialogAction
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.ui.AppDialogAction
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.AppDialogAction
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

@Composable
internal fun FavoriteResourceOrderDialog(
    folderId: Long,
    ownerMid: Long,
    onDismiss: () -> Unit,
    onSaved: (AccountSessionIdentity) -> Unit,
    modifier: Modifier = Modifier,
    model: FavoriteResourceOrderViewModel = viewModel(key = "favorite_resource_order_$folderId"),
) {
    val identity by TokenManager.accountIdentity.collectAsStateWithLifecycle()
    val state by model.state.collectAsStateWithLifecycle()
    val latestDismiss by rememberUpdatedState(onDismiss)
    val latestSaved by rememberUpdatedState(onSaved)
    LaunchedEffect(model, identity, folderId, ownerMid) {
        if (identity.mid != ownerMid || ownerMid <= 0L || state.identity != identity) latestDismiss()
        else model.load(folderId, ownerMid)
    }
    LaunchedEffect(state.saved, state.identity) {
        if (state.saved && state.identity == identity) {
            model.consumeSaved()
            latestSaved(identity)
            latestDismiss()
        }
    }
    if (identity.mid == ownerMid && state.identity == identity) {
        FavoriteResourceOrderContent(state, model::move, model::save, { model.load(folderId, ownerMid) }, model::loadNext, onDismiss, modifier)
    }
}

@Composable
internal fun FavoriteResourceOrderContent(
    state: FavoriteResourceOrderState,
    onMove: (String, String) -> Unit,
    onSave: () -> Unit,
    onReload: () -> Unit,
    onLoadMore: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val listState = rememberLazyListState()
    var draggedId by remember(state.identity) { mutableStateOf<String?>(null) }
    val dragCenter = remember { mutableFloatStateOf(0f) }
    val latestItems by rememberUpdatedState(state.draft)
    val latestMove by rememberUpdatedState(onMove)
    var pendingDiscard by remember(state.identity) { mutableStateOf<String?>(null) }
    val busy = state.loading || state.saving
    val requestDismiss: () -> Unit = {
        if (!state.saving) {
            if (state.dirty) pendingDiscard = "close" else onDismiss()
        }
    }
    val listHeight = with(LocalDensity.current) { LocalWindowInfo.current.containerSize.height.toDp() }
        .minus(360.dp).coerceIn(64.dp, 420.dp)
    AppAlertDialog(
        modifier = modifier,
        onDismissRequest = requestDismiss,
        title = { AppText(stringResource(R.string.w14_spc_order_dialog_title)) },
        text = {
            Column {
                AppText(stringResource(R.string.w14_spc_order_dialog_hint))
                if (state.loading) AppText(stringResource(R.string.w14_spc_loading_fav_items), Modifier.padding(vertical = 12.dp))
                state.error?.let { AppText(it, Modifier.padding(vertical = 8.dp)) }
                if (state.original != null && state.draft.isEmpty()) AppText(stringResource(R.string.w14_spc_empty_folder), Modifier.padding(vertical = 12.dp))
                if (state.draft.isNotEmpty()) {
                    StatusBarScrollableContent(listState, enabled = !busy && draggedId == null, overlay = true)
                    LazyColumn(
                        state = listState,
                        userScrollEnabled = !busy && draggedId == null,
                        modifier = Modifier.fillMaxWidth().heightIn(max = listHeight).appScrollBoundaryHaptics(listState),
                    ) {
                        itemsIndexed(state.draft, key = { _, tag -> tag.orderKey }) { index, tag ->
                            val dragging = draggedId == tag.orderKey
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .zIndex(if (dragging) 1f else 0f)
                                    .graphicsLayer {
                                        val info = listState.layoutInfo.visibleItemsInfo.firstOrNull { it.key == tag.orderKey }
                                        translationY = if (draggedId == tag.orderKey && info != null) dragCenter.floatValue - info.offset - info.size / 2f else 0f
                                        shadowElevation = if (draggedId == tag.orderKey) 4.dp.toPx() else 0f
                                    },
                            ) {
                                AppText(tag.title, maxLines = 2, overflow = TextOverflow.Ellipsis)
                                Row(
                                    modifier = Modifier.align(Alignment.End),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                        AppIconButton(
                                            onClick = { onMove(tag.orderKey, state.draft[index - 1].orderKey) },
                                            enabled = !busy && draggedId == null && index > 0,
                                        ) { AppIcon(Icons.Outlined.KeyboardArrowUp, stringResource(R.string.w14_spc_move_up_fmt, tag.title)) }
                                        AppIconButton(
                                            onClick = { onMove(tag.orderKey, state.draft[index + 1].orderKey) },
                                            enabled = !busy && draggedId == null && index < state.draft.lastIndex,
                                        ) { AppIcon(Icons.Outlined.KeyboardArrowDown, stringResource(R.string.w14_spc_move_down_fmt, tag.title)) }
                                        Box(
                                            modifier = Modifier
                                                .size(48.dp)
                                                .semantics {
                                                    contentDescription = localizedString(R.string.w14_spc_drag_fmt, "长按拖动${tag.title}", tag.title)
                                                    customActions = if (busy) emptyList() else buildList {
                                                        if (index > 0) add(CustomAccessibilityAction(localizedString(R.string.w14_move_up, "上移")) { onMove(tag.orderKey, state.draft[index - 1].orderKey); true })
                                                        if (index < state.draft.lastIndex) add(CustomAccessibilityAction(localizedString(R.string.w14_move_down, "下移")) { onMove(tag.orderKey, state.draft[index + 1].orderKey); true })
                                                    }
                                                }
                                                .focusable(!busy)
                                                .pointerInput(tag.orderKey, busy) {
                                                    if (!busy) detectDragGesturesAfterLongPress(
                                                        onDragStart = {
                                                            listState.layoutInfo.visibleItemsInfo.firstOrNull { it.key == tag.orderKey }?.let { info ->
                                                                draggedId = tag.orderKey
                                                                dragCenter.floatValue = info.offset + info.size / 2f
                                                            }
                                                        },
                                                        onDragEnd = { draggedId = null },
                                                        onDragCancel = { draggedId = null },
                                                        onDrag = { change, amount ->
                                                            if (draggedId == tag.orderKey) {
                                                                change.consume()
                                                                val layout = listState.layoutInfo
                                                                val top = layout.viewportStartOffset.toFloat()
                                                                val bottom = layout.viewportEndOffset.toFloat()
                                                                dragCenter.floatValue = (dragCenter.floatValue + amount.y).coerceIn(top, bottom)
                                                                val source = layout.visibleItemsInfo.firstOrNull { it.key == tag.orderKey }
                                                                val target = layout.visibleItemsInfo.firstOrNull { it.key != tag.orderKey && dragCenter.floatValue >= it.offset && dragCenter.floatValue <= it.offset + it.size }
                                                                // 等上一轮移动完成布局后再交换，避免使用旧位置来回换位。
                                                                if (source?.index == latestItems.indexOfFirst { it.orderKey == tag.orderKey } && target != null) {
                                                                    (target.key as? String)?.let { latestMove(tag.orderKey, it) }
                                                                }
                                                                // 只在手指移动时滚动，不启动常驻逐帧任务。
                                                                val edge = 48.dp.toPx()
                                                                val scroll = when {
                                                                    dragCenter.floatValue < top + edge -> -12.dp.toPx()
                                                                    dragCenter.floatValue > bottom - edge -> 12.dp.toPx()
                                                                    else -> 0f
                                                                }
                                                                if (scroll != 0f) listState.dispatchRawDelta(scroll)
                                                            }
                                                        },
                                                    )
                                                },
                                            contentAlignment = Alignment.Center,
                                        ) { AppIcon(Icons.Outlined.DragHandle, null) }
                                }
                            }
                        }
                    }
                }
                if (state.original != null) {
                    AppText(stringResource(R.string.w14_spc_loaded_count_fmt, state.draft.size) + (state.total?.let { stringResource(R.string.w14_spc_total_suffix_fmt, it) } ?: ""))
                }
                if (state.hasMore || (state.error != null && state.page > 0)) {
                    AppTextButton(onClick = onLoadMore, enabled = !busy && draggedId == null) { AppText(stringResource(R.string.w14_continue_load)) }
                }
                AppTextButton(
                    enabled = !busy && draggedId == null,
                    onClick = { if (state.dirty) pendingDiscard = "reload" else onReload() },
                ) { AppText(stringResource(if (state.original == null) R.string.w14_retry else R.string.w14_reload_short)) }
            }
        },
        confirmButton = {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            AppTextButton(onClick = onSave, enabled = state.dirty && !busy && draggedId == null) {
                AppText(stringResource(if (state.saving) R.string.w14_saving else R.string.w14_save))
            }
        },
        dismissButton = { AppTextButton(onClick = requestDismiss, enabled = !state.saving) { AppText(stringResource(R.string.w14_cancel)) } },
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
            AppDialogAction(onClick = onSave, enabled = state.dirty && !busy && draggedId == null) {
                AppText(stringResource(if (state.saving) R.string.w14_saving else R.string.w14_save))
            }
        },
        dismissButton = { AppDialogAction(onClick = requestDismiss, enabled = !state.saving) { AppText(stringResource(R.string.w14_cancel)) } },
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
    )
    if (pendingDiscard != null) {
        AppAlertDialog(
            onDismissRequest = { pendingDiscard = null },
            title = { AppText(stringResource(R.string.w14_discard_order_title)) },
            text = { AppText(stringResource(R.string.w14_discard_order_desc)) },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            confirmButton = { AppTextButton(onClick = {
=======
            confirmButton = { AppDialogAction(onClick = {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            confirmButton = { AppDialogAction(onClick = {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            confirmButton = { AppDialogAction(onClick = {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            confirmButton = { AppDialogAction(onClick = {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            confirmButton = { AppDialogAction(onClick = {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            confirmButton = { AppDialogAction(onClick = {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                val reload = pendingDiscard == "reload"
                pendingDiscard = null
                if (reload) onReload() else onDismiss()
            }) { AppText(stringResource(R.string.w14_discard_changes)) } },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            dismissButton = { AppTextButton(onClick = { pendingDiscard = null }) { AppText(stringResource(R.string.w14_continue_editing)) } },
=======
            dismissButton = { AppDialogAction(onClick = { pendingDiscard = null }) { AppText(stringResource(R.string.w14_continue_editing)) } },
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            dismissButton = { AppDialogAction(onClick = { pendingDiscard = null }) { AppText(stringResource(R.string.w14_continue_editing)) } },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            dismissButton = { AppDialogAction(onClick = { pendingDiscard = null }) { AppText(stringResource(R.string.w14_continue_editing)) } },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            dismissButton = { AppDialogAction(onClick = { pendingDiscard = null }) { AppText(stringResource(R.string.w14_continue_editing)) } },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            dismissButton = { AppDialogAction(onClick = { pendingDiscard = null }) { AppText(stringResource(R.string.w14_continue_editing)) } },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            dismissButton = { AppDialogAction(onClick = { pendingDiscard = null }) { AppText(stringResource(R.string.w14_continue_editing)) } },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        )
    }
}
