package com.android.purebilibili.feature.video.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.android.purebilibili.core.ui.AppAlertDialog
import com.android.purebilibili.core.ui.AppContentColors
import com.android.purebilibili.core.ui.AppHapticScene
import com.android.purebilibili.core.ui.AppShapes
import com.android.purebilibili.core.ui.ContainerLevel
import com.android.purebilibili.core.ui.components.AppFilterChip
import com.android.purebilibili.core.ui.components.AppIcon
import com.android.purebilibili.core.ui.components.AppIconButton
import com.android.purebilibili.core.ui.components.AppOutlinedTextField
import com.android.purebilibili.core.ui.components.AppSurface
import com.android.purebilibili.core.ui.components.AppSwitch
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.ui.components.AppTextButton
import com.android.purebilibili.core.ui.motion.rememberSystemReduceMotion
import com.android.purebilibili.core.ui.rememberAppHapticFeedback
import com.android.purebilibili.feature.audio.player.SLEEP_TIMER_FADE_DURATION_DEFAULT_SEC
import com.android.purebilibili.feature.audio.player.SLEEP_TIMER_FADE_DURATION_MAX_SEC
import com.android.purebilibili.feature.audio.player.SLEEP_TIMER_FADE_DURATION_MIN_SEC
import com.android.purebilibili.feature.audio.player.SLEEP_TIMER_FADE_DURATION_PRESETS_SEC
import com.android.purebilibili.feature.audio.player.SLEEP_TIMER_QUICK_EXTEND_MINUTES
import com.android.purebilibili.feature.audio.player.SleepTimerFinishedEvent
import com.android.purebilibili.feature.audio.player.parseSleepTimerFadeDurationInput
<<<<<<< HEAD
<<<<<<< HEAD
import kotlinx.coroutines.delay
import androidx.compose.ui.res.stringResource
import com.android.purebilibili.R
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.feature.audio.player.resolveSleepTimerRepeatMinutes
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.delay
import androidx.compose.ui.res.stringResource
import com.android.purebilibili.R
import com.android.purebilibili.core.ui.AppDialogAction
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

/**
 * 深夜时段在定时关闭面板顶部展示的轻量一键建议。
 */
@Composable
internal fun LateNightSleepSuggestionCard(
    onEnableAfterCurrent: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val haptics = rememberAppHapticFeedback(AppHapticScene.CONTROLS)
    AppSurface(
        onClick = {
            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
            onEnableAfterCurrent()
        },
        shape = AppShapes.container(ContainerLevel.Card),
        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.68f),
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            AppIcon(
                imageVector = Icons.Outlined.DarkMode,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.size(18.dp),
            )
            Column(modifier = Modifier.weight(1f)) {
                AppText(
                    text = stringResource(R.string.w10v_wind_down_title),
                    style = com.android.purebilibili.core.ui.appSectionLabelTextStyle(),
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                )
                AppText(
                    text = stringResource(R.string.w10v_wind_down_sub),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.78f),
                )
            }
        }
    }
}

/**
 * 定时关闭结束前渐弱淡出开关行，支持点击「淡出时长」按需弹窗自定义秒数。
 */
