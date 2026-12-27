package com.android.purebilibili.feature.home

import androidx.compose.animation.AnimatedVisibility
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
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
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.runtime.mutableFloatStateOf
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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.ui.graphics.graphicsLayer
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
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.zIndex
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.android.purebilibili.R
import com.android.purebilibili.core.store.SettingsManager
import com.android.purebilibili.core.ui.AppAlertDialog
import com.android.purebilibili.core.ui.AppContentColors
import com.android.purebilibili.core.ui.AppHapticScene
import com.android.purebilibili.core.ui.AppSemanticIconFamily
import com.android.purebilibili.core.ui.AppShapes
import com.android.purebilibili.core.ui.AppSpacingTokens
import com.android.purebilibili.core.ui.AppStatusPillBus
import com.android.purebilibili.core.ui.AppSurfaceTokens
import com.android.purebilibili.core.ui.ContainerLevel
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.ui.LocalComponentMotionEnabled
import com.android.purebilibili.core.ui.LocalSystemReduceMotion
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.ui.LocalComponentMotionEnabled
import com.android.purebilibili.core.ui.LocalSystemReduceMotion
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.ui.LocalComponentMotionEnabled
import com.android.purebilibili.core.ui.LocalSystemReduceMotion
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.ui.LocalComponentMotionEnabled
import com.android.purebilibili.core.ui.LocalSystemReduceMotion
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.ui.LocalComponentMotionEnabled
import com.android.purebilibili.core.ui.LocalSystemReduceMotion
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.LocalComponentMotionEnabled
import com.android.purebilibili.core.ui.LocalSystemReduceMotion
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.ui.isAppInDarkTheme
import com.android.purebilibili.feature.settings.AppThemeMode
import com.android.purebilibili.core.ui.blur.BlurSurfaceType
import com.android.purebilibili.core.ui.blur.LocalAppGlassContainer
import com.android.purebilibili.core.ui.blur.unifiedBlur
import com.android.purebilibili.core.ui.components.AppFilterChip
import com.android.purebilibili.core.ui.components.AppIcon
import com.android.purebilibili.core.ui.components.AppIconButton
import com.android.purebilibili.core.ui.components.AppSurface
import com.android.purebilibili.core.ui.components.AppSwitch
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.ui.components.AppTextButton
import com.android.purebilibili.core.ui.components.appActionClickable
import com.android.purebilibili.core.ui.currentAppSemanticIconFamily
import com.android.purebilibili.core.ui.rememberAppChevronForwardIcon
import com.android.purebilibili.core.ui.rememberAppClearIcon
import com.android.purebilibili.core.ui.rememberAppHapticFeedback
import com.android.purebilibili.core.ui.rememberAppPhosphorIconOrNull
import com.android.purebilibili.feature.home.components.LiquidGlassTuning
import com.android.purebilibili.feature.home.components.biliPaiFloatingDockShell
import com.android.purebilibili.feature.home.components.resolveFloatingDockGeometryScale
import dev.chrisbanes.haze.HazeState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import top.yukonga.miuix.kmp.blur.Backdrop
import java.time.LocalDateTime
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD

private const val SLEEP_REMINDER_AUTO_DISMISS_DELAY_MS = 8_000L
=======
import com.android.purebilibili.core.ui.AppDialogAction
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.ui.AppDialogAction
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.ui.AppDialogAction
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.ui.AppDialogAction
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.ui.AppDialogAction
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.AppDialogAction
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

