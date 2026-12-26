package com.android.purebilibili.core.ui

import androidx.compose.runtime.Composable
import androidx.navigationevent.NavigationEventInfo
import androidx.navigationevent.compose.NavigationBackHandler
import androidx.navigationevent.compose.rememberNavigationEventState

@Composable
internal fun LocalNavigationBackHandler(
    enabled: Boolean,
    onBackCompleted: () -> Unit,
) {
<<<<<<< HEAD
=======
    com.android.purebilibili.navigation3.SuppressPageFreeDragReturn(enabled)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
    val state = rememberNavigationEventState(NavigationEventInfo.None)
    NavigationBackHandler(
        state = state,
        isBackEnabled = enabled,
        onBackCompleted = onBackCompleted,
    )
}
