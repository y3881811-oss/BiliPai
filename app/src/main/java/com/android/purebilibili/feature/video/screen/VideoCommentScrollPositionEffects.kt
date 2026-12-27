package com.android.purebilibili.feature.video.screen

import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.runtime.State
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.snapshotFlow
import com.android.purebilibili.feature.video.viewmodel.CommentUiState
import kotlinx.coroutines.flow.distinctUntilChanged

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
private class CommentListHandoff {
    var active: LazyListState? = null
}

// 双栏在 LookaheadScope 中测量。回到单栏时只交接位置，避免旧列表继续把普通测量当作过渡测量。
@Composable
internal fun rememberDetailCommentListState(bvid: String, useTabletLayout: Boolean): LazyListState {
    val handoff = remember(bvid) { CommentListHandoff() }
    val list = rememberSaveable(bvid, useTabletLayout, saver = LazyListState.Saver) {
        val previous = handoff.active
        LazyListState(
            firstVisibleItemIndex = previous?.firstVisibleItemIndex ?: 0,
            firstVisibleItemScrollOffset = previous?.firstVisibleItemScrollOffset ?: 0,
        )
    }
    SideEffect { handoff.active = list }
    return list
}

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
/** 排序是两个详情列表的共同内容身份；隐藏的模式也不能继续保留旧排序的锚点。 */
@Composable
internal fun VideoCommentScrollPositionEffects(
    commentState: State<CommentUiState>,
    inlineList: LazyListState,
    landscapeList: LazyListState,
) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    LaunchedEffect(commentState, inlineList, landscapeList) {
        var previousSort = commentState.value.sortMode
        snapshotFlow { commentState.value.sortMode }.distinctUntilChanged().collect { sort ->
            if (sort != previousSort) {
                inlineList.requestScrollToItem(0)
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val activeInlineList = rememberUpdatedState(inlineList)
    LaunchedEffect(commentState, landscapeList) {
        var previousSort = commentState.value.sortMode
        snapshotFlow { commentState.value.sortMode }.distinctUntilChanged().collect { sort ->
            if (sort != previousSort) {
                activeInlineList.value.requestScrollToItem(0)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                landscapeList.requestScrollToItem(0)
                previousSort = sort
            }
        }
    }
}