/** 首页深夜睡眠提醒浮条与设置弹窗宿主，状态变化局限在独立组合范围。 */
@Composable
internal fun HomeSleepReminderHost(
    visibleInChrome: Boolean,
    listTopPadding: Dp,
    isLiquidGlassEnabled: Boolean,
    isHeaderBlurEnabled: Boolean,
    isBottomBarBlurEnabled: Boolean,
    backdrop: Backdrop?,
    hazeState: HazeState?,
    liquidGlassTuning: LiquidGlassTuning,
    bannerVisibleState: MutableState<Boolean>,
    bannerHeightPxState: MutableIntState,
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val config by remember(context) {
        SettingsManager.getSleepReminderConfig(context)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    }.collectAsStateWithLifecycle(initialValue = SleepReminderConfig())
=======
    }.collectAsStateWithLifecycle(initialValue = SleepReminderConfig(enabled = false))
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    }.collectAsStateWithLifecycle(initialValue = SleepReminderConfig(enabled = false))
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    }.collectAsStateWithLifecycle(initialValue = SleepReminderConfig(enabled = false))
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    }.collectAsStateWithLifecycle(initialValue = SleepReminderConfig(enabled = false))
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    }.collectAsStateWithLifecycle(initialValue = SleepReminderConfig(enabled = false))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    }.collectAsStateWithLifecycle(initialValue = SleepReminderConfig(enabled = false))
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    var clockMinuteTick by remember { mutableIntStateOf(0) }
    LaunchedEffect(visibleInChrome, config.enabled, config.bedtimeMinutesOfDay) {
        if (!visibleInChrome || !config.enabled) return@LaunchedEffect
        while (true) {
            delay(60_000L)
            clockMinuteTick++
        }
    }
    var showSettingsDialog by remember { mutableStateOf(false) }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    var autoDismissedInSession by rememberSaveable { mutableStateOf(false) }
    val isDarkTheme = isAppInDarkTheme()
    val shouldShowBanner = remember(visibleInChrome, autoDismissedInSession, config, clockMinuteTick) {
        visibleInChrome && !autoDismissedInSession &&
            shouldShowHomeSleepReminderBanner(config, LocalDateTime.now())
    }
    LaunchedEffect(shouldShowBanner, showSettingsDialog, config.bedtimeMinutesOfDay, config.dismissedNightKey) {
        if (!shouldShowBanner || showSettingsDialog) return@LaunchedEffect
        delay(SLEEP_REMINDER_AUTO_DISMISS_DELAY_MS)
        autoDismissedInSession = true
    }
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
    var hiddenNight by rememberSaveable { mutableStateOf("") }
    val isDarkTheme = isAppInDarkTheme()
    val now = remember(visibleInChrome, config, clockMinuteTick) { LocalDateTime.now() }
    val nightKey = resolveSleepReminderNightKey(now)
    val shouldShowBanner = visibleInChrome && hiddenNight != nightKey &&
        shouldShowHomeSleepReminderBanner(config, now)
    val animate = LocalComponentMotionEnabled.current && !LocalSystemReduceMotion.current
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
    val bannerVisibility = remember { MutableTransitionState(false) }
    bannerVisibility.targetState = shouldShowBanner
    val bannerActive = bannerVisibility.currentState || bannerVisibility.targetState
    LaunchedEffect(bannerActive) {
        bannerVisibleState.value = bannerActive
        if (!bannerActive) {
            bannerHeightPxState.intValue = 0
        }
    }
    DisposableEffect(Unit) {
        onDispose {
            bannerVisibleState.value = false
            bannerHeightPxState.intValue = 0
        }
    }
    val overlayMotionSpec = remember { resolveHomeOverlayMotionSpec() }
    val overlayChromeColors = rememberHomeGlassChromeColors(
        glassEnabled = isLiquidGlassEnabled,
        blurEnabled = isHeaderBlurEnabled || isBottomBarBlurEnabled,
    )
    val refreshTipAppearance = remember(isLiquidGlassEnabled, isHeaderBlurEnabled, isBottomBarBlurEnabled) {
        resolveHomeRefreshTipAppearance(
            liquidGlassEnabled = isLiquidGlassEnabled,
            blurEnabled = isHeaderBlurEnabled || isBottomBarBlurEnabled,
        )
    }

    val dismissForTonight: () -> Unit = {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val nightKey = resolveSleepReminderNightKey(LocalDateTime.now())
=======
        hiddenNight = nightKey
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        hiddenNight = nightKey
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        hiddenNight = nightKey
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        hiddenNight = nightKey
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        hiddenNight = nightKey
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        hiddenNight = nightKey
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        scope.launch {
            SettingsManager.dismissSleepReminderForNight(context, nightKey)
        }
    }
    val switchToDarkMode: () -> Unit = {
        scope.launch {
            SettingsManager.setThemeMode(context, AppThemeMode.DARK)
            AppStatusPillBus.showOrToast(
                context,
                context.getString(R.string.w8h_sleep_reminder_switched_dark_toast),
            )
        }
    }

    AnimatedVisibility(
        visibleState = bannerVisibility,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        enter = fadeIn(animationSpec = tween(overlayMotionSpec.refreshTipEnterFadeDurationMillis)) +
=======
        enter = if (!animate) EnterTransition.None else fadeIn(animationSpec = tween(overlayMotionSpec.refreshTipEnterFadeDurationMillis)) +
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        enter = if (!animate) EnterTransition.None else fadeIn(animationSpec = tween(overlayMotionSpec.refreshTipEnterFadeDurationMillis)) +
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        enter = if (!animate) EnterTransition.None else fadeIn(animationSpec = tween(overlayMotionSpec.refreshTipEnterFadeDurationMillis)) +
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        enter = if (!animate) EnterTransition.None else fadeIn(animationSpec = tween(overlayMotionSpec.refreshTipEnterFadeDurationMillis)) +
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        enter = if (!animate) EnterTransition.None else fadeIn(animationSpec = tween(overlayMotionSpec.refreshTipEnterFadeDurationMillis)) +
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        enter = if (!animate) EnterTransition.None else fadeIn(animationSpec = tween(overlayMotionSpec.refreshTipEnterFadeDurationMillis)) +
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            slideInVertically(
                animationSpec = tween(overlayMotionSpec.refreshTipSlideDurationMillis),
                initialOffsetY = { -it },
            ),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        exit = fadeOut(animationSpec = tween(overlayMotionSpec.refreshTipExitFadeDurationMillis)) +
=======
        exit = if (!animate) ExitTransition.None else fadeOut(animationSpec = tween(overlayMotionSpec.refreshTipExitFadeDurationMillis)) +
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        exit = if (!animate) ExitTransition.None else fadeOut(animationSpec = tween(overlayMotionSpec.refreshTipExitFadeDurationMillis)) +
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        exit = if (!animate) ExitTransition.None else fadeOut(animationSpec = tween(overlayMotionSpec.refreshTipExitFadeDurationMillis)) +
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        exit = if (!animate) ExitTransition.None else fadeOut(animationSpec = tween(overlayMotionSpec.refreshTipExitFadeDurationMillis)) +
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        exit = if (!animate) ExitTransition.None else fadeOut(animationSpec = tween(overlayMotionSpec.refreshTipExitFadeDurationMillis)) +
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        exit = if (!animate) ExitTransition.None else fadeOut(animationSpec = tween(overlayMotionSpec.refreshTipExitFadeDurationMillis)) +
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            slideOutVertically(
                animationSpec = tween(overlayMotionSpec.refreshTipSlideDurationMillis),
                targetOffsetY = { -it },
            ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                top = (listTopPadding - 4.dp).coerceAtLeast(0.dp),
                start = AppSpacingTokens.Medium,
                end = AppSpacingTokens.Medium,
            )
            .zIndex(95f),
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.TopCenter,
        ) {
            HomeSleepReminderBanner(
                config = config,
                usePlainSurface = refreshTipAppearance.surfaceStyle == HomeRefreshTipSurfaceStyle.PLAIN,
                containerColor = if (refreshTipAppearance.surfaceStyle == HomeRefreshTipSurfaceStyle.PLAIN) {
                    MaterialTheme.colorScheme.surfaceContainerHigh
                } else {
                    overlayChromeColors.containerColor
                },
                borderColor = overlayChromeColors.borderColor,
                borderWidthDp = refreshTipAppearance.borderWidthDp,
                tonalElevationDp = refreshTipAppearance.tonalElevationDp,
                shadowElevationDp = maxOf(refreshTipAppearance.shadowElevationDp, 4f),
                backdrop = backdrop,
                hazeState = hazeState,
                blurEnabled = isHeaderBlurEnabled || isBottomBarBlurEnabled,
                liquidGlassTuning = liquidGlassTuning,
                onHeightChanged = { bannerHeightPxState.intValue = it },
                onClick = { showSettingsDialog = true },
                onDismiss = dismissForTonight,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                countdownActive = shouldShowBanner && !showSettingsDialog,
                onTimeout = { hiddenNight = nightKey },
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                countdownActive = shouldShowBanner && !showSettingsDialog,
                onTimeout = { hiddenNight = nightKey },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                countdownActive = shouldShowBanner && !showSettingsDialog,
                onTimeout = { hiddenNight = nightKey },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                countdownActive = shouldShowBanner && !showSettingsDialog,
                onTimeout = { hiddenNight = nightKey },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                countdownActive = shouldShowBanner && !showSettingsDialog,
                onTimeout = { hiddenNight = nightKey },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                countdownActive = shouldShowBanner && !showSettingsDialog,
                onTimeout = { hiddenNight = nightKey },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                onSwitchToDarkMode = if (!isDarkTheme) switchToDarkMode else null,
            )
        }
    }

    if (showSettingsDialog) {
        HomeSleepReminderDialog(
            config = config,
            onDismissRequest = { showSettingsDialog = false },
            onSave = { enabled, bedtimeMinutes ->
                scope.launch {
                    SettingsManager.setSleepReminderEnabled(context, enabled)
                    SettingsManager.setSleepReminderBedtimeMinutes(context, bedtimeMinutes)
                    if (enabled) {
                        SettingsManager.dismissSleepReminderForNight(context, "")
                    }
                    showSettingsDialog = false
                }
            },
            onDismissTonight = {
                dismissForTonight()
                showSettingsDialog = false
            },
            onSwitchToDarkMode = if (!isDarkTheme) switchToDarkMode else null,
        )
    }
}

