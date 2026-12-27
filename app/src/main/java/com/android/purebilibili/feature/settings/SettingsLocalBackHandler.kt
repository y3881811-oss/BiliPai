package com.android.purebilibili.feature.settings

import androidx.compose.runtime.Composable
import androidx.navigationevent.NavigationEventInfo
import androidx.navigationevent.compose.NavigationBackHandler
import androidx.navigationevent.compose.rememberNavigationEventState

/**
 * Settings 内局部返回（overlay / drill-down / 搜索态）使用 [NavigationBackHandler]。
 * 跟手预览受全局「预测性返回手势」开关控制；关闭后仍可边缘返回，松手后直接完成返回。
 */
@Composable
internal fun SettingsLocalBackHandler(
    enabled: Boolean = true,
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
    val navEventState = rememberNavigationEventState(NavigationEventInfo.None)
    NavigationBackHandler(
        state = navEventState,
        isBackEnabled = enabled,
        onBackCompleted = onBackCompleted,
    )
}
