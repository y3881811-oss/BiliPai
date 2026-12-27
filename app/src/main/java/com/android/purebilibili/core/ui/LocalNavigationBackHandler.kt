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
<<<<<<< HEAD
=======
    com.android.purebilibili.navigation3.SuppressPageFreeDragReturn(enabled)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    com.android.purebilibili.navigation3.SuppressPageFreeDragReturn(enabled)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val state = rememberNavigationEventState(NavigationEventInfo.None)
    NavigationBackHandler(
        state = state,
        isBackEnabled = enabled,
        onBackCompleted = onBackCompleted,
    )
}