@Composable
private fun HomeSleepReminderBanner(
    config: SleepReminderConfig,
    usePlainSurface: Boolean,
    containerColor: androidx.compose.ui.graphics.Color,
    borderColor: androidx.compose.ui.graphics.Color,
    borderWidthDp: Float,
    tonalElevationDp: Float,
    shadowElevationDp: Float,
    backdrop: Backdrop?,
    hazeState: HazeState?,
    blurEnabled: Boolean,
    liquidGlassTuning: LiquidGlassTuning,
    onHeightChanged: (Int) -> Unit,
    onClick: () -> Unit,
    onDismiss: () -> Unit,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    onSwitchToDarkMode: (() -> Unit)? = null,
) {
    val haptics = rememberAppHapticFeedback(AppHapticScene.CONTROLS)
    var dragOffsetX by remember { mutableFloatStateOf(0f) }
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
    countdownActive: Boolean,
    onTimeout: () -> Unit,
    onSwitchToDarkMode: (() -> Unit)? = null,
) {
    val haptics = rememberAppHapticFeedback(AppHapticScene.CONTROLS)
    val motion = remember { SleepReminderMotion() }
    val countdown = rememberSleepReminderCountdown(countdownActive, motion, onTimeout)
    val dismiss: () -> Unit = {
        if (countdownActive) {
            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
            onDismiss()
        }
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
    val phosphorChevron = rememberAppPhosphorIconOrNull("KeyboardArrowRight")
    val useMiuixChevron = phosphorChevron == null && currentAppSemanticIconFamily() == AppSemanticIconFamily.MIUIX
    val shape = AppShapes.container(ContainerLevel.Pill)
    val compactHint = if (config.bedtimeMinutesOfDay >= 0) {
        formatSleepReminderTime(config.bedtimeMinutesOfDay)
    } else {
        stringResource(R.string.w8h_sleep_reminder_subtitle)
    }
    val bannerContent: @Composable () -> Unit = {
        Row(
            modifier = Modifier
                .wrapContentWidth()
                .widthIn(min = 210.dp, max = 356.dp)
                .padding(start = 14.dp, top = 6.dp, bottom = 6.dp, end = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(
                modifier = Modifier.weight(1f, fill = false),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp),
            ) {
                AppText(
                    text = stringResource(R.string.w8h_sleep_reminder_title),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = AppContentColors.primaryText(),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f, fill = false),
                )
                if (onSwitchToDarkMode == null) {
                    AppText(
                        text = "· $compactHint",
                        style = MaterialTheme.typography.labelSmall,
                        color = AppContentColors.secondaryText(),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            Spacer(modifier = Modifier.width(6.dp))
            if (onSwitchToDarkMode != null) {
                AppSurface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.16f),
                    modifier = Modifier
                        .clip(CircleShape)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        .appActionClickable {
=======
                        .appActionClickable(enabled = countdownActive) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                        .appActionClickable(enabled = countdownActive) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                        .appActionClickable(enabled = countdownActive) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        .appActionClickable(enabled = countdownActive) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        .appActionClickable(enabled = countdownActive) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        .appActionClickable(enabled = countdownActive) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            onSwitchToDarkMode()
                        },
                ) {
                    AppText(
                        text = stringResource(R.string.w8h_sleep_reminder_switch_dark),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    )
                }
                Spacer(modifier = Modifier.width(2.dp))
            } else {
                AppIcon(
                    imageVector = rememberAppChevronForwardIcon(),
                    contentDescription = null,
                    tint = AppContentColors.secondaryText(),
                    modifier = if (useMiuixChevron) Modifier.size(width = 8.dp, height = 13.dp) else Modifier.size(14.dp),
                )
            }
            AppIconButton(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                onClick = {
                    haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    onDismiss()
                },
                modifier = Modifier.size(24.dp),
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
                onClick = dismiss,
                enabled = countdownActive,
                modifier = Modifier
                    .size(28.dp)
                    .sleepReminderCountdownRing(countdown, AppContentColors.primaryText()),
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
            ) {
                AppIcon(
                    imageVector = rememberAppClearIcon(),
                    contentDescription = stringResource(R.string.w8h_sleep_reminder_close_cd),
                    tint = AppContentColors.secondaryText(),
                    modifier = Modifier.size(13.dp),
                )
            }
        }
    }

    Box(
        modifier = Modifier
            .wrapContentWidth()
            .widthIn(min = 210.dp, max = 356.dp)
            .onSizeChanged { onHeightChanged(it.height) }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            .graphicsLayer { translationX = dragOffsetX }
            .pointerInput(onDismiss) {
                detectHorizontalDragGestures(
                    onDragEnd = {
                        if (kotlin.math.abs(dragOffsetX) > 120f) {
                            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            onDismiss()
                        } else {
                            dragOffsetX = 0f
                        }
                    },
                    onDragCancel = { dragOffsetX = 0f },
                ) { change, dragAmount ->
                    change.consume()
                    dragOffsetX += dragAmount
                }
            },
=======
            .sleepReminderSwipeUp(motion, dismiss)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            .sleepReminderSwipeUp(motion, dismiss)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            .sleepReminderSwipeUp(motion, dismiss)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            .sleepReminderSwipeUp(motion, dismiss)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            .sleepReminderSwipeUp(motion, dismiss)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            .sleepReminderSwipeUp(motion, dismiss)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    ) {
        if (backdrop != null) {
            CompositionLocalProvider(LocalAppGlassContainer provides null) {
                Box(
                    modifier = Modifier
                        .wrapContentWidth()
                        .biliPaiFloatingDockShell(
                            backdrop = backdrop,
                            shape = shape,
                            containerColor = AppSurfaceTokens.cardContainer(),
                            pressProgress = 0f,
                            lensIntensity = resolveFloatingDockGeometryScale(56f),
                            liquidGlassTuning = liquidGlassTuning,
                        )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        .appActionClickable {
=======
                        .appActionClickable(enabled = countdownActive) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                        .appActionClickable(enabled = countdownActive) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                        .appActionClickable(enabled = countdownActive) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        .appActionClickable(enabled = countdownActive) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        .appActionClickable(enabled = countdownActive) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        .appActionClickable(enabled = countdownActive) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            onClick()
                        },
                ) {
                    bannerContent()
                }
            }
        } else {
            val hazeModifier = if (blurEnabled && hazeState != null) {
                Modifier
                    .clip(shape)
                    .unifiedBlur(
                        hazeState = hazeState,
                        shape = shape,
                        surfaceType = BlurSurfaceType.BOTTOM_BAR,
                    )
            } else Modifier
            AppSurface(
                shape = shape,
                color = containerColor,
                border = if (!usePlainSurface && borderWidthDp > 0f) {
                    BorderStroke(borderWidthDp.dp, borderColor)
                } else null,
                tonalElevation = tonalElevationDp.dp,
                shadowElevation = shadowElevationDp.dp,
                modifier = Modifier
                    .wrapContentWidth()
                    .then(hazeModifier)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    .appActionClickable {
=======
                    .appActionClickable(enabled = countdownActive) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    .appActionClickable(enabled = countdownActive) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    .appActionClickable(enabled = countdownActive) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    .appActionClickable(enabled = countdownActive) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    .appActionClickable(enabled = countdownActive) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    .appActionClickable(enabled = countdownActive) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onClick()
                    },
                content = bannerContent,
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun HomeSleepReminderDialog(
    config: SleepReminderConfig,
    onDismissRequest: () -> Unit,
    onSave: (enabled: Boolean, bedtimeMinutes: Int) -> Unit,
    onDismissTonight: () -> Unit,
    showDismissTonightButton: Boolean = true,
    onPreviewBanner: (() -> Unit)? = null,
    onSwitchToDarkMode: (() -> Unit)? = null,
) {
    var enabled by remember(config.enabled) { mutableStateOf(config.enabled) }
    var selectedMinutes by remember(config.bedtimeMinutesOfDay) { mutableIntStateOf(config.bedtimeMinutesOfDay) }

    AppAlertDialog(
        onDismissRequest = onDismissRequest,
        title = {
            AppText(
                text = stringResource(R.string.w8h_sleep_reminder_dialog_title),
                color = AppContentColors.primaryText(),
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        AppText(
                            text = stringResource(R.string.w8h_sleep_reminder_enable_label),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium,
                            color = AppContentColors.primaryText(),
                            textAlign = TextAlign.Start,
                        )
                        AppText(
                            text = stringResource(R.string.w8h_sleep_reminder_enable_sub),
                            style = MaterialTheme.typography.bodySmall,
                            color = AppContentColors.secondaryText(),
                            textAlign = TextAlign.Start,
                        )
                    }
                    AppSwitch(
                        checked = enabled,
                        onCheckedChange = { enabled = it },
                    )
                }

                if (enabled) {
                    AppText(
                        text = stringResource(R.string.w8h_sleep_reminder_time_label),
                        style = MaterialTheme.typography.labelLarge,
                        color = AppContentColors.secondaryText(),
                        textAlign = TextAlign.Start,
                    )
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        SLEEP_REMINDER_PRESET_MINUTES.forEach { preset ->
                            val label = if (preset < 0) {
                                stringResource(R.string.w8h_sleep_reminder_auto)
                            } else {
                                formatSleepReminderTime(preset)
                            }
                            AppFilterChip(
                                selected = selectedMinutes == preset,
                                onClick = { selectedMinutes = preset },
                                label = { AppText(label) },
                            )
                        }
                    }
                }
                if (onPreviewBanner != null || onSwitchToDarkMode != null) {
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        if (onSwitchToDarkMode != null) {
                            AppTextButton(onClick = onSwitchToDarkMode) {
                                AppText(stringResource(R.string.w8h_sleep_reminder_switch_dark))
                            }
                        }
                        if (onPreviewBanner != null) {
                            AppTextButton(onClick = onPreviewBanner) {
                                AppText(stringResource(R.string.w8h_sleep_reminder_preview_action))
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            AppTextButton(onClick = { onSave(enabled, selectedMinutes) }) {
=======
            AppDialogAction(onClick = { onSave(enabled, selectedMinutes) }) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            AppDialogAction(onClick = { onSave(enabled, selectedMinutes) }) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            AppDialogAction(onClick = { onSave(enabled, selectedMinutes) }) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            AppDialogAction(onClick = { onSave(enabled, selectedMinutes) }) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            AppDialogAction(onClick = { onSave(enabled, selectedMinutes) }) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            AppDialogAction(onClick = { onSave(enabled, selectedMinutes) }) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                AppText(stringResource(R.string.w8h_confirm))
            }
        },
        dismissButton = {
            if (showDismissTonightButton) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                AppTextButton(onClick = onDismissTonight) {
                    AppText(stringResource(R.string.w8h_sleep_reminder_dismiss_tonight))
                }
            } else {
                AppTextButton(onClick = onDismissRequest) {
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
                AppDialogAction(onClick = onDismissTonight) {
                    AppText(stringResource(R.string.w8h_sleep_reminder_dismiss_tonight))
                }
            } else {
                AppDialogAction(onClick = onDismissRequest) {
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
                    AppText(stringResource(android.R.string.cancel))
                }
            }
        },
    )
}

/** 供设置页在白天实时预览首页深夜睡眠提醒浮条效果。 */
@Composable
internal fun HomeSleepReminderBannerPreviewDialog(
    config: SleepReminderConfig,
    onDismissRequest: () -> Unit,
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val isDarkTheme = isAppInDarkTheme()
    val switchToDarkMode: (() -> Unit)? = if (!isDarkTheme) {
        {
            scope.launch {
                SettingsManager.setThemeMode(context, AppThemeMode.DARK)
                AppStatusPillBus.showOrToast(
                    context,
                    context.getString(R.string.w8h_sleep_reminder_switched_dark_toast),
                )
            }
        }
    } else null
    Dialog(
        onDismissRequest = onDismissRequest,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false,
        ),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(androidx.compose.foundation.layout.WindowInsets.safeDrawing)
                .imePadding()
                .pointerInput(onDismissRequest) {
                    detectTapGestures { onDismissRequest() }
                }
                .padding(horizontal = AppSpacingTokens.Medium, vertical = AppSpacingTokens.Large),
            contentAlignment = Alignment.TopCenter,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .pointerInput(Unit) { detectTapGestures { } },
                verticalArrangement = Arrangement.spacedBy(AppSpacingTokens.Small),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                HomeSleepReminderBanner(
                    config = config,
                    usePlainSurface = true,
                    containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                    borderColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f),
                    borderWidthDp = 0f,
                    tonalElevationDp = 1f,
                    shadowElevationDp = 4f,
                    backdrop = null,
                    hazeState = null,
                    blurEnabled = false,
                    liquidGlassTuning = com.android.purebilibili.feature.home.components.LocalLiquidGlassRenderConfig.current.tuning,
                    onHeightChanged = {},
                    onClick = onDismissRequest,
                    onDismiss = onDismissRequest,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                    countdownActive = true,
                    onTimeout = onDismissRequest,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    countdownActive = true,
                    onTimeout = onDismissRequest,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    countdownActive = true,
                    onTimeout = onDismissRequest,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    countdownActive = true,
                    onTimeout = onDismissRequest,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    countdownActive = true,
                    onTimeout = onDismissRequest,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    countdownActive = true,
                    onTimeout = onDismissRequest,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    onSwitchToDarkMode = switchToDarkMode,
                )
                AppText(
                    text = stringResource(R.string.w8h_sleep_reminder_preview_hint),
                    style = MaterialTheme.typography.bodySmall,
                    color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.85f),
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}
