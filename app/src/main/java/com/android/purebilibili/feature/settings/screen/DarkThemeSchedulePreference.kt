package com.android.purebilibili.feature.settings.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TimeInput
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.android.purebilibili.R
import com.android.purebilibili.core.theme.AppUiStyle
import com.android.purebilibili.core.theme.LocalAppUiStyle
import com.android.purebilibili.core.ui.LocalAppThemeConfig
import com.android.purebilibili.core.ui.AppAlertDialog
import com.android.purebilibili.core.ui.AppContentColors
import com.android.purebilibili.core.ui.AppSurfaceTokens
import com.android.purebilibili.core.ui.components.AppPreferenceDivider
import com.android.purebilibili.core.ui.components.AppPreference
import com.android.purebilibili.core.ui.components.AppSwitchPreference
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.ui.components.AppTextButton
import com.android.purebilibili.feature.settings.DarkThemeSchedule
import com.android.purebilibili.feature.settings.formatThemeScheduleTime
<<<<<<< HEAD
<<<<<<< HEAD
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
import com.android.purebilibili.core.ui.AppDialogAction
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.AppDialogAction
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

/** Plain preference UI; persistence is owned by SettingsViewModel. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun DarkThemeSchedulePreference(
    schedule: DarkThemeSchedule,
    onChange: (DarkThemeSchedule) -> Unit,
    modifier: Modifier = Modifier,
) {
    var editingStart by remember { mutableStateOf<Boolean?>(null) }
    // Search anchors use a Box: keep these three rows in one vertically measured child.
    Column(modifier = modifier) {
        AppSwitchPreference(
            icon = com.android.purebilibili.feature.settings.rememberSettingsSemanticIcon(com.android.purebilibili.feature.settings.SettingsIconRole.SCHEDULED_DARK_MODE),
            title = stringResource(R.string.appearance_dark_schedule_title),
            subtitle = stringResource(R.string.appearance_dark_schedule_summary),
            checked = schedule.enabled,
            onCheckedChange = { onChange(schedule.copy(enabled = it)) },
        )
        if (schedule.enabled) {
            AppPreferenceDivider()
            AppPreference(
                icon = com.android.purebilibili.feature.settings.rememberSettingsSemanticIcon(com.android.purebilibili.feature.settings.SettingsIconRole.SCHEDULED_DARK_TIME),
                title = stringResource(R.string.appearance_dark_schedule_start_time),
                subtitle = formatThemeScheduleTime(schedule.startMinute),
                onClick = { editingStart = true },
            )
            AppPreferenceDivider()
            AppPreference(
                icon = com.android.purebilibili.feature.settings.rememberSettingsSemanticIcon(com.android.purebilibili.feature.settings.SettingsIconRole.SCHEDULED_DARK_TIME),
                title = stringResource(R.string.appearance_dark_schedule_end_time),
                subtitle = formatThemeScheduleTime(schedule.endMinute),
                onClick = { editingStart = false },
            )
        }
    }
    editingStart?.let { start ->
        val minute = if (start) schedule.startMinute else schedule.endMinute
        val time = rememberTimePickerState(minute / 60, minute % 60, is24Hour = true)
        val useWheel = LocalAppUiStyle.current == AppUiStyle.MIUIX ||
            LocalAppThemeConfig.current.liquidGlassEnabled
        var keyboardInput by remember(start) { mutableStateOf(false) }
        var hourScrolling by remember(start) { mutableStateOf(false) }
        var minuteScrolling by remember(start) { mutableStateOf(false) }
        val selectedMinute = time.hour * 60 + time.minute
        val valid = selectedMinute != if (start) schedule.endMinute else schedule.startMinute
        AppAlertDialog(
            onDismissRequest = { editingStart = null },
            containerColor = if (useWheel) AppSurfaceTokens.surface() else null,
            title = {
                AppText(
                    stringResource(
                        if (start) {
                            R.string.appearance_dark_schedule_start_dialog_title
                        } else {
                            R.string.appearance_dark_schedule_end_dialog_title
                        }
                    )
                )
            },
            text = {
                Column {
                    if (useWheel) {
                        ThemeTimeWheelPicker(
                            hour = time.hour,
                            minute = time.minute,
                            onHourChange = { time.hour = it },
                            onMinuteChange = { time.minute = it },
                            onHourScrolling = { hourScrolling = it },
                            onMinuteScrolling = { minuteScrolling = it },
                        )
                    } else {
                        // Native MD3 keeps its dial and an explicit keyboard input option.
                        if (keyboardInput) TimeInput(state = time) else TimePicker(state = time)
                        AppTextButton(onClick = { keyboardInput = !keyboardInput }) {
                            AppText(
                                stringResource(
                                    if (keyboardInput) {
                                        R.string.appearance_dark_schedule_use_dial
                                    } else {
                                        R.string.appearance_dark_schedule_use_keyboard
                                    }
                                )
                            )
                        }
                    }
                    if (!valid) {
                        AppText(
                            stringResource(R.string.appearance_dark_schedule_same_time_error),
                            color = AppContentColors.error(),
                        )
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
                    enabled = valid && (!useWheel || (!hourScrolling && !minuteScrolling)),
                    onClick = {
                        onChange(if (start) schedule.copy(startMinute = selectedMinute)
                            else schedule.copy(endMinute = selectedMinute))
                        editingStart = null
                    },
                ) { AppText(stringResource(R.string.common_confirm)) }
            },
            dismissButton = {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                AppTextButton(onClick = { editingStart = null }) {
=======
                AppDialogAction(onClick = { editingStart = null }) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                AppDialogAction(onClick = { editingStart = null }) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                AppDialogAction(onClick = { editingStart = null }) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                AppDialogAction(onClick = { editingStart = null }) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                AppDialogAction(onClick = { editingStart = null }) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                AppDialogAction(onClick = { editingStart = null }) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    AppText(stringResource(R.string.common_cancel))
                }
            },
        )
    }
}
