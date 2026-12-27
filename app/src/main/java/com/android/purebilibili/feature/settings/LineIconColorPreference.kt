package com.android.purebilibili.feature.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import com.android.purebilibili.core.ui.components.appVerticalScroll as verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.android.purebilibili.core.store.SettingsManager
import com.android.purebilibili.core.theme.ThemeColors
import com.android.purebilibili.core.theme.LocalizedThemeColorNames
import com.android.purebilibili.core.theme.formatMd3CustomColorHex
import com.android.purebilibili.core.theme.parseMd3CustomColorHex
import com.android.purebilibili.core.ui.AppModalBottomSheet
import com.android.purebilibili.core.ui.AppModalPresentation
import com.android.purebilibili.core.ui.LocalAppLineIconColor
import com.android.purebilibili.core.ui.components.AppButton
import com.android.purebilibili.core.ui.components.AppIcon
import com.android.purebilibili.core.ui.components.AppPreference
import com.android.purebilibili.core.ui.components.AppSegmentOption
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.ui.components.AppTextButton
import kotlinx.coroutines.launch
import com.android.purebilibili.R
import com.android.purebilibili.core.util.localizedString
import androidx.compose.ui.res.stringResource

private val LINE_ICON_COLOR_TITLE: String get() = localizedString(R.string.w16b_line_icon_color, "线性图标颜色")

