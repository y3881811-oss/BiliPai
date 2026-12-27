package com.android.purebilibili.navigation3

import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.spring
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.core.ui.motion.softLandingSpring
=======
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.GraphicsLayerScope
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.unit.dp
import kotlin.math.min

/** 支点固定在远离入口的一侧，邻项的受力方向不随展开/返回阶段翻转。 */
internal fun controlNeighborPressurePivot(direction: Float): Float = when {
    direction > 0f -> 1f
    direction < 0f -> 0f
    else -> 0.5f
}

internal fun controlNeighborPressureDisplacement(pressure: Float, axisSize: Float, maxTravel: Float): Float =
    pressure * min(axisSize * 0.08f, maxTravel)

/** 玻璃、MD3 和 Miuix 使用同一受力模型，不改变组件槽位与系统来源几何。 */
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
internal fun GraphicsLayerScope.applyControlNeighborPressure(pressure: Float, direction: Offset) {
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
internal fun GraphicsLayerScope.applyControlNeighborPressure(
    pressure: Float,
    direction: Offset,
    maxTravelDp: Float = 6f,
) {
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
    val landing = direction == Offset.Zero
    if (landing) {
        // 落点自身短暂收紧，保持中心与返回落点对齐。
        scaleX = 1f - pressure * 0.025f
        scaleY = scaleX
        translationX = 0f
        translationY = 0f
        transformOrigin = TransformOrigin.Center
        return
    }
    val horizontal = direction.x != 0f
    val axisSize = if (horizontal) size.width else size.height
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    // 长搜索框不按整条宽度压扁文字；最大压缩量与让位距离都以 dp 限定。
    val compression = min(0.08f, 8.dp.toPx() / axisSize)
    val axialScale = 1f - pressure * compression
    val transverseScale = 1f + pressure * compression * 0.45f
    scaleX = if (horizontal) axialScale else transverseScale
    scaleY = if (horizontal) transverseScale else axialScale
    val displacement = controlNeighborPressureDisplacement(pressure, axisSize, 6.dp.toPx())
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
    if (axisSize <= 1f) return
    // 长搜索框不按整条宽度压扁文字；最大压缩量与让位距离都以 dp 限定。
    val compression = min(0.08f, 8.dp.toPx() / axisSize)
    val axialScale = (1f - pressure * compression).coerceIn(0.88f, 1.08f)
    val transverseScale = (1f + pressure * compression * 0.45f).coerceIn(0.92f, 1.08f)
    scaleX = if (horizontal) axialScale else transverseScale
    scaleY = if (horizontal) transverseScale else axialScale
    val displacement = controlNeighborPressureDisplacement(pressure, axisSize, maxTravelDp.dp.toPx())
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
    translationX = direction.x * displacement
    translationY = direction.y * displacement
    transformOrigin = TransformOrigin(
        controlNeighborPressurePivot(direction.x),
        controlNeighborPressurePivot(direction.y),
    )
}

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
/** 加载受力时不越过目标；释放时允许轻微反向形变，再衰减回到平衡位置。 */
internal fun controlNeighborPressureSpring(loading: Boolean): SpringSpec<Float> =
    if (loading) spring(dampingRatio = 1f, stiffness = 700f) else softLandingSpring()
=======
/** 邻项加载与释放均采用临界阻尼，归位后不产生额外回弹。 */
internal fun controlNeighborPressureSpring(loading: Boolean): SpringSpec<Float> =
    if (loading) spring(dampingRatio = 1f, stiffness = 700f) else spring(dampingRatio = 1f, stiffness = 420f)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
/** 邻项加载与释放均采用临界阻尼，归位后不产生额外回弹。 */
internal fun controlNeighborPressureSpring(loading: Boolean): SpringSpec<Float> =
    if (loading) spring(dampingRatio = 1f, stiffness = 700f) else spring(dampingRatio = 1f, stiffness = 420f)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
/** 邻项加载与释放均采用临界阻尼，归位后不产生额外回弹。 */
internal fun controlNeighborPressureSpring(loading: Boolean): SpringSpec<Float> =
    if (loading) spring(dampingRatio = 1f, stiffness = 700f) else spring(dampingRatio = 1f, stiffness = 420f)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
/** 邻项加载与释放均采用临界阻尼，归位后不产生额外回弹。 */
internal fun controlNeighborPressureSpring(loading: Boolean): SpringSpec<Float> =
    if (loading) spring(dampingRatio = 1f, stiffness = 700f) else spring(dampingRatio = 1f, stiffness = 420f)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
/** 邻项加载与释放均采用临界阻尼，归位后不产生额外回弹。 */
internal fun controlNeighborPressureSpring(loading: Boolean): SpringSpec<Float> =
    if (loading) spring(dampingRatio = 1f, stiffness = 700f) else spring(dampingRatio = 1f, stiffness = 420f)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
/** 邻项加载与释放均采用临界阻尼，归位后不产生额外回弹。 */
internal fun controlNeighborPressureSpring(loading: Boolean): SpringSpec<Float> =
    if (loading) spring(dampingRatio = 1f, stiffness = 700f) else spring(dampingRatio = 1f, stiffness = 420f)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
