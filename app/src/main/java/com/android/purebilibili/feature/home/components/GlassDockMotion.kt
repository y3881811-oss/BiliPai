package com.android.purebilibili.feature.home.components

import androidx.compose.animation.core.SpringSpec
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.android.purebilibili.core.store.home.GlassMotionStyle
import com.android.purebilibili.core.store.home.LiquidGlassSettingsStore
import com.android.purebilibili.core.ui.motion.GlassMorphSprings

/** 仅真实玻璃入口订阅；关闭玻璃及皮肤外壳不读取玻璃专属参数。 */
@Composable
internal fun rememberGlassDockMotionStyle(enabled: Boolean): GlassMotionStyle {
    if (!enabled) return GlassMotionStyle.STANDARD
    val context = LocalContext.current
    val flow = remember(context) { LiquidGlassSettingsStore.observeDockMotionStyle(context) }
    val style by flow.collectAsStateWithLifecycle(initialValue = GlassMotionStyle.STANDARD)
    return style
}

/** 展开更轻，回收更沉稳；同一几何事务共用一个弹簧，反向时由 Compose 保留速度。 */
internal fun <T> glassDockMorphSpring(style: GlassMotionStyle, expanding: Boolean): SpringSpec<T> =
    when (style) {
        GlassMotionStyle.STANDARD -> bottomBarSearchMorphSpring()
        GlassMotionStyle.ELASTIC ->
            (if (expanding) GlassMorphSprings.Expand else GlassMorphSprings.Return).asComposeSpring()
    }

/** 液态玻璃底栏水平轴（缩宽/展开与搜索分合）默认弹簧；非玻璃路径保持原生参数。 */
internal fun <T> glassDockHorizontalMorphSpring(
    glassEnabled: Boolean,
    style: GlassMotionStyle,
    expanding: Boolean,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
): SpringSpec<T> = if (!glassEnabled) {
    bottomBarSearchMorphSpring()
} else {
    (if (expanding) GlassMorphSprings.DockExpandX else GlassMorphSprings.DockCollapseX).asComposeSpring()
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
    visibilityThreshold: T? = null,
): SpringSpec<T> = if (!glassEnabled) {
    bottomBarSearchMorphSpring(visibilityThreshold)
} else {
    (if (expanding) GlassMorphSprings.DockExpandX else GlassMorphSprings.DockCollapseX)
        .asComposeSpring(visibilityThreshold)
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

/** 液态玻璃底栏垂直轴（播放条上浮/落槽）默认弹簧；收起略慢于水平轴，展开略快于水平轴以形成自然弧线。 */
internal fun <T> glassDockVerticalMorphSpring(
    glassEnabled: Boolean,
    style: GlassMotionStyle,
    expanding: Boolean,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
): SpringSpec<T> = if (!glassEnabled) {
    bottomBarSearchMorphSpring()
} else {
    (if (expanding) GlassMorphSprings.DockExpandY else GlassMorphSprings.DockCollapseY).asComposeSpring()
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
    visibilityThreshold: T? = null,
): SpringSpec<T> = if (!glassEnabled) {
    bottomBarSearchMorphSpring(visibilityThreshold)
} else {
    (if (expanding) GlassMorphSprings.DockExpandY else GlassMorphSprings.DockCollapseY)
        .asComposeSpring(visibilityThreshold)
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

/** 两行收为一行时先按外壳方向选节奏；同一行内再由搜索框展开方向决定。 */
internal fun linkedDockMotionExpanding(initial: LinkedDockPhase, target: LinkedDockPhase): Boolean =
    target == LinkedDockPhase.Expanded ||
        (initial != LinkedDockPhase.Expanded && (target == LinkedDockPhase.Search || target == LinkedDockPhase.Compact))
