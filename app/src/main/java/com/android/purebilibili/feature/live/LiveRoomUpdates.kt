package com.android.purebilibili.feature.live

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map

/** 高频列表在自己的内容边界订阅，不使播放器和导航外壳读取列表值。 */
@Composable
internal fun <T> LiveRoomUpdates(
    updates: StateFlow<T>,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    content: @Composable (T) -> Unit,
) {
    key(updates) {
        val value by updates.collectAsStateWithLifecycle()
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
    subscribed: Boolean = true,
    content: @Composable (T) -> Unit,
) {
    key(updates) {
        // Pager 保留邻页布局，隐藏页只取快照，重新选中时从 StateFlow 当前值继续。
        val value = if (subscribed) updates.collectAsStateWithLifecycle().value else updates.value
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
        content(value)
    }
}

/** 标签与切换按钮只订阅数量；同数量的内容更新留在 SC 列表内部。 */
@Composable
internal fun <T> LiveRoomCountUpdates(
    updates: StateFlow<List<T>>,
    content: @Composable (Int) -> Unit,
) {
    key(updates) {
        val counts = remember(updates) { updates.map { it.size }.distinctUntilChanged() }
        val count by counts.collectAsStateWithLifecycle(initialValue = updates.value.size)
        content(count)
    }
}
