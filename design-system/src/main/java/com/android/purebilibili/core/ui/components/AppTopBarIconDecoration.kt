package com.android.purebilibili.core.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import top.yukonga.miuix.kmp.blur.Backdrop

/** The app supplies its glass material; the design system owns placement and scope. */
interface AppTopBarIconDecorator {
    @Composable
    fun Render(modifier: Modifier, enabled: Boolean, content: @Composable (Modifier) -> Unit)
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
    fun RenderCapsule(modifier: Modifier, enabled: Boolean, content: @Composable (Modifier) -> Unit) {
        content(modifier)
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
}

val LocalAppTopBarIconDecorator = staticCompositionLocalOf<AppTopBarIconDecorator?> { null }
val LocalAppTopBarIconDecorationEnabled = staticCompositionLocalOf { false }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
/** 仅在 `AppTopBar` 的 `navigationIcon` 槽位内为 true，供单图标返回钮自动升级为带父页标签的液态返回胶囊。 */
val LocalAppTopBarNavBackAutoCapsuleActive = staticCompositionLocalOf { false }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
/** 仅在 `AppTopBar` 的 `navigationIcon` 槽位内为 true，供单图标返回钮自动升级为带父页标签的液态返回胶囊。 */
val LocalAppTopBarNavBackAutoCapsuleActive = staticCompositionLocalOf { false }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
/** 仅在 `AppTopBar` 的 `navigationIcon` 槽位内为 true，供单图标返回钮自动升级为带父页标签的液态返回胶囊。 */
val LocalAppTopBarNavBackAutoCapsuleActive = staticCompositionLocalOf { false }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
/** 仅在 `AppTopBar` 的 `navigationIcon` 槽位内为 true，供单图标返回钮自动升级为带父页标签的液态返回胶囊。 */
val LocalAppTopBarNavBackAutoCapsuleActive = staticCompositionLocalOf { false }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
/** 仅在 `AppTopBar` 的 `navigationIcon` 槽位内为 true，供单图标返回钮自动升级为带父页标签的液态返回胶囊。 */
val LocalAppTopBarNavBackAutoCapsuleActive = staticCompositionLocalOf { false }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
/** 仅在 `AppTopBar` 的 `navigationIcon` 槽位内为 true，供单图标返回钮自动升级为带父页标签的液态返回胶囊。 */
val LocalAppTopBarNavBackAutoCapsuleActive = staticCompositionLocalOf { false }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
/** 图标下方实际顶栏容器的遮色，独立于底层内容录制。 */
val LocalAppTopBarSurfaceColor = staticCompositionLocalOf { androidx.compose.ui.graphics.Color.Transparent }

val LocalAppTopBarIconBackdrop = staticCompositionLocalOf<Backdrop?> { null }

/** True only when the surrounding decorator actually drew a glass material. */
val LocalAppIconButtonGlassSurfaceProvided = staticCompositionLocalOf { false }
