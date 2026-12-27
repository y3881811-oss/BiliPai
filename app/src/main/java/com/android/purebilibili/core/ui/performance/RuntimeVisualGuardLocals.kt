package com.android.purebilibili.core.ui.performance

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.runtime.remember
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.runtime.remember
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.runtime.remember
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.android.purebilibili.core.ui.LocalAppThemeConfig
import com.android.purebilibili.core.ui.adaptive.MotionTier
import com.android.purebilibili.core.ui.adaptive.RuntimeVisualGuardDecision
import com.android.purebilibili.core.ui.adaptive.resolveDeviceUiProfile
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.ui.adaptive.resolveLowEndDeviceBaseline
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.ui.adaptive.resolveLowEndDeviceBaseline
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.adaptive.resolveLowEndDeviceBaseline
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.util.LocalWindowSizeClass
import com.android.purebilibili.core.util.WindowWidthSizeClass

private val NormalGuardDecision = RuntimeVisualGuardDecision(
    effectiveMotionTier = MotionTier.Normal,
    forceLowBlurBudget = false,
    downgraded = false,
    nextLastDowngradeAtMs = null,
)

/**
 * 守卫决策的分发通道。
 *
 * 值刻意是 [State] 容器而不是 [RuntimeVisualGuardDecision] 本身：CompositionLocal 的值
 * 恒定不变，provider 侧永远不会因为降级/恢复而重组整棵树；只有真正读 `.value` 的
 * 叶子（`unifiedBlur`、液态玻璃）才会失效。
 */
internal val LocalRuntimeVisualGuard = staticCompositionLocalOf<State<RuntimeVisualGuardDecision>> {
    mutableStateOf(NormalGuardDecision)
}

/** Resolve structural effect fallbacks at the rendering leaf that actually owns the effect. */
@Composable
internal fun isLowBlurBudgetForced(explicitlyForced: Boolean = false): Boolean =
    explicitlyForced || LocalRuntimeVisualGuard.current.value.forceLowBlurBudget

@Composable
internal fun ProvideRuntimeVisualGuard(
    widthSizeClass: WindowWidthSizeClass = LocalWindowSizeClass.current.widthSizeClass,
    guardEnabled: Boolean = LocalAppThemeConfig.current.runtimeVisualGuardEnabled,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val isLowEndDevice = remember(context) { resolveLowEndDeviceBaseline(context) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val isLowEndDevice = remember(context) { resolveLowEndDeviceBaseline(context) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val isLowEndDevice = remember(context) { resolveLowEndDeviceBaseline(context) }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    LaunchedEffect(context) {
        DeviceThermalMonitor.ensureStarted(context)
    }

    // 设备基线档位只能在拿到 window metrics 之后才知道，而 Tracker 是进程单例、
    // 在 Activity 之前就已加载。放在组合根注入还能让折叠屏展开/分屏自动跟随。
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    LaunchedEffect(widthSizeClass, guardEnabled) {
        AppRuntimeVisualGuardTracker.setBaseTier(
            resolveDeviceUiProfile(widthSizeClass).motionTier
        )
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    LaunchedEffect(widthSizeClass, guardEnabled, isLowEndDevice) {
        AppRuntimeVisualGuardTracker.setBaseTier(
            resolveDeviceUiProfile(
                widthSizeClass = widthSizeClass,
                isLowEndDevice = isLowEndDevice,
            ).motionTier
        )
        AppRuntimeVisualGuardTracker.setLowEndDevice(isLowEndDevice)
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        AppRuntimeVisualGuardTracker.setEnabled(guardEnabled)
    }

    val decision = AppRuntimeVisualGuardTracker.decision.collectAsStateWithLifecycle()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    CompositionLocalProvider(LocalRuntimeVisualGuard provides decision, content = content)
=======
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
    val lowBlurForcedState = androidx.compose.runtime.remember(decision) {
        androidx.compose.runtime.derivedStateOf { decision.value.forceLowBlurBudget }
    }
    CompositionLocalProvider(
        LocalRuntimeVisualGuard provides decision,
        com.android.purebilibili.core.ui.blur.LocalAppLowBlurBudgetForced provides lowBlurForcedState,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        content = content,
    )
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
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
    ) {
        com.android.purebilibili.core.ui.liquidglass.policy.ProvideGlassQualityTier(
            content = content,
        )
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
