package com.android.purebilibili.feature.live.components

<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.core.util.toUserFriendlyMessage
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import com.android.purebilibili.core.ui.components.appVerticalScroll as verticalScroll
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.android.purebilibili.core.store.SettingsManager
import com.android.purebilibili.core.ui.AppAlertDialog
import com.android.purebilibili.core.ui.AppContentColors
import com.android.purebilibili.core.ui.components.*
import com.android.purebilibili.core.util.NetworkUtils
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.android.purebilibili.R
import com.android.purebilibili.core.store.SettingsManager
import com.android.purebilibili.core.ui.AppContentColors
import com.android.purebilibili.core.ui.AppSpacingTokens
import com.android.purebilibili.core.ui.AppStatusPillBus
import com.android.purebilibili.core.ui.ModalWindowBackHandler
import com.android.purebilibili.core.ui.components.AppButton
import com.android.purebilibili.core.ui.components.AppOutlinedTextField
import com.android.purebilibili.core.ui.components.AppPreference
import com.android.purebilibili.core.ui.components.AppPreferenceDivider
import com.android.purebilibili.core.ui.components.AppPreferenceGroup
import com.android.purebilibili.core.ui.components.AppSingleChoiceRow
import com.android.purebilibili.core.ui.components.AppSwitchPreference
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.ui.components.AppTextButton
import com.android.purebilibili.core.ui.components.appVerticalScroll as verticalScroll
import com.android.purebilibili.core.util.NetworkUtils
import com.android.purebilibili.core.util.toUserFriendlyMessage
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.feature.live.livePreferredQualityOptions
import com.android.purebilibili.feature.live.normalizeLiveCdnHost
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.R
import androidx.compose.ui.res.stringResource
import com.android.purebilibili.core.ui.AppStatusPillBus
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