@Composable
internal fun LineIconColorPreference() {
    val context = LocalContext.current
    val themeColor = LocalAppLineIconColor.current
    val storedColor by remember(context) { SettingsManager.getAppLineIconColor(context) }
        .collectAsStateWithLifecycle(initialValue = themeColor.takeUnless { it == Color.Unspecified }?.toArgb())
    var showEditor by rememberSaveable { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    AppPreference(
        icon = rememberSettingsSemanticIcon(SettingsIconRole.LINE_ICON_COLOR),
        title = LINE_ICON_COLOR_TITLE,
        value = storedColor?.let { value ->
            ThemeColors.indexOfFirst { it.toArgb() == value }.takeIf { it >= 0 }
                ?.let { LocalizedThemeColorNames[it] } ?: formatMd3CustomColorHex(Color(value))
        } ?: localizedString(R.string.w16b_follow_theme, "跟随主题"),
        subtitle = stringResource(R.string.w16b_line_icon_color_sub),
        onClick = { showEditor = true },
    )
    if (showEditor) {
        LineIconColorEditor(
            initialColor = storedColor,
            onDismiss = { showEditor = false },
            onSave = { color ->
                scope.launch {
                    SettingsManager.setAppLineIconColor(context, color)
                    showEditor = false
                }
            },
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LineIconColorEditor(
    initialColor: Int?,
    onDismiss: () -> Unit,
    onSave: (Int?) -> Unit,
    modifier: Modifier = Modifier,
) {
    val followThemeLabel = stringResource(R.string.w16b_follow_theme)
    val customLabel = stringResource(R.string.w15_custom)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    var selection by rememberSaveable {
        mutableStateOf(if (initialColor == null) followThemeLabel else customLabel)
=======
    var useCustomColor by rememberSaveable {
        mutableStateOf(initialColor != null)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    var useCustomColor by rememberSaveable {
        mutableStateOf(initialColor != null)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    var useCustomColor by rememberSaveable {
        mutableStateOf(initialColor != null)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    var useCustomColor by rememberSaveable {
        mutableStateOf(initialColor != null)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    var useCustomColor by rememberSaveable {
        mutableStateOf(initialColor != null)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    var useCustomColor by rememberSaveable {
        mutableStateOf(initialColor != null)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    var useCustomColor by rememberSaveable {
        mutableStateOf(initialColor != null)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }
    val initialHsv = remember(initialColor) {
        FloatArray(3).also {
            android.graphics.Color.colorToHSV(initialColor ?: ThemeColors.first().toArgb(), it)
        }
    }
    var hue by rememberSaveable { mutableFloatStateOf(initialHsv[0]) }
    var saturation by rememberSaveable { mutableFloatStateOf(initialHsv[1]) }
    var brightness by rememberSaveable { mutableFloatStateOf(initialHsv[2]) }
    var hex by rememberSaveable {
        mutableStateOf(formatMd3CustomColorHex(Color(initialColor ?: ThemeColors.first().toArgb())))
    }
    val color = Color.hsv(hue, saturation, brightness)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val valid = selection != customLabel || isValidMd3CustomColorHex(hex)
    val previewTint = if (selection == followThemeLabel) MaterialTheme.colorScheme.onSurfaceVariant else color
=======
    val valid = !useCustomColor || isValidMd3CustomColorHex(hex)
    val previewTint = if (!useCustomColor) MaterialTheme.colorScheme.onSurfaceVariant else color
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    val valid = !useCustomColor || isValidMd3CustomColorHex(hex)
    val previewTint = if (!useCustomColor) MaterialTheme.colorScheme.onSurfaceVariant else color
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val valid = !useCustomColor || isValidMd3CustomColorHex(hex)
    val previewTint = if (!useCustomColor) MaterialTheme.colorScheme.onSurfaceVariant else color
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val valid = !useCustomColor || isValidMd3CustomColorHex(hex)
    val previewTint = if (!useCustomColor) MaterialTheme.colorScheme.onSurfaceVariant else color
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val valid = !useCustomColor || isValidMd3CustomColorHex(hex)
    val previewTint = if (!useCustomColor) MaterialTheme.colorScheme.onSurfaceVariant else color
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val valid = !useCustomColor || isValidMd3CustomColorHex(hex)
    val previewTint = if (!useCustomColor) MaterialTheme.colorScheme.onSurfaceVariant else color
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val valid = !useCustomColor || isValidMd3CustomColorHex(hex)
    val previewTint = if (!useCustomColor) MaterialTheme.colorScheme.onSurfaceVariant else color
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val maxHeight = (LocalConfiguration.current.screenHeightDp * 0.85f).dp
    AppModalBottomSheet(
        onDismissRequest = onDismiss,
        presentationOverride = AppModalPresentation.BottomSheet,
        useWindowPredictiveBack = true,
    ) {
        Column(
            modifier = modifier
                .fillMaxWidth()
                .heightIn(max = maxHeight)
                .imePadding()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            AppText(LINE_ICON_COLOR_TITLE, style = MaterialTheme.typography.titleLarge)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f, fill = false)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(24.dp),
                ) {
                    listOf(SettingsIconRole.ICON_STYLE, SettingsIconRole.PLAYBACK, SettingsIconRole.APPEARANCE).forEach { role ->
                        AppIcon(
                            imageVector = rememberSettingsSemanticIcon(role),
                            contentDescription = null,
                            tint = previewTint,
                            modifier = Modifier.size(28.dp),
                        )
                    }
                }
                SettingsSingleChoicePreference(
                    title = stringResource(R.string.w16b_color_selection),
                    icon = rememberSettingsSemanticIcon(SettingsIconRole.LINE_ICON_COLOR),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    options = listOf(followThemeLabel, customLabel).map { AppSegmentOption(it, it) },
                    selectedValue = selection,
                    onSelectionChange = { value ->
                        selection = value
                        hex = formatMd3CustomColorHex(color)
                    },
                )
                if (selection == customLabel) {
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
                    options = listOf(
                        AppSegmentOption(false, followThemeLabel),
                        AppSegmentOption(true, customLabel),
                    ),
                    selectedValue = useCustomColor,
                    onSelectionChange = { custom ->
                        useCustomColor = custom
                        hex = formatMd3CustomColorHex(color)
                    },
                )
                if (useCustomColor) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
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
                    ThemeColorSelectionControls(
                        hue = hue,
                        saturation = saturation,
                        brightness = brightness,
                        pendingHex = hex,
                        onHsvChange = { h, s, v ->
                            hue = h
                            saturation = s
                            brightness = v
                            hex = formatMd3CustomColorHex(Color.hsv(h, s, v))
                        },
                        onHexChange = { input ->
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            hex = input
                            if (isValidMd3CustomColorHex(input)) {
                                val hsv = FloatArray(3)
                                android.graphics.Color.colorToHSV(parseMd3CustomColorHex(input).toArgb(), hsv)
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
                            val normalized = input.trim().uppercase().take(7)
                            hex = normalized
                            if (isValidMd3CustomColorHex(normalized)) {
                                val hsv = FloatArray(3)
                                android.graphics.Color.colorToHSV(parseMd3CustomColorHex(normalized).toArgb(), hsv)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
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
                                // 灰色不覆盖色相，黑色不覆盖饱和度，保留后续拖动选色的位置。
                                if (hsv[1] > 0f) hue = hsv[0]
                                if (hsv[2] > 0f) saturation = hsv[1]
                                brightness = hsv[2]
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                    )
                }

                AppText(stringResource(R.string.w16b_line_icon_dlg_hint),
                    style = MaterialTheme.typography.bodySmall)
            }
            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                AppTextButton(onClick = onDismiss, modifier = Modifier.weight(1f)) {
                    AppText(localizedString(R.string.w11_cancel, "取消"), tapToCopyEnabled = false)
                }
                AppButton(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    onClick = { onSave(if (selection == localizedString(R.string.w16b_follow_theme, "跟随主题")) null else color.toArgb()) },
=======
                    onClick = { onSave(if (!useCustomColor) null else color.toArgb()) },
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                    onClick = { onSave(if (!useCustomColor) null else color.toArgb()) },
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    onClick = { onSave(if (!useCustomColor) null else color.toArgb()) },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    onClick = { onSave(if (!useCustomColor) null else color.toArgb()) },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    onClick = { onSave(if (!useCustomColor) null else color.toArgb()) },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    onClick = { onSave(if (!useCustomColor) null else color.toArgb()) },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    onClick = { onSave(if (!useCustomColor) null else color.toArgb()) },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    enabled = valid,
                    modifier = Modifier.weight(1f),
                ) { AppText(stringResource(R.string.w11_save), tapToCopyEnabled = false) }
            }
        }
    }
}
