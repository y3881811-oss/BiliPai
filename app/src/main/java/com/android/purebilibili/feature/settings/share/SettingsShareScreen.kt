@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.android.purebilibili.feature.settings.share

import com.android.purebilibili.app.rememberStatusBarLazyListState

import androidx.compose.foundation.clickable

import com.android.purebilibili.core.ui.AppContentColors

import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import com.android.purebilibili.core.ui.components.AppLazyColumn as LazyColumn
import com.android.purebilibili.core.ui.AdaptiveLoadingIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import com.android.purebilibili.core.ui.components.AppIconButton
import androidx.compose.material3.MaterialTheme
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.ui.components.AppTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.android.purebilibili.BuildConfig
import com.android.purebilibili.R
import com.android.purebilibili.feature.settings.SettingsPageScrollHost
import com.android.purebilibili.feature.settings.rememberOriginalThemeAwareSettingsIcon
import com.android.purebilibili.feature.settings.rememberSettingsVector
import com.android.purebilibili.feature.settings.settingsIconResource
import com.android.purebilibili.feature.settings.ui.SettingsPageScaffold
import com.android.purebilibili.feature.settings.ui.settingsScrollContentPadding
import com.android.purebilibili.core.ui.AppAlertDialog
import com.android.purebilibili.core.ui.AppDialogAction
import com.android.purebilibili.core.ui.components.AppPreference
import com.android.purebilibili.core.ui.components.AppPreferenceDivider
import com.android.purebilibili.core.ui.components.AppPreferenceGroup
import com.android.purebilibili.core.ui.components.AppPreferenceSectionTitle
import com.android.purebilibili.core.ui.components.AppSwitchPreference
import top.yukonga.miuix.kmp.icon.MiuixIcons
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import top.yukonga.miuix.kmp.icon.extended.Report
import top.yukonga.miuix.kmp.icon.extended.Tasks
=======
import com.android.purebilibili.core.ui.toCachedImageVector
import top.yukonga.miuix.kmp.icon.symbol.Report
import top.yukonga.miuix.kmp.icon.symbol.Tasks
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.ui.toCachedImageVector
import top.yukonga.miuix.kmp.icon.symbol.Report
import top.yukonga.miuix.kmp.icon.symbol.Tasks
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.ui.toCachedImageVector
import top.yukonga.miuix.kmp.icon.symbol.Report
import top.yukonga.miuix.kmp.icon.symbol.Tasks
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.toCachedImageVector
import top.yukonga.miuix.kmp.icon.symbol.Report
import top.yukonga.miuix.kmp.icon.symbol.Tasks
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.util.localizedString
import com.android.purebilibili.core.ui.AppStatusPillBus

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsShareScreen(
    onBack: () -> Unit,
    viewModel: SettingsShareViewModel = viewModel()
) {
    val context = LocalContext.current
    val screenTitle = stringResource(R.string.settings_share_title)
    val backLabel = stringResource(R.string.common_back)
    val shareChooserTitle = stringResource(R.string.settings_share_chooser_title)
    val shareOpenFailed = stringResource(R.string.settings_share_open_failed)
    val importConfirmLabel = stringResource(R.string.settings_share_import_confirm)
    val viewSkippedLabel = stringResource(R.string.settings_share_view_skipped)
    val cancelLabel = stringResource(R.string.common_cancel)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var showSaveProfileDialog by remember { mutableStateOf(false) }
    var profileName by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        com.android.purebilibili.core.util.AnalyticsHelper.logScreenView("SettingsShareScreen")
        viewModel.loadSavedProfiles()
    }

    val exportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) {
            com.android.purebilibili.core.util.AnalyticsHelper.logBackupAction("settings_share", "export")
            viewModel.exportToUri(uri)
        }
    }
    val importLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            com.android.purebilibili.core.util.AnalyticsHelper.logBackupAction("settings_share", "import")
            viewModel.loadImportPreview(uri)
        }
    }

    LaunchedEffect(uiState.pendingShareUri) {
        val shareUri = uiState.pendingShareUri ?: return@LaunchedEffect
        runCatching {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "application/json"
                putExtra(Intent.EXTRA_STREAM, shareUri)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            context.startActivity(Intent.createChooser(shareIntent, shareChooserTitle))
        }.onFailure {
            AppStatusPillBus.showOrToast(
                context,
                it.message ?: shareOpenFailed,
            )
        }
        viewModel.consumeShareUri(shareUri)
    }

    val bottomContentPadding = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    var pendingRestoreProfile by remember { mutableStateOf<SavedSettingsProfile?>(null) }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    var pendingRestoreProfile by remember { mutableStateOf<SavedSettingsProfile?>(null) }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    var pendingRestoreProfile by remember { mutableStateOf<SavedSettingsProfile?>(null) }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    var pendingRestoreProfile by remember { mutableStateOf<SavedSettingsProfile?>(null) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    var pendingRestoreProfile by remember { mutableStateOf<SavedSettingsProfile?>(null) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    var pendingRestoreProfile by remember { mutableStateOf<SavedSettingsProfile?>(null) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    var pendingRestoreProfile by remember { mutableStateOf<SavedSettingsProfile?>(null) }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    SettingsPageScaffold(
        title = screenTitle,
        onBack = onBack,
        backContentDescription = backLabel,
        bottomContentPadding = bottomContentPadding,
        scrollHost = SettingsPageScrollHost.External,
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            LazyColumn(
                state = rememberStatusBarLazyListState(),
                modifier = Modifier.fillMaxSize(),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                contentPadding = settingsScrollContentPadding(extraBottom = 24.dp),
=======
                contentPadding = settingsScrollContentPadding(extraBottom = bottomContentPadding + 24.dp),
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                contentPadding = settingsScrollContentPadding(extraBottom = bottomContentPadding + 24.dp),
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                contentPadding = settingsScrollContentPadding(extraBottom = bottomContentPadding + 24.dp),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                contentPadding = settingsScrollContentPadding(extraBottom = bottomContentPadding + 24.dp),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                contentPadding = settingsScrollContentPadding(extraBottom = bottomContentPadding + 24.dp),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                contentPadding = settingsScrollContentPadding(extraBottom = bottomContentPadding + 24.dp),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                contentPadding = settingsScrollContentPadding(extraBottom = bottomContentPadding + 24.dp),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            ) {
            item {
                AppPreferenceSectionTitle(stringResource(R.string.w8s_cf_detail_cur_status))
                AppPreferenceGroup {
                    // 状态放 subtitle，避免右侧 value 窄列把长文案拆成「操作」单独一行。
                    AppPreference(
                        icon = if (uiState.isBusy) rememberSettingsVector(R.drawable.ph_dots_three_circle_24, R.drawable.ms_pending_fill_24) else rememberSettingsVector(R.drawable.ph_clock_afternoon_24, R.drawable.ms_history_fill_24),
                        title = if (uiState.isBusy) stringResource(R.string.w16a_processing) else stringResource(R.string.w16a_shr_recent_status),
                        subtitle = uiState.statusMessage ?: stringResource(R.string.w16a_shr_no_ops),
                        onClick = if (uiState.statusMessage != null) ({ viewModel.clearStatus() }) else null,
                        iconTint = if (uiState.isBusy) AppContentColors.warning() else AppContentColors.success(),
                        showChevron = false
                    )
                }
            }

            item {
                AppPreferenceSectionTitle(stringResource(R.string.w16a_notes_title))
                AppPreferenceGroup {
                    AppPreference(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        icon = rememberSettingsVector(R.drawable.ph_list_checks_24) { rememberOriginalThemeAwareSettingsIcon(R.drawable.ms_task_alt_24, MiuixIcons.Tasks) },
=======
                        icon = rememberSettingsVector(R.drawable.ph_list_checks_24) { rememberOriginalThemeAwareSettingsIcon(R.drawable.ms_task_alt_24, MiuixIcons.Symbol.Tasks.toCachedImageVector()) },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        icon = rememberSettingsVector(R.drawable.ph_list_checks_24) { rememberOriginalThemeAwareSettingsIcon(R.drawable.ms_task_alt_24, MiuixIcons.Symbol.Tasks.toCachedImageVector()) },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        icon = rememberSettingsVector(R.drawable.ph_list_checks_24) { rememberOriginalThemeAwareSettingsIcon(R.drawable.ms_task_alt_24, MiuixIcons.Symbol.Tasks.toCachedImageVector()) },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        icon = rememberSettingsVector(R.drawable.ph_list_checks_24) { rememberOriginalThemeAwareSettingsIcon(R.drawable.ms_task_alt_24, MiuixIcons.Symbol.Tasks.toCachedImageVector()) },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        title = stringResource(R.string.w16a_shr_included),
                        subtitle = stringResource(R.string.w16a_shr_included_desc),
                        onClick = null,
                        iconTint = AppContentColors.secondaryText(),
                        showChevron = false
                    )
                    AppPreferenceDivider(startIndent = 66.dp)
                    AppPreference(
                        icon = rememberSettingsVector(R.drawable.ph_lock_24, R.drawable.ms_lock_fill_24),
                        title = stringResource(R.string.w16a_shr_excluded),
                        subtitle = stringResource(R.string.w16a_shr_excluded_desc),
                        onClick = null,
                        iconTint = AppContentColors.secondaryText(),
                        showChevron = false
                    )
                }
            }

            item {
                AppPreferenceSectionTitle(stringResource(R.string.w16a_shr_export_opts))
                AppPreferenceGroup {
                    AppSwitchPreference(
                        title = stringResource(R.string.w16a_shr_inc_dev_info),
                        subtitle = stringResource(R.string.w16a_shr_inc_dev_info_desc),
                        checked = uiState.includeDeviceDebug,
                        onCheckedChange = viewModel::setIncludeDeviceDebug,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        icon = rememberSettingsVector(R.drawable.ph_flag_24) { rememberOriginalThemeAwareSettingsIcon(R.drawable.ms_report_24, MiuixIcons.Report) },
=======
                        icon = rememberSettingsVector(R.drawable.ph_flag_24) { rememberOriginalThemeAwareSettingsIcon(R.drawable.ms_report_24, MiuixIcons.Symbol.Report.toCachedImageVector()) },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        icon = rememberSettingsVector(R.drawable.ph_flag_24) { rememberOriginalThemeAwareSettingsIcon(R.drawable.ms_report_24, MiuixIcons.Symbol.Report.toCachedImageVector()) },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        icon = rememberSettingsVector(R.drawable.ph_flag_24) { rememberOriginalThemeAwareSettingsIcon(R.drawable.ms_report_24, MiuixIcons.Symbol.Report.toCachedImageVector()) },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        icon = rememberSettingsVector(R.drawable.ph_flag_24) { rememberOriginalThemeAwareSettingsIcon(R.drawable.ms_report_24, MiuixIcons.Symbol.Report.toCachedImageVector()) },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        iconTint = AppContentColors.secondaryText(),
                    )
                }
            }

            item {
                AppPreferenceSectionTitle(stringResource(R.string.sm_live_section_actions))
                if (com.android.purebilibili.core.theme.LocalAppUiStyle.current == com.android.purebilibili.core.theme.AppUiStyle.MATERIAL3) {
                    MaterialSettingsTransferActions(
                        enabled = !uiState.isBusy,
                        onExport = {
                            exportLauncher.launch(buildSettingsShareFileName(
                                appVersion = BuildConfig.VERSION_NAME,
                                epochMs = System.currentTimeMillis(),
                            ))
                        },
                        onShare = { viewModel.prepareShare() },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        onImport = { importLauncher.launch(arrayOf("application/json", "text/plain")) },
=======
                        onImport = { importLauncher.launch(arrayOf("application/json", "text/plain", "application/octet-stream")) },
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                        onImport = { importLauncher.launch(arrayOf("application/json", "text/plain", "application/octet-stream")) },
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                        onImport = { importLauncher.launch(arrayOf("application/json", "text/plain", "application/octet-stream")) },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                        onImport = { importLauncher.launch(arrayOf("application/json", "text/plain", "application/octet-stream")) },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        onImport = { importLauncher.launch(arrayOf("application/json", "text/plain", "application/octet-stream")) },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        onImport = { importLauncher.launch(arrayOf("application/json", "text/plain", "application/octet-stream")) },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        onImport = { importLauncher.launch(arrayOf("application/json", "text/plain", "application/octet-stream")) },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        onSave = { profileName = ""; showSaveProfileDialog = true },
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    )
                } else                 AppPreferenceGroup {
                    AppPreference(
                        icon = rememberSettingsVector(R.drawable.ph_download_simple_24, R.drawable.ms_download_fill_24),
                        title = stringResource(R.string.w16a_shr_export_file),
                        subtitle = if (uiState.includeDeviceDebug) {
                            stringResource(R.string.w16a_shr_export_file_dbg)
                        } else {
                            stringResource(R.string.w16a_shr_export_file_sub)
                        },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        onClick = {
=======
                        onClick = if (!uiState.isBusy) ({
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                        onClick = if (!uiState.isBusy) ({
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                        onClick = if (!uiState.isBusy) ({
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                        onClick = if (!uiState.isBusy) ({
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        onClick = if (!uiState.isBusy) ({
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        onClick = if (!uiState.isBusy) ({
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        onClick = if (!uiState.isBusy) ({
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            exportLauncher.launch(
                                buildSettingsShareFileName(
                                    appVersion = BuildConfig.VERSION_NAME,
                                    epochMs = System.currentTimeMillis()
                                )
                            )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        },
=======
                        }) else null,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                        }) else null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                        }) else null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                        }) else null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        }) else null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        }) else null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        }) else null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        iconTint = AppContentColors.secondaryText()
                    )
                    AppPreferenceDivider(startIndent = 66.dp)
                    AppPreference(
                        icon = rememberSettingsVector(R.drawable.ph_share_network_24, R.drawable.ms_share_fill_24),
                        title = stringResource(R.string.w16a_shr_share_file),
                        subtitle = stringResource(R.string.w16a_shr_share_file_sub),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        onClick = { viewModel.prepareShare() },
=======
                        onClick = if (!uiState.isBusy) ({ viewModel.prepareShare() }) else null,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                        onClick = if (!uiState.isBusy) ({ viewModel.prepareShare() }) else null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                        onClick = if (!uiState.isBusy) ({ viewModel.prepareShare() }) else null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                        onClick = if (!uiState.isBusy) ({ viewModel.prepareShare() }) else null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        onClick = if (!uiState.isBusy) ({ viewModel.prepareShare() }) else null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        onClick = if (!uiState.isBusy) ({ viewModel.prepareShare() }) else null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        onClick = if (!uiState.isBusy) ({ viewModel.prepareShare() }) else null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        iconTint = AppContentColors.secondaryText()
                    )
                    AppPreferenceDivider(startIndent = 66.dp)
                    AppPreference(
                        icon = rememberSettingsVector(R.drawable.ph_file_arrow_up_24, R.drawable.ms_upload_file_fill_24),
                        title = stringResource(R.string.w15_sub_import_file),
                        subtitle = stringResource(R.string.w16a_shr_import_sub),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        onClick = { importLauncher.launch(arrayOf("application/json", "text/plain")) },
=======
                        onClick = if (!uiState.isBusy) ({ importLauncher.launch(arrayOf("application/json", "text/plain", "application/octet-stream")) }) else null,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                        onClick = if (!uiState.isBusy) ({ importLauncher.launch(arrayOf("application/json", "text/plain", "application/octet-stream")) }) else null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                        onClick = if (!uiState.isBusy) ({ importLauncher.launch(arrayOf("application/json", "text/plain", "application/octet-stream")) }) else null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                        onClick = if (!uiState.isBusy) ({ importLauncher.launch(arrayOf("application/json", "text/plain", "application/octet-stream")) }) else null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        onClick = if (!uiState.isBusy) ({ importLauncher.launch(arrayOf("application/json", "text/plain", "application/octet-stream")) }) else null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        onClick = if (!uiState.isBusy) ({ importLauncher.launch(arrayOf("application/json", "text/plain", "application/octet-stream")) }) else null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        onClick = if (!uiState.isBusy) ({ importLauncher.launch(arrayOf("application/json", "text/plain", "application/octet-stream")) }) else null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        iconTint = AppContentColors.secondaryText()
                    )
                }
            }

            item {
                AppPreferenceSectionTitle(stringResource(R.string.w16a_shr_local_profiles))
                AppPreferenceGroup {
                    if (com.android.purebilibili.core.theme.LocalAppUiStyle.current != com.android.purebilibili.core.theme.AppUiStyle.MATERIAL3) {
                        AppPreference(
                            icon = rememberSettingsVector(R.drawable.ph_archive_24, R.drawable.ms_download_fill_24),
                            title = stringResource(R.string.w16a_shr_save_profile),
                            subtitle = stringResource(R.string.w16a_shr_save_prof_sub),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            onClick = {
                                profileName = ""
                                showSaveProfileDialog = true
                            },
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
                            onClick = if (!uiState.isBusy) ({
                                profileName = ""
                                showSaveProfileDialog = true
                            }) else null,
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
                            iconTint = AppContentColors.secondaryText(),
                        )
                    }
                    if (com.android.purebilibili.core.theme.LocalAppUiStyle.current == com.android.purebilibili.core.theme.AppUiStyle.MATERIAL3 && uiState.savedProfiles.isEmpty()) {
                        com.android.purebilibili.core.ui.components.AppText(
                            stringResource(R.string.w16a_shr_no_profiles),
                            style = MaterialTheme.typography.bodySmall,
                            color = AppContentColors.secondaryText(),
                            modifier = Modifier.padding(16.dp),
                        )
                    }
                    uiState.savedProfiles.forEachIndexed { index, profile ->
                        if (index > 0 || com.android.purebilibili.core.theme.LocalAppUiStyle.current != com.android.purebilibili.core.theme.AppUiStyle.MATERIAL3) {
                            AppPreferenceDivider(startIndent = 66.dp)
                        }
                        AppPreference(
                            icon = rememberSettingsVector(
                                settingsIconResource(R.drawable.ph_arrow_u_down_left_24, R.drawable.ms_restore_24),
                            ),
                            title = profile.name,
                            subtitle = stringResource(R.string.w16a_shr_tap_restore),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            onClick = if (!uiState.isBusy) ({ viewModel.restoreSavedProfile(profile) }) else null,
=======
                            onClick = if (!uiState.isBusy) ({ pendingRestoreProfile = profile }) else null,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                            onClick = if (!uiState.isBusy) ({ pendingRestoreProfile = profile }) else null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                            onClick = if (!uiState.isBusy) ({ pendingRestoreProfile = profile }) else null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                            onClick = if (!uiState.isBusy) ({ pendingRestoreProfile = profile }) else null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                            onClick = if (!uiState.isBusy) ({ pendingRestoreProfile = profile }) else null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                            onClick = if (!uiState.isBusy) ({ pendingRestoreProfile = profile }) else null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                            onClick = if (!uiState.isBusy) ({ pendingRestoreProfile = profile }) else null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            iconTint = AppContentColors.secondaryText(),
                        )
                    }
                }
            }

            item {
                AppPreferenceSectionTitle(stringResource(R.string.w16a_shr_file_fmt))
                AppPreferenceGroup {
                    AppPreference(
                        icon = rememberSettingsVector(R.drawable.ph_brackets_curly_24, R.drawable.ms_data_object_fill_24),
                        title = stringResource(R.string.w16a_shr_json_pkg),
                        subtitle = stringResource(R.string.w16a_shr_json_pkg_desc),
                        value = stringResource(R.string.w16a_shr_schema_ver_fmt, SETTINGS_SHARE_SCHEMA_VERSION),
                        onClick = null,
                        iconTint = AppContentColors.secondaryText(),
                        showChevron = false
                    )
                }
            }
            }

            if (uiState.isBusy) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    AdaptiveLoadingIndicator()
                }
            }
        }
    }

    val pendingImportSession = uiState.pendingImportSession
    if (showSaveProfileDialog) {
        AppAlertDialog(
            onDismissRequest = { showSaveProfileDialog = false },
            title = { AppText(stringResource(R.string.w16a_shr_save_dlg_title)) },
            text = {
                AppTextField(
                    value = profileName,
                    onValueChange = { profileName = it },
                    label = localizedString(R.string.w16a_shr_prof_name_lbl, "配置名称"),
                    placeholder = stringResource(R.string.w16a_shr_prof_name_hint),
                    singleLine = true,
                )
            },
            confirmButton = {
                AppDialogAction(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    onClick = {
<<<<<<< HEAD
                        viewModel.saveCurrentProfile(profileName)
                        showSaveProfileDialog = false
                    },
                ) { AppText(stringResource(R.string.w11_save)) }
=======
                        if (profileName.isNotBlank()) {
                            viewModel.saveCurrentProfile(profileName)
                            showSaveProfileDialog = false
                        }
                    },
                ) {
                    AppText(
                        stringResource(R.string.w11_save),
                        color = if (profileName.isNotBlank()) AppContentColors.accent() else AppContentColors.secondaryText().copy(alpha = 0.45f),
                    )
                }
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
                    enabled = profileName.isNotBlank(),
                    onClick = {
                        viewModel.saveCurrentProfile(profileName)
                        showSaveProfileDialog = false
                    },
                ) {
                    AppText(stringResource(R.string.w11_save))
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
            },
            dismissButton = {
                AppDialogAction(onClick = { showSaveProfileDialog = false }) {
                    AppText(cancelLabel)
                }
            },
        )
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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
    pendingRestoreProfile?.let { profile ->
        AppAlertDialog(
            onDismissRequest = { pendingRestoreProfile = null },
            title = { AppText(profile.name) },
            text = { AppText(stringResource(R.string.w16a_shr_tap_restore)) },
            confirmButton = {
                AppDialogAction(
                    onClick = {
                        pendingRestoreProfile = null
                        viewModel.restoreSavedProfile(profile)
                    },
                ) { AppText(stringResource(R.string.w11_confirm)) }
            },
            dismissButton = {
                AppDialogAction(onClick = { pendingRestoreProfile = null }) {
                    AppText(cancelLabel)
                }
            },
        )
    }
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
    if (pendingImportSession != null) {
        var showRawKeys by remember(pendingImportSession) { mutableStateOf(false) }
        AppAlertDialog(
            onDismissRequest = { viewModel.dismissImportPreview() },
            title = {
                AppText(
                    text = localizedString(R.string.w16a_shr_import_dlg_title, "导入设置"),
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    AppText(
                        text = buildImportPreviewSummary(pendingImportSession),
                        color = AppContentColors.secondaryText()
                    )
                    if (showRawKeys && pendingImportSession.preview.skippedKeys.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(12.dp))
                        AppText(
                            text = pendingImportSession.preview.skippedKeys.joinToString(separator = "\n"),
                            color = AppContentColors.secondaryText()
                        )
                    }
                }
            },
            confirmButton = {
                AppDialogAction(onClick = { viewModel.confirmImport() }) {
                    AppText(importConfirmLabel)
                }
            },
            dismissButton = {
                AppDialogAction(
                    onClick = {
                        if (pendingImportSession.preview.skippedKeys.isNotEmpty() && !showRawKeys) {
                            showRawKeys = true
                        } else {
                            viewModel.dismissImportPreview()
                        }
                    }
                ) {
                    AppText(
                        if (pendingImportSession.preview.skippedKeys.isNotEmpty() && !showRawKeys) {
                            viewSkippedLabel
                        } else {
                            cancelLabel
                        }
                    )
                }
            }
        )
    }
}

