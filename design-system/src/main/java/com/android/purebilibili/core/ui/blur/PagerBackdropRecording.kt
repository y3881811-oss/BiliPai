package com.android.purebilibili.core.ui.blur

<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.foundation.pager.PagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import android.os.Build
import androidx.compose.foundation.pager.PagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.compositionLocalWithComputedDefaultOf
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember

/** 背景录制跟随实际曝光；不同于动画/后台工作门控，横滑中露出的两页仍需采样。 */
val LocalChromeBackdropRecordingAllowed = compositionLocalOf { true }

<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
/** 仅在转场暂停普通材质时覆盖。窗口、导航条目、分栏和 Pager 的曝光限制仍然生效。 */
val LocalProgressiveBackdropExposed = compositionLocalWithComputedDefaultOf {
    LocalChromeBackdropRecordingAllowed.currentValue
}

@Composable
fun chromeBackdropAllowed(progressiveTopBlur: Boolean): Boolean =
    if (progressiveTopBlur && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !LocalAppLowBlurBudgetForced.current.value) {
        LocalProgressiveBackdropExposed.current
    } else {
        LocalChromeBackdropRecordingAllowed.current
    }

<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
/**
 * 折叠瞬态暂停全屏背景采样：仅抑制全屏背景模糊重录（`drawContentToScreen = true` 与 Haze），
 * 不清空胶囊指示器等隐藏前景文字/图标捕获（`drawContentToScreen = false`），避免折叠期间选中项文字消失。
 */
val LocalFoldableChromeBackdropPaused = compositionLocalOf { false }

internal fun pagerBackdropIntersectsViewport(
    pageOffset: Int,
    pageSize: Int,
    viewportStart: Int,
    viewportEnd: Int,
): Boolean = pageSize > 0 && viewportEnd > viewportStart &&
    pageOffset < viewportEnd && pageOffset + pageSize > viewportStart

@Composable
<<<<<<< HEAD
<<<<<<< HEAD
fun rememberPagerChromeBackdropRecordingAllowed(state: PagerState, page: Int): Boolean {
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
fun rememberPagerChromeBackdropRecordingAllowed(state: PagerState, page: Int): Boolean =
    LocalChromeBackdropRecordingAllowed.current && rememberPagerBackdropExposed(state, page)

@Composable
fun rememberPagerBackdropExposed(state: PagerState, page: Int): Boolean {
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val visible by remember(state, page) {
        derivedStateOf {
            val layout = state.layoutInfo
            if (layout.visiblePagesInfo.isEmpty()) {
                // 首次测量前仅预热初始页，不能让预加载页一并开始录制。
                page == state.currentPage
            } else {
                layout.visiblePagesInfo.any {
                    it.index == page && pagerBackdropIntersectsViewport(
                        pageOffset = it.offset,
                        pageSize = layout.pageSize,
                        viewportStart = layout.viewportStartOffset,
                        viewportEnd = layout.viewportEndOffset,
                    )
                }
            }
        }
    }
<<<<<<< HEAD
<<<<<<< HEAD
    return LocalChromeBackdropRecordingAllowed.current && visible
=======
    return visible
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    return visible
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
}
