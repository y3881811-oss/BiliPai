package com.android.purebilibili.feature.list

import androidx.compose.runtime.Composable
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.ui.components.AppTextButton
import com.android.purebilibili.core.ui.components.AppWindowAction
import com.android.purebilibili.core.ui.components.AppWindowActionMenu
import com.android.purebilibili.data.model.response.FavFolder
import com.android.purebilibili.R
import androidx.compose.ui.res.stringResource
import com.android.purebilibili.core.util.localizedString

@Composable
internal fun FavoriteFolderOverviewMenu(
    busy: Boolean,
    canSelect: Boolean,
    canRandomBrowse: Boolean = false,
    onRandomBrowse: (() -> Unit)? = null,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    onChooseWatchLater: (() -> Unit)? = null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    onChooseWatchLater: (() -> Unit)? = null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    onChooseWatchLater: (() -> Unit)? = null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    onChooseWatchLater: (() -> Unit)? = null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    onChooseWatchLater: (() -> Unit)? = null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    onChooseWatchLater: (() -> Unit)? = null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    onCreate: () -> Unit,
    onSelect: () -> Unit,
    content: @Composable () -> Unit,
) {
    AppWindowActionMenu(
        enabled = !busy,
        groups = listOf(buildList {
            if (onRandomBrowse != null) {
                add(AppWindowAction(label = stringResource(R.string.w13_random_browse_all), enabled = canRandomBrowse, onClick = onRandomBrowse))
            }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            if (onChooseWatchLater != null) {
                add(AppWindowAction(label = "稍后再看保存位置", onClick = onChooseWatchLater))
            }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            if (onChooseWatchLater != null) {
                add(AppWindowAction(label = "稍后再看保存位置", onClick = onChooseWatchLater))
            }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            if (onChooseWatchLater != null) {
                add(AppWindowAction(label = "稍后再看保存位置", onClick = onChooseWatchLater))
            }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            if (onChooseWatchLater != null) {
                add(AppWindowAction(label = "稍后再看保存位置", onClick = onChooseWatchLater))
            }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            if (onChooseWatchLater != null) {
                add(AppWindowAction(label = "稍后再看保存位置", onClick = onChooseWatchLater))
            }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            if (onChooseWatchLater != null) {
                add(AppWindowAction(label = "稍后再看保存位置", onClick = onChooseWatchLater))
            }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            add(AppWindowAction(label = stringResource(R.string.w13_new_folder), onClick = onCreate))
            add(AppWindowAction(label = stringResource(R.string.w13_multi_select_manage), enabled = canSelect, onClick = onSelect))
        }),
        content = content,
    )
}

@Composable
internal fun FavoriteFolderBatchActions(
    folders: List<FavFolder>,
    selectedIds: Set<Long>,
    permissions: FavoriteFolderBatchPermissions,
    busy: Boolean,
    onSelectionChange: (Set<Long>) -> Unit,
    onDelete: () -> Unit,
    onShare: () -> Unit,
    onClean: () -> Unit,
) {
    val visibleIds = folders.mapTo(linkedSetOf(), ::resolveFavoriteFolderMediaId)
    val allSelected = visibleIds.isNotEmpty() && selectedIds.containsAll(visibleIds)
    AppTextButton(enabled = !busy && visibleIds.isNotEmpty(), onClick = {
        onSelectionChange(if (allSelected) selectedIds - visibleIds else selectedIds + visibleIds)
    }) { AppText(stringResource(if (allSelected) R.string.w13_deselect_all else R.string.w13_select_all)) }
    // Management actions only appear after an explicit folder selection.
    if (selectedIds.isNotEmpty()) {
        AppTextButton(enabled = !busy && permissions.canDelete, onClick = onDelete) {
            AppText(stringResource(R.string.w13_delete_folder))
        }
        AppTextButton(enabled = !busy && permissions.canShare, onClick = onShare) {
            AppText(stringResource(R.string.w13_share_folder))
        }
        AppTextButton(enabled = !busy && permissions.canClean, onClick = onClean) {
            AppText(stringResource(R.string.w13_clean_invalid))
        }
    }
}

internal fun favoriteDetailManagementActions(
    canCopy: Boolean,
    canManage: Boolean,
    canShare: Boolean,
    hasItems: Boolean,
    busy: Boolean,
    onShare: () -> Unit,
    onSelect: () -> Unit,
): List<AppWindowAction> = buildList {
    add(AppWindowAction(
        label = localizedString(R.string.w13_share_to_dynamic, "分享至动态"),
        enabled = canShare && !busy,
        onClick = onShare,
    ))
    if (canCopy) {
        add(AppWindowAction(
            label = if (canManage) localizedString(R.string.w13_batch_remove_fav, "批量取消收藏/移除收藏") else localizedString(R.string.w13_batch_copy, "多选/批量复制"),
            enabled = hasItems && !busy,
            onClick = onSelect,
        ))
    }
}