private fun buildImportPreviewSummary(session: SettingsShareImportSession): String {
    val sectionSummary = session.preview.importableSections
        .joinToString(separator = " / ") { it.label }
        .ifBlank { localizedString(R.string.w16a_shr_no_import_sec, "无可导入分类") }
    val skippedCount = session.preview.skippedKeys.size
    val skippedSummary = if (skippedCount > 0) {
        localizedString(R.string.w16a_shr_skip_cnt_fmt, "将跳过 $skippedCount 项本机专属或未知配置", skippedCount)
    } else {
        localizedString(R.string.w16a_shr_skip_none, "没有需要跳过的项目")
    }
    return buildString {
        appendLine(localizedString(R.string.w16a_shr_prev_name_fmt, "配置名：${session.profile.profileName}", session.profile.profileName))
        appendLine(localizedString(R.string.w16a_shr_prev_ver_fmt, "来源版本：${session.profile.appVersion}", session.profile.appVersion))
        appendLine(localizedString(R.string.w16a_shr_prev_time_fmt, "导出时间：${session.profile.exportedAtIso}", session.profile.exportedAtIso))
        appendLine(localizedString(R.string.w16a_shr_prev_secs_fmt, "可导入分类：$sectionSummary", sectionSummary))
        append(skippedSummary)
    }.trim()
}