@Composable
internal fun LivePlaybackPreferencesDialog(onDismiss: () -> Unit, onQualityChanged: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val wifi by SettingsManager.getLivePreferredQuality(context, true).collectAsStateWithLifecycle(initialValue = 10000)
    val mobile by SettingsManager.getLivePreferredQuality(context, false).collectAsStateWithLifecycle(initialValue = 250)
    val scEnabled by SettingsManager.getLiveSuperChatEnabled(context).collectAsStateWithLifecycle(initialValue = true)
    val autoMiniEnabled by SettingsManager.getLiveAutoMiniPlayerEnabled(context).collectAsStateWithLifecycle(initialValue = true)
    val autoWearMedal by SettingsManager.getLiveAutoWearMedal(context).collectAsStateWithLifecycle(initialValue = false)
    val cdnHost by SettingsManager.getLiveCdnHost(context).collectAsStateWithLifecycle(initialValue = null)
    var editingHost by remember { mutableStateOf(false) }
    var hostDraft by remember { mutableStateOf("") }
    var hostError by remember { mutableStateOf<String?>(null) }
    var saving by remember { mutableStateOf(false) }
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

private enum class LivePlaybackPrefsPage {
    MAIN,
    WIFI_QUALITY,
    MOBILE_QUALITY,
    CDN_HOST,
}

@Composable
internal fun LivePlaybackPreferencesDialog(
    isLandscape: Boolean = false,
    onDismiss: () -> Unit,
    onQualityChanged: () -> Unit,
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val configuration = LocalConfiguration.current
    val wifi by SettingsManager.getLivePreferredQuality(context, true)
        .collectAsStateWithLifecycle(initialValue = 10000)
    val mobile by SettingsManager.getLivePreferredQuality(context, false)
        .collectAsStateWithLifecycle(initialValue = 250)
    val scEnabled by SettingsManager.getLiveSuperChatEnabled(context)
        .collectAsStateWithLifecycle(initialValue = true)
    val autoMiniEnabled by SettingsManager.getLiveAutoMiniPlayerEnabled(context)
        .collectAsStateWithLifecycle(initialValue = true)
    val autoWearMedal by SettingsManager.getLiveAutoWearMedal(context)
        .collectAsStateWithLifecycle(initialValue = false)
    val cdnHost by SettingsManager.getLiveCdnHost(context)
        .collectAsStateWithLifecycle(initialValue = null)

    var page by rememberSaveable { mutableStateOf(LivePlaybackPrefsPage.MAIN) }
    var hostDraft by rememberSaveable { mutableStateOf("") }
    var hostError by remember { mutableStateOf<String?>(null) }
    var saving by remember { mutableStateOf(false) }

<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    fun save(action: suspend () -> Unit) {
        if (saving) return
        saving = true
        scope.launch {
            try {
                action()
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: Exception) {
<<<<<<< HEAD
<<<<<<< HEAD
                AppStatusPillBus.showOrToast(context, error.toUserFriendlyMessage(context.getString(R.string.w12_save_failed_retry)))
            } finally { saving = false }
        }
    }
    if (editingHost) {
        AppAlertDialog(
            onDismissRequest = { if (!saving) editingHost = false },
            title = { AppText(stringResource(R.string.w12_live_cdn_host_title)) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    AppOutlinedTextField(
                        value = hostDraft,
                        onValueChange = { hostDraft = it; hostError = null },
                        singleLine = true,
                        enabled = !saving,
                        label = { AppText(stringResource(R.string.w12_live_cdn_host_label)) },
                        modifier = Modifier.fillMaxWidth(),
                    )
                    AppText(hostError ?: stringResource(R.string.w12_live_cdn_host_default_hint), color = AppContentColors.secondaryText())
                }
            },
            confirmButton = {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                AppTextButton(enabled = !saving, onClick = {
=======
                AppDialogAction(enabled = !saving, onClick = {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                AppDialogAction(enabled = !saving, onClick = {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                AppDialogAction(enabled = !saving, onClick = {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                AppDialogAction(enabled = !saving, onClick = {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
                    normalizeLiveCdnHost(hostDraft).onSuccess { host ->
                        save {
                            SettingsManager.setLiveCdnHost(context, host)
                            editingHost = false
                            onQualityChanged()
                        }
                    }.onFailure { hostError = it.message }
                }) { AppText(stringResource(R.string.w12_save)) }
            },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            dismissButton = { AppTextButton(enabled = !saving, onClick = { editingHost = false }) { AppText(stringResource(R.string.w12_cancel)) } },
=======
            dismissButton = { AppDialogAction(enabled = !saving, onClick = { editingHost = false }) { AppText(stringResource(R.string.w12_cancel)) } },
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            dismissButton = { AppDialogAction(enabled = !saving, onClick = { editingHost = false }) { AppText(stringResource(R.string.w12_cancel)) } },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            dismissButton = { AppDialogAction(enabled = !saving, onClick = { editingHost = false }) { AppText(stringResource(R.string.w12_cancel)) } },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            dismissButton = { AppDialogAction(enabled = !saving, onClick = { editingHost = false }) { AppText(stringResource(R.string.w12_cancel)) } },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
        )
        return
    }
    AppAlertDialog(
        onDismissRequest = { if (!saving) onDismiss() },
        title = { AppText(stringResource(R.string.w12_live_playback_prefs_title)) },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                LiveQualityPreferenceRow(stringResource(R.string.w12_live_wifi_quality), wifi, !saving) { quality ->
                    save {
                        SettingsManager.setLivePreferredQuality(context, quality, true)
                        if (NetworkUtils.isWifi(context)) onQualityChanged()
                    }
                }
                LiveQualityPreferenceRow(stringResource(R.string.w12_live_mobile_quality), mobile, !saving) { quality ->
                    save {
                        SettingsManager.setLivePreferredQuality(context, quality, false)
                        if (!NetworkUtils.isWifi(context)) onQualityChanged()
                    }
                }
                AppText(stringResource(R.string.w12_live_quality_permission_hint), color = AppContentColors.secondaryText())
                AppTextButton(enabled = !saving, onClick = { hostDraft = cdnHost.orEmpty(); hostError = null; editingHost = true }) {
                    AppText(stringResource(R.string.w12_live_cdn_host_value_fmt, cdnHost ?: stringResource(R.string.w12_default)))
                }
                Row(Modifier.fillMaxWidth(), verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                    Column(Modifier.weight(1f).padding(end = 12.dp)) {
                        AppText(stringResource(R.string.w12_live_exit_pip_title))
                        AppText(stringResource(R.string.w12_live_exit_pip_subtitle), color = AppContentColors.secondaryText())
                    }
                    AppSwitch(checked = autoMiniEnabled, enabled = !saving, onCheckedChange = { enabled ->
                        save { SettingsManager.setLiveAutoMiniPlayerEnabled(context, enabled) }
                    })
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    AppText(stringResource(R.string.w12_live_show_sc_title))
                    AppSwitch(checked = scEnabled, enabled = !saving, onCheckedChange = { enabled ->
                        save { SettingsManager.setLiveSuperChatEnabled(context, enabled) }
                    })
                }
                AppSwitchPreference(
                    title = stringResource(R.string.w12_live_auto_wear_medal_title),
                    subtitle = stringResource(R.string.w12_live_auto_wear_medal_subtitle),
                    checked = autoWearMedal,
                    enabled = !saving,
                    onCheckedChange = { enabled ->
                        save { SettingsManager.setLiveAutoWearMedal(context, enabled) }
                    },
                )
            }
        },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        confirmButton = { AppTextButton(enabled = !saving, onClick = onDismiss) { AppText(stringResource(R.string.w12_done)) } },
=======
        confirmButton = { AppDialogAction(enabled = !saving, onClick = onDismiss) { AppText(stringResource(R.string.w12_done)) } },
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        confirmButton = { AppDialogAction(enabled = !saving, onClick = onDismiss) { AppText(stringResource(R.string.w12_done)) } },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        confirmButton = { AppDialogAction(enabled = !saving, onClick = onDismiss) { AppText(stringResource(R.string.w12_done)) } },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        confirmButton = { AppDialogAction(enabled = !saving, onClick = onDismiss) { AppText(stringResource(R.string.w12_done)) } },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
    )
}

@Composable
private fun LiveQualityPreferenceRow(title: String, quality: Int, enabled: Boolean, onSelect: (Int) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    val label = livePreferredQualityOptions.firstOrNull { it.first == quality }?.second ?: stringResource(R.string.w12_live_quality_code_fmt, quality)
    com.android.purebilibili.core.ui.components.AppGlassMenuAnchor(onOpen = { expanded = true }, enabled = enabled) {
        AppTextButton(enabled = enabled, onClick = { expanded = true }, modifier = Modifier.fillMaxWidth()) { AppText("$title：$label") }
        AppDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            livePreferredQualityOptions.forEach { (code, name) ->
                AppDropdownMenuItem(selected = code == quality, text = { AppText(if (code == quality) stringResource(R.string.w12_live_quality_current_fmt, name) else name) }, onClick = { expanded = false; onSelect(code) })
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                AppStatusPillBus.showOrToast(
                    context,
                    error.toUserFriendlyMessage(context.getString(R.string.w12_save_failed_retry)),
                )
            } finally {
                saving = false
            }
        }
    }

    val backToMain: () -> Unit = {
        if (!saving) {
            hostError = null
            page = LivePlaybackPrefsPage.MAIN
        }
    }
    val onMainPage = page == LivePlaybackPrefsPage.MAIN
    val sheetTitle = when (page) {
        LivePlaybackPrefsPage.MAIN -> stringResource(R.string.w12_live_playback_prefs_title)
        LivePlaybackPrefsPage.WIFI_QUALITY -> stringResource(R.string.w12_live_wifi_quality)
        LivePlaybackPrefsPage.MOBILE_QUALITY -> stringResource(R.string.w12_live_mobile_quality)
        LivePlaybackPrefsPage.CDN_HOST -> stringResource(R.string.w12_live_cdn_host_title)
    }

    LiveRoomSharpSheet(
        isLandscape = isLandscape,
        onDismissRequest = { if (!saving) onDismiss() },
        dismissOnBackPress = !saving && onMainPage,
        sheetGesturesEnabled = !saving && onMainPage,
    ) { isSideSheet ->
        ModalWindowBackHandler(
            enabled = !onMainPage,
            predictive = false,
            onStarted = {},
            onProgress = {},
            onCancelled = {},
            onCompleted = backToMain,
        )
        val contentModifier = if (isSideSheet) {
            Modifier.fillMaxWidth().weight(1f)
        } else {
            Modifier
                .fillMaxWidth()
                .heightIn(max = (configuration.screenHeightDp * 0.78f).dp)
        }
        val bottomInsetModifier = if (isSideSheet) {
            Modifier
        } else {
            Modifier.navigationBarsPadding().imePadding()
        }

        Column(modifier = Modifier.fillMaxWidth().then(bottomInsetModifier)) {
            LiveRoomSheetHeader(
                title = sheetTitle,
                isSideSheet = isSideSheet,
                onBack = if (onMainPage) null else backToMain,
                backEnabled = !saving,
                onClose = if (isSideSheet || onMainPage) ({ if (!saving) onDismiss() }) else null,
                closeEnabled = !saving,
            )
            Column(
                modifier = contentModifier
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = AppSpacingTokens.Large),
            ) {
                when (page) {
                    LivePlaybackPrefsPage.MAIN -> LivePlaybackPrefsMainContent(
                        wifiQuality = wifi,
                        mobileQuality = mobile,
                        cdnHost = cdnHost,
                        autoMiniEnabled = autoMiniEnabled,
                        scEnabled = scEnabled,
                        autoWearMedal = autoWearMedal,
                        enabled = !saving,
                        onOpenWifiQuality = { page = LivePlaybackPrefsPage.WIFI_QUALITY },
                        onOpenMobileQuality = { page = LivePlaybackPrefsPage.MOBILE_QUALITY },
                        onOpenCdnHost = {
                            hostDraft = cdnHost.orEmpty()
                            hostError = null
                            page = LivePlaybackPrefsPage.CDN_HOST
                        },
                        onAutoMiniChange = { enabled ->
                            save { SettingsManager.setLiveAutoMiniPlayerEnabled(context, enabled) }
                        },
                        onSuperChatChange = { enabled ->
                            save { SettingsManager.setLiveSuperChatEnabled(context, enabled) }
                        },
                        onAutoWearMedalChange = { enabled ->
                            save { SettingsManager.setLiveAutoWearMedal(context, enabled) }
                        },
                    )
                    LivePlaybackPrefsPage.WIFI_QUALITY -> LiveQualityPickerContent(
                        selectedQuality = wifi,
                        enabled = !saving,
                        onSelect = { quality ->
                            if (quality == wifi) {
                                backToMain()
                                return@LiveQualityPickerContent
                            }
                            save {
                                SettingsManager.setLivePreferredQuality(context, quality, true)
                                if (NetworkUtils.isWifi(context)) onQualityChanged()
                                page = LivePlaybackPrefsPage.MAIN
                            }
                        },
                    )
                    LivePlaybackPrefsPage.MOBILE_QUALITY -> LiveQualityPickerContent(
                        selectedQuality = mobile,
                        enabled = !saving,
                        onSelect = { quality ->
                            if (quality == mobile) {
                                backToMain()
                                return@LiveQualityPickerContent
                            }
                            save {
                                SettingsManager.setLivePreferredQuality(context, quality, false)
                                if (!NetworkUtils.isWifi(context)) onQualityChanged()
                                page = LivePlaybackPrefsPage.MAIN
                            }
                        },
                    )
                    LivePlaybackPrefsPage.CDN_HOST -> LiveCdnHostEditorContent(
                        hostDraft = hostDraft,
                        hostError = hostError,
                        enabled = !saving,
                        onHostDraftChange = {
                            hostDraft = it
                            hostError = null
                        },
                        onCancel = backToMain,
                        onSave = {
                            normalizeLiveCdnHost(hostDraft).onSuccess { host ->
                                save {
                                    SettingsManager.setLiveCdnHost(context, host)
                                    hostError = null
                                    page = LivePlaybackPrefsPage.MAIN
                                    onQualityChanged()
                                }
                            }.onFailure { hostError = it.message }
                        },
                    )
                }
            }
        }
    }
}

@Composable
private fun LivePlaybackPrefsMainContent(
    wifiQuality: Int,
    mobileQuality: Int,
    cdnHost: String?,
    autoMiniEnabled: Boolean,
    scEnabled: Boolean,
    autoWearMedal: Boolean,
    enabled: Boolean,
    onOpenWifiQuality: () -> Unit,
    onOpenMobileQuality: () -> Unit,
    onOpenCdnHost: () -> Unit,
    onAutoMiniChange: (Boolean) -> Unit,
    onSuperChatChange: (Boolean) -> Unit,
    onAutoWearMedalChange: (Boolean) -> Unit,
) {
    val wifiLabel = rememberLiveQualityLabel(wifiQuality)
    val mobileLabel = rememberLiveQualityLabel(mobileQuality)
    val cdnValue = cdnHost ?: stringResource(R.string.w12_default)

    AppPreferenceGroup {
        AppPreference(
            title = stringResource(R.string.w12_live_wifi_quality),
            value = wifiLabel,
            onClick = if (enabled) onOpenWifiQuality else null,
        )
        AppPreferenceDivider(startIndent = 16.dp)
        AppPreference(
            title = stringResource(R.string.w12_live_mobile_quality),
            value = mobileLabel,
            onClick = if (enabled) onOpenMobileQuality else null,
        )
        AppPreferenceDivider(startIndent = 16.dp)
        AppPreference(
            title = stringResource(R.string.w12_live_cdn_host_title),
            value = cdnValue,
            onClick = if (enabled) onOpenCdnHost else null,
        )
    }
    AppText(
        text = stringResource(R.string.w12_live_quality_permission_hint),
        style = MaterialTheme.typography.bodySmall,
        color = AppContentColors.secondaryText(),
        modifier = Modifier.padding(horizontal = 20.dp, vertical = AppSpacingTokens.Small),
    )
    Spacer(Modifier.height(AppSpacingTokens.Small))
    AppPreferenceGroup {
        AppSwitchPreference(
            title = stringResource(R.string.w12_live_exit_pip_title),
            subtitle = stringResource(R.string.w12_live_exit_pip_subtitle),
            checked = autoMiniEnabled,
            enabled = enabled,
            onCheckedChange = onAutoMiniChange,
        )
        AppPreferenceDivider(startIndent = 16.dp)
        AppSwitchPreference(
            title = stringResource(R.string.w12_live_show_sc_title),
            checked = scEnabled,
            enabled = enabled,
            onCheckedChange = onSuperChatChange,
        )
        AppPreferenceDivider(startIndent = 16.dp)
        AppSwitchPreference(
            title = stringResource(R.string.w12_live_auto_wear_medal_title),
            subtitle = stringResource(R.string.w12_live_auto_wear_medal_subtitle),
            checked = autoWearMedal,
            enabled = enabled,
            onCheckedChange = onAutoWearMedalChange,
        )
    }
}

@Composable
private fun LiveQualityPickerContent(
    selectedQuality: Int,
    enabled: Boolean,
    onSelect: (Int) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(AppSpacingTokens.Small),
    ) {
        livePreferredQualityOptions.forEach { (code, name) ->
            val selected = code == selectedQuality
            AppSingleChoiceRow(
                selected = selected,
                enabled = enabled,
                onClick = { onSelect(code) },
            ) {
                AppText(
                    text = name,
                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                    modifier = Modifier.weight(1f),
                )
            }
        }
        AppText(
            text = stringResource(R.string.w12_live_quality_permission_hint),
            style = MaterialTheme.typography.bodySmall,
            color = AppContentColors.secondaryText(),
            modifier = Modifier.padding(horizontal = 4.dp, vertical = AppSpacingTokens.ExtraSmall),
        )
    }
}

@Composable
private fun LiveCdnHostEditorContent(
    hostDraft: String,
    hostError: String?,
    enabled: Boolean,
    onHostDraftChange: (String) -> Unit,
    onCancel: () -> Unit,
    onSave: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(AppSpacingTokens.Medium),
    ) {
        AppOutlinedTextField(
            value = hostDraft,
            onValueChange = onHostDraftChange,
            singleLine = true,
            enabled = enabled,
            isError = hostError != null,
            label = { AppText(stringResource(R.string.w12_live_cdn_host_label)) },
            modifier = Modifier.fillMaxWidth(),
        )
        AppText(
            text = hostError ?: stringResource(R.string.w12_live_cdn_host_default_hint),
            style = MaterialTheme.typography.bodySmall,
            color = if (hostError != null) MaterialTheme.colorScheme.error else AppContentColors.secondaryText(),
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(AppSpacingTokens.Small),
        ) {
            Spacer(Modifier.weight(1f))
            AppTextButton(enabled = enabled, onClick = onCancel) {
                AppText(stringResource(R.string.w12_cancel))
            }
            AppButton(enabled = enabled, onClick = onSave) {
                AppText(stringResource(R.string.w12_save))
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            }
        }
    }
}
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

@Composable
private fun rememberLiveQualityLabel(quality: Int): String =
    livePreferredQualityOptions.firstOrNull { it.first == quality }?.second
        ?: stringResource(R.string.w12_live_quality_code_fmt, quality)
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
