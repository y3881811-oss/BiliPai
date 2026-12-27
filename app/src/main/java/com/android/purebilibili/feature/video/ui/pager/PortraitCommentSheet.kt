package com.android.purebilibili.feature.video.ui.pager

import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import com.android.purebilibili.data.model.response.ReplyItem
import com.android.purebilibili.feature.video.ui.components.VideoCommentSheetHost
import com.android.purebilibili.feature.video.viewmodel.VideoCommentViewModel

@Composable
fun PortraitCommentSheet(
    visible: Boolean,
    active: Boolean = true,
    onDismiss: () -> Unit,
    onVisibilityProgressChange: (Float) -> Unit = {},
    commentViewModel: VideoCommentViewModel,
    aid: Long,
    upMid: Long = 0,
<<<<<<< HEAD
    expectedReplyCount: Int = 0,
=======
    expectedReplyCount: Int? = null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    emoteMap: Map<String, String> = emptyMap(),
    maxTimestampMs: Long? = null,
    onRootCommentClick: (() -> Unit)? = null,
    onReplyClick: ((ReplyItem) -> Unit)? = null,
    onUserClick: (Long) -> Unit,
    onOpenBilibiliLink: ((String) -> Unit)? = null,
    preferEndSideSheet: Boolean = false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    bpxVideoContextProvider: (() -> com.android.purebilibili.core.plugin.bpx.BpxComposerVideoContext?)? = null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    bpxVideoContextProvider: (() -> com.android.purebilibili.core.plugin.bpx.BpxComposerVideoContext?)? = null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    bpxVideoContextProvider: (() -> com.android.purebilibili.core.plugin.bpx.BpxComposerVideoContext?)? = null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    bpxVideoContextProvider: (() -> com.android.purebilibili.core.plugin.bpx.BpxComposerVideoContext?)? = null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    bpxVideoContextProvider: (() -> com.android.purebilibili.core.plugin.bpx.BpxComposerVideoContext?)? = null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
) {
    if (!active) return

    val subReplyState by commentViewModel.subReplyState.collectAsStateWithLifecycle()
    val effectiveVisibility = resolvePortraitCommentSheetVisibility(
        active = true,
        commentSheetVisible = visible,
        subReplyVisible = subReplyState.visible
    )
    val hostMainSheetVisible = resolvePortraitCommentHostMainSheetVisible(
        commentSheetVisible = effectiveVisibility.commentSheetVisible,
        subReplyVisible = effectiveVisibility.subReplyVisible
    )

    VideoCommentSheetHost(
        mainSheetVisible = hostMainSheetVisible,
        onDismiss = onDismiss,
        onMainSheetVisibilityProgressChange = onVisibilityProgressChange,
        commentViewModel = commentViewModel,
        aid = aid,
        upMid = upMid,
        expectedReplyCount = expectedReplyCount,
        emoteMap = emoteMap,
        maxTimestampMs = maxTimestampMs,
        onRootCommentClick = onRootCommentClick,
        onReplyClick = onReplyClick,
        onUserClick = onUserClick,
        onOpenBilibiliLink = onOpenBilibiliLink,
        pullToRefreshFromTopOnly = true,
        preferEndSideSheet = preferEndSideSheet,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        bpxVideoContextProvider = bpxVideoContextProvider,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        bpxVideoContextProvider = bpxVideoContextProvider,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        bpxVideoContextProvider = bpxVideoContextProvider,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        bpxVideoContextProvider = bpxVideoContextProvider,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        bpxVideoContextProvider = bpxVideoContextProvider,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    )
}