@Composable
internal fun SleepTimerFadePreferenceRow(
    fadeEnabled: Boolean,
    onFadeEnabledChange: (Boolean) -> Unit,
    fadeDurationSec: Int = SLEEP_TIMER_FADE_DURATION_DEFAULT_SEC,
    onFadeDurationSecChange: ((Int) -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    var showDurationDialog by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Column(modifier = Modifier.weight(1f)) {
                AppText(
                    text = stringResource(R.string.w10v_sleep_fade_out_title),
                    style = MaterialTheme.typography.bodyMedium,
                    color = AppContentColors.primaryText(),
                )
                AppText(
                    text = stringResource(R.string.w10v_sleep_fade_out_sub_fmt, fadeDurationSec),
                    style = MaterialTheme.typography.bodySmall,
                    color = AppContentColors.secondaryText(),
                )
            }
            AppSwitch(
                checked = fadeEnabled,
                onCheckedChange = onFadeEnabledChange,
            )
        }
        if (fadeEnabled && onFadeDurationSecChange != null) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                AppText(
                    text = stringResource(R.string.w10v_sleep_fade_dur_title),
                    style = MaterialTheme.typography.bodySmall,
                    color = AppContentColors.secondaryText(),
                )
                AppTextButton(onClick = { showDurationDialog = true }) {
                    AppText(stringResource(R.string.w10v_sec_adjust_fmt, fadeDurationSec))
                }
            }
        }
    }

    if (showDurationDialog && onFadeDurationSecChange != null) {
        var inputText by remember(fadeDurationSec) { mutableStateOf(fadeDurationSec.toString()) }
        val parsedSec = remember(inputText) { parseSleepTimerFadeDurationInput(inputText) }
        val showError = inputText.isNotBlank() && parsedSec == null

        AppAlertDialog(
            onDismissRequest = { showDurationDialog = false },
            title = { AppText(stringResource(R.string.w10v_sleep_fade_dur_title)) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        SLEEP_TIMER_FADE_DURATION_PRESETS_SEC.forEach { preset ->
                            AppFilterChip(
                                selected = parsedSec == preset,
                                onClick = { inputText = preset.toString() },
                                label = { AppText(stringResource(R.string.w10v_sec_fmt, preset)) },
                            )
                        }
                    }
                    AppOutlinedTextField(
                        value = inputText,
                        onValueChange = { value -> inputText = value.filter(Char::isDigit).take(3) },
                        singleLine = true,
                        label = { AppText(stringResource(R.string.w10v_custom_sec_label)) },
                        placeholder = { AppText("$SLEEP_TIMER_FADE_DURATION_MIN_SEC–$SLEEP_TIMER_FADE_DURATION_MAX_SEC") },
                        isError = showError,
                        supportingText = {
                            AppText(
                                if (showError) {
                                    stringResource(R.string.w10v_sec_range_hint_fmt, SLEEP_TIMER_FADE_DURATION_MIN_SEC, SLEEP_TIMER_FADE_DURATION_MAX_SEC)
                                } else {
                                    stringResource(R.string.w10v_fade_preview_fmt, parsedSec ?: fadeDurationSec)
                                }
                            )
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Done,
                        ),
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            },
            confirmButton = {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                AppTextButton(
=======
                AppDialogAction(
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                AppDialogAction(
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                AppDialogAction(
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                AppDialogAction(
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                AppDialogAction(
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                AppDialogAction(
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    enabled = parsedSec != null,
                    onClick = {
                        parsedSec?.let(onFadeDurationSecChange)
                        showDurationDialog = false
                    },
                ) { AppText(stringResource(R.string.w10v_save)) }
            },
            dismissButton = {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                AppTextButton(onClick = { showDurationDialog = false }) { AppText(stringResource(R.string.w10v_cancel)) }
=======
                AppDialogAction(onClick = { showDurationDialog = false }) { AppText(stringResource(R.string.w10v_cancel)) }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                AppDialogAction(onClick = { showDurationDialog = false }) { AppText(stringResource(R.string.w10v_cancel)) }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                AppDialogAction(onClick = { showDurationDialog = false }) { AppText(stringResource(R.string.w10v_cancel)) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                AppDialogAction(onClick = { showDurationDialog = false }) { AppText(stringResource(R.string.w10v_cancel)) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                AppDialogAction(onClick = { showDurationDialog = false }) { AppText(stringResource(R.string.w10v_cancel)) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                AppDialogAction(onClick = { showDurationDialog = false }) { AppText(stringResource(R.string.w10v_cancel)) }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            },
        )
    }
}

/**
<<<<<<< HEAD
<<<<<<< HEAD
 * 前台定时结束后的温和晚安收尾轻浮条，支持一键续时 15 分钟并自动消退。
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
 * 全局定时关闭到期弹窗宿主，确保听视频页、视频详情页、收起到底部播放条的推荐流
 * 以及锁屏/切后台回来后都能弹出「是否重复一次」确认框。
 */
@Composable
internal fun SleepTimerFinishedDialogHost(
    miniPlayerManager: com.android.purebilibili.feature.video.player.MiniPlayerManager?,
) {
    val manager = miniPlayerManager ?: return
    val event by manager.sleepTimerFinishedEvent.collectAsStateWithLifecycle()
    val activeEvent = event ?: return
    SleepTimerGoodnightOverlay(
        event = activeEvent,
        onExtend15Minutes = { manager.repeatAfterSleepTimer(activeEvent) },
        onDismiss = { manager.consumeSleepTimerFinishedEvent(activeEvent.id) },
    )
}

/**
 * 定时关闭到期后的确认对话框，支持按上次定时一键重复或保持暂停。
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
 */
@Composable
internal fun SleepTimerGoodnightOverlay(
    event: SleepTimerFinishedEvent?,
    onExtend15Minutes: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    extendLabel: String = stringResource(R.string.w10v_extend_min_fmt, SLEEP_TIMER_QUICK_EXTEND_MINUTES),
) {
<<<<<<< HEAD
<<<<<<< HEAD
    val reduceMotion = rememberSystemReduceMotion()
    val haptics = rememberAppHapticFeedback(AppHapticScene.CONTROLS)

    LaunchedEffect(event?.id) {
        if (event != null) {
            delay(8_000L)
            onDismiss()
        }
    }

    AnimatedVisibility(
        visible = event != null,
        enter = if (reduceMotion) fadeIn() else fadeIn() + slideInVertically { it / 2 },
        exit = if (reduceMotion) fadeOut() else fadeOut() + slideOutVertically { it / 2 },
        modifier = modifier,
    ) {
        val activeEvent = event ?: return@AnimatedVisibility
        AppSurface(
            shape = AppShapes.container(ContainerLevel.Card),
            color = MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.96f),
            tonalElevation = 6.dp,
            shadowElevation = 6.dp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
        ) {
            Row(
                modifier = Modifier.padding(start = 14.dp, end = 6.dp, top = 8.dp, bottom = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                AppIcon(
                    imageVector = Icons.Outlined.DarkMode,
                    contentDescription = null,
                    tint = AppContentColors.accent(),
                    modifier = Modifier.size(18.dp),
                )
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val activeEvent = event ?: return
    val haptics = rememberAppHapticFeedback(AppHapticScene.CONTROLS)
    val repeatMinutes = resolveSleepTimerRepeatMinutes(activeEvent)
    val promptText = if (activeEvent.wasAfterCurrent) {
        stringResource(R.string.w10v_sleep_timer_repeat_after_current_prompt)
    } else {
        stringResource(R.string.w10v_sleep_timer_repeat_minutes_prompt, repeatMinutes)
    }
    val confirmLabel = if (activeEvent.wasAfterCurrent) {
        stringResource(R.string.w10v_sleep_timer_repeat_once)
    } else if (activeEvent.durationMinutes != null) {
        stringResource(R.string.w10v_sleep_timer_repeat_minutes_btn, repeatMinutes)
    } else {
        extendLabel
    }

    AppAlertDialog(
        onDismissRequest = onDismiss,
        title = { AppText(stringResource(R.string.w10v_sleep_timer_finished_title)) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                AppText(
                    text = activeEvent.message,
                    style = MaterialTheme.typography.bodyMedium,
                    color = AppContentColors.primaryText(),
<<<<<<< HEAD
<<<<<<< HEAD
                    modifier = Modifier.weight(1f),
                )
                AppTextButton(
                    onClick = {
                        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onExtend15Minutes()
                    },
                ) {
                    AppText(extendLabel)
                }
                AppIconButton(
                    onClick = onDismiss,
                    modifier = Modifier.size(32.dp),
                ) {
                    AppIcon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = stringResource(R.string.w10v_dismiss_wind_down),
                        tint = AppContentColors.secondaryText(),
                        modifier = Modifier.size(16.dp),
                    )
                }
            }
        }
    }
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                )
                AppText(
                    text = promptText,
                    style = MaterialTheme.typography.bodySmall,
                    color = AppContentColors.secondaryText(),
                )
            }
        },
        confirmButton = {
            AppTextButton(
                onClick = {
                    haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    onExtend15Minutes()
                },
            ) {
                AppText(confirmLabel)
            }
        },
        dismissButton = {
            AppTextButton(onClick = onDismiss) {
                AppText(stringResource(R.string.w10v_sleep_timer_keep_paused))
            }
        },
    )
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
}
