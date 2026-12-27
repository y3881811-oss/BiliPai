package com.android.purebilibili.feature.settings.webdav

import com.android.purebilibili.app.rememberStatusBarLazyListState

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.foundation.lazy.items
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
import androidx.compose.foundation.lazy.items
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.foundation.lazy.items
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.foundation.lazy.items
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.foundation.lazy.items
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.foundation.lazy.items
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.foundation.lazy.items
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.QrCode2
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.android.purebilibili.R
import com.android.purebilibili.core.ui.AdaptiveLoadingIndicator
import com.android.purebilibili.core.ui.AppAlertDialog
import com.android.purebilibili.core.ui.AppContentColors
import com.android.purebilibili.core.ui.AppDialogAction
import com.android.purebilibili.core.ui.components.AppIcon
import com.android.purebilibili.core.ui.components.AppIconButton
import com.android.purebilibili.core.ui.components.AppLazyColumn as LazyColumn
import com.android.purebilibili.core.ui.components.AppPreference
import com.android.purebilibili.core.ui.components.AppPreferenceDivider
import com.android.purebilibili.core.ui.components.AppPreferenceGroup
import com.android.purebilibili.core.ui.components.AppPreferenceSectionTitle
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.core.ui.components.AppSwitch
=======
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
import com.android.purebilibili.core.ui.components.AppSwitchPreference
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.ui.components.AppTextField
import com.android.purebilibili.feature.settings.SettingsPageScrollHost
import com.android.purebilibili.feature.settings.backup.AppBackupScope
import com.android.purebilibili.feature.settings.backup.formatBackupSize
import com.android.purebilibili.feature.settings.backup.formatBackupTimestamp
import com.android.purebilibili.feature.settings.rememberOriginalThemeAwareSettingsIcon
import com.android.purebilibili.feature.settings.rememberSettingsVector
import com.android.purebilibili.feature.settings.ui.SettingsPageScaffold
import com.android.purebilibili.feature.settings.ui.settingsScrollContentPadding
import top.yukonga.miuix.kmp.icon.MiuixIcons
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import top.yukonga.miuix.kmp.icon.extended.Reset
import top.yukonga.miuix.kmp.icon.extended.UploadCloud
=======
import com.android.purebilibili.core.ui.toCachedImageVector
import top.yukonga.miuix.kmp.icon.symbol.Reset
import top.yukonga.miuix.kmp.icon.symbol.UploadCloud
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.ui.toCachedImageVector
import top.yukonga.miuix.kmp.icon.symbol.Reset
import top.yukonga.miuix.kmp.icon.symbol.UploadCloud
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.ui.toCachedImageVector
import top.yukonga.miuix.kmp.icon.symbol.Reset
import top.yukonga.miuix.kmp.icon.symbol.UploadCloud
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.toCachedImageVector
import top.yukonga.miuix.kmp.icon.symbol.Reset
import top.yukonga.miuix.kmp.icon.symbol.UploadCloud
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.util.localizedString

private enum class WebDavEditMode {
    SERVER,
    ACCOUNT,
    REMOTE_DIR,
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WebDavBackupScreen(
    onBack: () -> Unit,
    viewModel: WebDavBackupViewModel = viewModel(),
) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val context = androidx.compose.ui.platform.LocalContext.current
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    val context = androidx.compose.ui.platform.LocalContext.current
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val context = androidx.compose.ui.platform.LocalContext.current
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val context = androidx.compose.ui.platform.LocalContext.current
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val context = androidx.compose.ui.platform.LocalContext.current
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val context = androidx.compose.ui.platform.LocalContext.current
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val context = androidx.compose.ui.platform.LocalContext.current
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val screenTitle = stringResource(R.string.webdav_backup_title)
    val backLabel = stringResource(R.string.common_back)
    val refreshLabel = stringResource(R.string.common_refresh)
    val saveLabel = stringResource(R.string.common_save)
    val cancelLabel = stringResource(R.string.common_cancel)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val ready = remember(uiState.config) {
        uiState.config.isComplete()
    }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    val ready = remember(uiState.config) {
        uiState.config.isComplete()
    }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val ready = remember(uiState.config) {
        uiState.config.isComplete()
    }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val ready = remember(uiState.config) {
        uiState.config.isComplete()
    }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val ready = remember(uiState.config) {
        uiState.config.isComplete()
    }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val ready = remember(uiState.config) {
        uiState.config.isComplete()
    }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val ready = remember(uiState.config) {
        uiState.config.isComplete()
    }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    LaunchedEffect(Unit) {
        com.android.purebilibili.core.util.AnalyticsHelper.logScreenView("WebDavBackupScreen")
    }

    var showEditDialog by remember { mutableStateOf(false) }
    var showRetentionDialog by remember { mutableStateOf(false) }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    var showRestoreLatestConfirm by remember { mutableStateOf(false) }
    var showQrTransferDialog by remember { mutableStateOf(false) }
    var selectedRemoteEntry by remember { mutableStateOf<WebDavBackupEntry?>(null) }
=======
    var showRestoreLatestConfirm by remember(uiState.config) { mutableStateOf(false) }
    var showQrTransferDialog by remember { mutableStateOf(false) }
    var selectedRemoteEntry by remember(uiState.config) { mutableStateOf<WebDavBackupEntry?>(null) }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    var showRestoreLatestConfirm by remember(uiState.config) { mutableStateOf(false) }
    var showQrTransferDialog by remember { mutableStateOf(false) }
    var selectedRemoteEntry by remember(uiState.config) { mutableStateOf<WebDavBackupEntry?>(null) }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    var showRestoreLatestConfirm by remember(uiState.config) { mutableStateOf(false) }
    var showQrTransferDialog by remember { mutableStateOf(false) }
    var selectedRemoteEntry by remember(uiState.config) { mutableStateOf<WebDavBackupEntry?>(null) }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    var showRestoreLatestConfirm by remember(uiState.config) { mutableStateOf(false) }
    var showQrTransferDialog by remember { mutableStateOf(false) }
    var selectedRemoteEntry by remember(uiState.config) { mutableStateOf<WebDavBackupEntry?>(null) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    var showRestoreLatestConfirm by remember(uiState.config) { mutableStateOf(false) }
    var showQrTransferDialog by remember { mutableStateOf(false) }
    var selectedRemoteEntry by remember(uiState.config) { mutableStateOf<WebDavBackupEntry?>(null) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    var showRestoreLatestConfirm by remember(uiState.config) { mutableStateOf(false) }
    var showQrTransferDialog by remember { mutableStateOf(false) }
    var selectedRemoteEntry by remember(uiState.config) { mutableStateOf<WebDavBackupEntry?>(null) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    var showRestoreLatestConfirm by remember(uiState.config) { mutableStateOf(false) }
    var showQrTransferDialog by remember { mutableStateOf(false) }
    var selectedRemoteEntry by remember(uiState.config) { mutableStateOf<WebDavBackupEntry?>(null) }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    var editMode by remember { mutableStateOf(WebDavEditMode.SERVER) }

    var draftBaseUrl by remember { mutableStateOf("") }
    var draftUsername by remember { mutableStateOf("") }
    var draftPassword by remember { mutableStateOf("") }
    var draftRemoteDir by remember { mutableStateOf(DEFAULT_WEBDAV_REMOTE_DIR) }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    var draftEnabled by remember { mutableStateOf(false) }
=======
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

    val exportLocalLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/zip"),
    ) { uri ->
        if (uri != null) {
            com.android.purebilibili.core.util.AnalyticsHelper.logBackupAction("local_zip", "export")
            viewModel.exportLocalBackup(uri)
        }
    }

    val importLocalLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument(),
    ) { uri ->
        if (uri != null) {
            viewModel.inspectLocalBackup(uri)
        }
    }

    LaunchedEffect(showEditDialog) {
        if (showEditDialog) {
            draftBaseUrl = uiState.config.baseUrl
            draftUsername = uiState.config.username
            draftPassword = uiState.config.password
            draftRemoteDir = uiState.config.remoteDir
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            draftEnabled = uiState.config.enabled
=======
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
        }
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
    var pendingDeleteRemoteEntry by remember(uiState.config) { mutableStateOf<WebDavBackupEntry?>(null) }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    var pendingDeleteRemoteEntry by remember(uiState.config) { mutableStateOf<WebDavBackupEntry?>(null) }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    var pendingDeleteRemoteEntry by remember(uiState.config) { mutableStateOf<WebDavBackupEntry?>(null) }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    var pendingDeleteRemoteEntry by remember(uiState.config) { mutableStateOf<WebDavBackupEntry?>(null) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    var pendingDeleteRemoteEntry by remember(uiState.config) { mutableStateOf<WebDavBackupEntry?>(null) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    var pendingDeleteRemoteEntry by remember(uiState.config) { mutableStateOf<WebDavBackupEntry?>(null) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    var pendingDeleteRemoteEntry by remember(uiState.config) { mutableStateOf<WebDavBackupEntry?>(null) }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    SettingsPageScaffold(
        title = screenTitle,
        onBack = onBack,
        backContentDescription = backLabel,
        bottomContentPadding = bottomContentPadding,
        scrollHost = SettingsPageScrollHost.External,
        actions = {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            AppIconButton(onClick = { viewModel.refreshRemoteBackups() }) {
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
            AppIconButton(
                enabled = !uiState.isBusy,
                onClick = { viewModel.refreshRemoteBackups() },
            ) {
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
                AppIcon(
                    imageVector = rememberSettingsVector(R.drawable.ph_arrows_clockwise_24, R.drawable.ms_refresh_fill_24),
                    contentDescription = refreshLabel,
                )
            }
        },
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
                item(key = "status", contentType = "status") {
                    AppPreferenceSectionTitle(stringResource(R.string.sm_live_info_state))
                    AppPreferenceGroup {
                        val statusText = when {
                            uiState.isBusy -> uiState.statusMessage ?: localizedString(R.string.w16a_processing_dots, "正在处理…")
                            uiState.restoreRequiresRestart -> uiState.statusMessage ?: localizedString(R.string.w16a_wd_restored_restart, "恢复完成，重启应用后生效")
                            !uiState.statusMessage.isNullOrBlank() -> uiState.statusMessage ?: ""
                            else -> stringResource(R.string.w16a_wd_safe_note)
                        }
                        AppPreference(
                            icon = if (uiState.restoreRequiresRestart) {
                                rememberSettingsVector(R.drawable.ph_warning_24, R.drawable.ms_warning_fill_24)
                            } else {
                                rememberSettingsVector(R.drawable.ph_info_24, R.drawable.ms_info_fill_24)
                            },
                            title = if (uiState.restoreRequiresRestart) stringResource(R.string.w16a_wd_restart_req) else stringResource(R.string.w16a_wd_status_lbl),
                            value = statusText,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            onClick = if (uiState.statusMessage != null) ({ viewModel.clearStatus() }) else null,
=======
                            onClick = if (!uiState.isBusy && uiState.statusMessage != null) ({ viewModel.clearStatus() }) else null,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                            onClick = if (!uiState.isBusy && uiState.statusMessage != null) ({ viewModel.clearStatus() }) else null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                            onClick = if (!uiState.isBusy && uiState.statusMessage != null) ({ viewModel.clearStatus() }) else null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                            onClick = if (!uiState.isBusy && uiState.statusMessage != null) ({ viewModel.clearStatus() }) else null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                            onClick = if (!uiState.isBusy && uiState.statusMessage != null) ({ viewModel.clearStatus() }) else null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                            onClick = if (!uiState.isBusy && uiState.statusMessage != null) ({ viewModel.clearStatus() }) else null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                            onClick = if (!uiState.isBusy && uiState.statusMessage != null) ({ viewModel.clearStatus() }) else null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            iconTint = if (uiState.restoreRequiresRestart) AppContentColors.warning() else AppContentColors.accent(),
                            showChevron = false,
                        )
                    }
                }

                item(key = "scopes", contentType = "scopes") {
                    AppPreferenceSectionTitle(stringResource(R.string.w16a_wd_scope_title))
                    AppPreferenceGroup {
                        AppSwitchPreference(
                            icon = rememberSettingsVector(R.drawable.ph_sliders_24, R.drawable.ms_tune_24),
                            title = AppBackupScope.SETTINGS.label,
                            subtitle = AppBackupScope.SETTINGS.description,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                            enabled = !uiState.isBusy && (uiState.selectedScopes.size > 1 || AppBackupScope.SETTINGS !in uiState.selectedScopes),
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                            enabled = !uiState.isBusy && (uiState.selectedScopes.size > 1 || AppBackupScope.SETTINGS !in uiState.selectedScopes),
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                            enabled = !uiState.isBusy && (uiState.selectedScopes.size > 1 || AppBackupScope.SETTINGS !in uiState.selectedScopes),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                            enabled = !uiState.isBusy && (uiState.selectedScopes.size > 1 || AppBackupScope.SETTINGS !in uiState.selectedScopes),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                            enabled = !uiState.isBusy && (uiState.selectedScopes.size > 1 || AppBackupScope.SETTINGS !in uiState.selectedScopes),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                            enabled = !uiState.isBusy && (uiState.selectedScopes.size > 1 || AppBackupScope.SETTINGS !in uiState.selectedScopes),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                            enabled = !uiState.isBusy && (uiState.selectedScopes.size > 1 || AppBackupScope.SETTINGS !in uiState.selectedScopes),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            checked = AppBackupScope.SETTINGS in uiState.selectedScopes,
                            onCheckedChange = { viewModel.toggleScope(AppBackupScope.SETTINGS) },
                            iconTint = AppContentColors.secondaryText(),
                        )
                        AppPreferenceDivider(startIndent = 66.dp)
                        AppSwitchPreference(
                            icon = rememberSettingsVector(R.drawable.ph_puzzle_piece_24, R.drawable.ms_extension_fill_24),
                            title = AppBackupScope.PLUGINS.label,
                            subtitle = AppBackupScope.PLUGINS.description,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                            enabled = !uiState.isBusy && (uiState.selectedScopes.size > 1 || AppBackupScope.PLUGINS !in uiState.selectedScopes),
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                            enabled = !uiState.isBusy && (uiState.selectedScopes.size > 1 || AppBackupScope.PLUGINS !in uiState.selectedScopes),
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                            enabled = !uiState.isBusy && (uiState.selectedScopes.size > 1 || AppBackupScope.PLUGINS !in uiState.selectedScopes),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                            enabled = !uiState.isBusy && (uiState.selectedScopes.size > 1 || AppBackupScope.PLUGINS !in uiState.selectedScopes),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                            enabled = !uiState.isBusy && (uiState.selectedScopes.size > 1 || AppBackupScope.PLUGINS !in uiState.selectedScopes),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                            enabled = !uiState.isBusy && (uiState.selectedScopes.size > 1 || AppBackupScope.PLUGINS !in uiState.selectedScopes),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                            enabled = !uiState.isBusy && (uiState.selectedScopes.size > 1 || AppBackupScope.PLUGINS !in uiState.selectedScopes),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            checked = AppBackupScope.PLUGINS in uiState.selectedScopes,
                            onCheckedChange = { viewModel.toggleScope(AppBackupScope.PLUGINS) },
                            iconTint = AppContentColors.secondaryText(),
                        )
                        AppPreferenceDivider(startIndent = 66.dp)
                        AppSwitchPreference(
                            icon = rememberSettingsVector(R.drawable.ph_bookmarks_24, R.drawable.ms_collections_bookmark_fill_24),
                            title = AppBackupScope.PERSONAL.label,
                            subtitle = AppBackupScope.PERSONAL.description,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                            enabled = !uiState.isBusy && (uiState.selectedScopes.size > 1 || AppBackupScope.PERSONAL !in uiState.selectedScopes),
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                            enabled = !uiState.isBusy && (uiState.selectedScopes.size > 1 || AppBackupScope.PERSONAL !in uiState.selectedScopes),
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                            enabled = !uiState.isBusy && (uiState.selectedScopes.size > 1 || AppBackupScope.PERSONAL !in uiState.selectedScopes),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                            enabled = !uiState.isBusy && (uiState.selectedScopes.size > 1 || AppBackupScope.PERSONAL !in uiState.selectedScopes),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                            enabled = !uiState.isBusy && (uiState.selectedScopes.size > 1 || AppBackupScope.PERSONAL !in uiState.selectedScopes),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                            enabled = !uiState.isBusy && (uiState.selectedScopes.size > 1 || AppBackupScope.PERSONAL !in uiState.selectedScopes),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                            enabled = !uiState.isBusy && (uiState.selectedScopes.size > 1 || AppBackupScope.PERSONAL !in uiState.selectedScopes),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            checked = AppBackupScope.PERSONAL in uiState.selectedScopes,
                            onCheckedChange = { viewModel.toggleScope(AppBackupScope.PERSONAL) },
                            iconTint = AppContentColors.secondaryText(),
                        )
                    }
                }

                item(key = "local_backup", contentType = "local_backup") {
                    AppPreferenceSectionTitle(stringResource(R.string.w16a_wd_local_title))
                    AppPreferenceGroup {
                        AppPreference(
                            icon = rememberSettingsVector(R.drawable.ph_file_arrow_up_24, R.drawable.ms_upload_file_fill_24),
                            title = stringResource(R.string.w16a_wd_export_local),
                            subtitle = stringResource(R.string.w16a_wd_export_local_sub),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            onClick = {
                                exportLocalLauncher.launch(buildWebDavBackupFileName(System.currentTimeMillis()))
                            },
=======
                            onClick = if (!uiState.isBusy) ({
                                exportLocalLauncher.launch(buildWebDavBackupFileName(System.currentTimeMillis()))
                            }) else null,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                            onClick = if (!uiState.isBusy) ({
                                exportLocalLauncher.launch(buildWebDavBackupFileName(System.currentTimeMillis()))
                            }) else null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                            onClick = if (!uiState.isBusy) ({
                                exportLocalLauncher.launch(buildWebDavBackupFileName(System.currentTimeMillis()))
                            }) else null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                            onClick = if (!uiState.isBusy) ({
                                exportLocalLauncher.launch(buildWebDavBackupFileName(System.currentTimeMillis()))
                            }) else null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                            onClick = if (!uiState.isBusy) ({
                                exportLocalLauncher.launch(buildWebDavBackupFileName(System.currentTimeMillis()))
                            }) else null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                            onClick = if (!uiState.isBusy) ({
                                exportLocalLauncher.launch(buildWebDavBackupFileName(System.currentTimeMillis()))
                            }) else null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                            onClick = if (!uiState.isBusy) ({
                                exportLocalLauncher.launch(buildWebDavBackupFileName(System.currentTimeMillis()))
                            }) else null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            iconTint = AppContentColors.secondaryText(),
                        )
                        AppPreferenceDivider(startIndent = 66.dp)
                        AppPreference(
                            icon = rememberSettingsVector(R.drawable.ph_file_arrow_down_24, R.drawable.ms_file_download_24),
                            title = stringResource(R.string.w16a_wd_import_local),
                            subtitle = stringResource(R.string.w16a_wd_import_local_sub),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            onClick = {
                                importLocalLauncher.launch(arrayOf("application/zip", "application/octet-stream"))
                            },
=======
                            onClick = if (!uiState.isBusy) ({
                                importLocalLauncher.launch(arrayOf("application/zip", "application/octet-stream"))
                            }) else null,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                            onClick = if (!uiState.isBusy) ({
                                importLocalLauncher.launch(arrayOf("application/zip", "application/octet-stream"))
                            }) else null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                            onClick = if (!uiState.isBusy) ({
                                importLocalLauncher.launch(arrayOf("application/zip", "application/octet-stream"))
                            }) else null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                            onClick = if (!uiState.isBusy) ({
                                importLocalLauncher.launch(arrayOf("application/zip", "application/octet-stream"))
                            }) else null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                            onClick = if (!uiState.isBusy) ({
                                importLocalLauncher.launch(arrayOf("application/zip", "application/octet-stream"))
                            }) else null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                            onClick = if (!uiState.isBusy) ({
                                importLocalLauncher.launch(arrayOf("application/zip", "application/octet-stream"))
                            }) else null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                            onClick = if (!uiState.isBusy) ({
                                importLocalLauncher.launch(arrayOf("application/zip", "application/octet-stream"))
                            }) else null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            iconTint = AppContentColors.secondaryText(),
                        )
                        AppPreferenceDivider(startIndent = 66.dp)
                        AppPreference(
                            icon = Icons.Outlined.QrCode2,
                            title = stringResource(R.string.w16a_wd_qr_sync),
                            subtitle = stringResource(R.string.w16a_wd_qr_sync_sub),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            onClick = { showQrTransferDialog = true },
=======
                            onClick = if (!uiState.isBusy) ({ showQrTransferDialog = true }) else null,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                            onClick = if (!uiState.isBusy) ({ showQrTransferDialog = true }) else null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                            onClick = if (!uiState.isBusy) ({ showQrTransferDialog = true }) else null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                            onClick = if (!uiState.isBusy) ({ showQrTransferDialog = true }) else null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                            onClick = if (!uiState.isBusy) ({ showQrTransferDialog = true }) else null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                            onClick = if (!uiState.isBusy) ({ showQrTransferDialog = true }) else null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                            onClick = if (!uiState.isBusy) ({ showQrTransferDialog = true }) else null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            iconTint = AppContentColors.secondaryText(),
                        )
                    }
                }

                item(key = "webdav_config", contentType = "webdav_config") {
                    AppPreferenceSectionTitle(stringResource(R.string.w16a_wd_cloud_cfg))
                    AppPreferenceGroup {
                        AppSwitchPreference(
                            icon = rememberSettingsVector(R.drawable.ph_cloud_24, R.drawable.ms_cloud_fill_24),
                            title = stringResource(R.string.w16a_wd_auto_bak),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            subtitle = stringResource(R.string.w16a_wd_auto_bak_sub),
                            checked = uiState.config.enabled,
=======
                            subtitle = stringResource(if (ready) R.string.w16a_wd_auto_bak_sub else R.string.webdav_setup_required),
                            checked = uiState.config.enabled,
                            enabled = !uiState.isBusy && (ready || uiState.config.enabled),
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                            subtitle = stringResource(if (ready) R.string.w16a_wd_auto_bak_sub else R.string.webdav_setup_required),
                            checked = uiState.config.enabled,
                            enabled = !uiState.isBusy && (ready || uiState.config.enabled),
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                            subtitle = stringResource(if (ready) R.string.w16a_wd_auto_bak_sub else R.string.webdav_setup_required),
                            checked = uiState.config.enabled,
                            enabled = !uiState.isBusy && (ready || uiState.config.enabled),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                            subtitle = stringResource(if (ready) R.string.w16a_wd_auto_bak_sub else R.string.webdav_setup_required),
                            checked = uiState.config.enabled,
                            enabled = !uiState.isBusy && (ready || uiState.config.enabled),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                            subtitle = stringResource(if (ready) R.string.w16a_wd_auto_bak_sub else R.string.webdav_setup_required),
                            checked = uiState.config.enabled,
                            enabled = !uiState.isBusy && (ready || uiState.config.enabled),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                            subtitle = stringResource(if (ready) R.string.w16a_wd_auto_bak_sub else R.string.webdav_setup_required),
                            checked = uiState.config.enabled,
                            enabled = !uiState.isBusy && (ready || uiState.config.enabled),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                            subtitle = stringResource(if (ready) R.string.w16a_wd_auto_bak_sub else R.string.webdav_setup_required),
                            checked = uiState.config.enabled,
                            enabled = !uiState.isBusy && (ready || uiState.config.enabled),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            onCheckedChange = { viewModel.setEnabled(it) },
                            iconTint = AppContentColors.secondaryText(),
                        )
                        AppPreferenceDivider(startIndent = 66.dp)
                        AppPreference(
                            icon = rememberSettingsVector(R.drawable.ph_hard_drives_24, R.drawable.ms_storage_fill_24),
                            title = stringResource(R.string.w16a_wd_server),
                            value = uiState.config.baseUrl.ifBlank { stringResource(R.string.w8s_push_unconfigured) },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            onClick = {
                                editMode = WebDavEditMode.SERVER
                                showEditDialog = true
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
                                editMode = WebDavEditMode.SERVER
                                showEditDialog = true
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
                        AppPreferenceDivider(startIndent = 66.dp)
                        AppPreference(
                            icon = rememberSettingsVector(R.drawable.ph_user_24, R.drawable.ms_person_fill_24),
                            title = stringResource(R.string.vp_cmt_label_username),
                            value = uiState.config.username.ifBlank { stringResource(R.string.w8s_push_unconfigured) },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            onClick = {
                                editMode = WebDavEditMode.ACCOUNT
                                showEditDialog = true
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
                                editMode = WebDavEditMode.ACCOUNT
                                showEditDialog = true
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
                        AppPreferenceDivider(startIndent = 66.dp)
                        AppPreference(
                            icon = rememberSettingsVector(R.drawable.ph_folder_open_24, R.drawable.ms_drive_folder_upload_fill_24),
                            title = stringResource(R.string.w16a_wd_remote_dir),
                            value = uiState.config.remoteDir,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            onClick = {
                                editMode = WebDavEditMode.REMOTE_DIR
                                showEditDialog = true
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
                                editMode = WebDavEditMode.REMOTE_DIR
                                showEditDialog = true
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
                        AppPreferenceDivider(startIndent = 66.dp)
                        AppPreference(
                            icon = rememberSettingsVector(R.drawable.ph_stack_24, R.drawable.ms_layers_24),
                            title = stringResource(R.string.w16a_wd_keep_cnt),
                            value = if (uiState.config.maxRemoteBackups <= 0) {
                                stringResource(R.string.w16a_unlimited)
                            } else {
                                stringResource(R.string.w16a_wd_latest_n_fmt, uiState.config.maxRemoteBackups)
                            },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            onClick = { showRetentionDialog = true },
=======
                            onClick = if (!uiState.isBusy) ({ showRetentionDialog = true }) else null,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                            onClick = if (!uiState.isBusy) ({ showRetentionDialog = true }) else null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                            onClick = if (!uiState.isBusy) ({ showRetentionDialog = true }) else null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                            onClick = if (!uiState.isBusy) ({ showRetentionDialog = true }) else null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                            onClick = if (!uiState.isBusy) ({ showRetentionDialog = true }) else null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                            onClick = if (!uiState.isBusy) ({ showRetentionDialog = true }) else null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                            onClick = if (!uiState.isBusy) ({ showRetentionDialog = true }) else null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            iconTint = AppContentColors.secondaryText(),
                        )
                    }
                }

                item(key = "webdav_actions", contentType = "webdav_actions") {
                    AppPreferenceSectionTitle(stringResource(R.string.w16a_wd_actions))
                    AppPreferenceGroup {
                        AppPreference(
                            icon = rememberSettingsVector(R.drawable.ph_cloud_check_24) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                                rememberOriginalThemeAwareSettingsIcon(R.drawable.ms_cloud_done_24, MiuixIcons.UploadCloud)
                            },
                            title = stringResource(R.string.w16a_wd_test_conn),
                            subtitle = stringResource(R.string.w16a_wd_test_conn_sub),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            onClick = { viewModel.testConnection() },
=======
                            onClick = if (!uiState.isBusy) ({ viewModel.testConnection() }) else null,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                            onClick = if (!uiState.isBusy) ({ viewModel.testConnection() }) else null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                            onClick = if (!uiState.isBusy) ({ viewModel.testConnection() }) else null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                                rememberOriginalThemeAwareSettingsIcon(R.drawable.ms_cloud_done_24, MiuixIcons.Symbol.UploadCloud.toCachedImageVector())
                            },
                            title = stringResource(R.string.w16a_wd_test_conn),
                            subtitle = stringResource(R.string.w16a_wd_test_conn_sub),
                            onClick = if (!uiState.isBusy) ({ viewModel.testConnection() }) else null,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            iconTint = AppContentColors.secondaryText(),
                        )
                        AppPreferenceDivider(startIndent = 66.dp)
                        AppPreference(
                            icon = rememberSettingsVector(R.drawable.ph_archive_24, R.drawable.ms_backup_fill_24),
                            title = stringResource(R.string.w16a_wd_upload_now),
                            subtitle = stringResource(R.string.w16a_wd_upload_now_sub),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            onClick = { viewModel.backupNow() },
=======
                            onClick = if (!uiState.isBusy) ({ viewModel.backupNow() }) else null,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                            onClick = if (!uiState.isBusy) ({ viewModel.backupNow() }) else null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                            onClick = if (!uiState.isBusy) ({ viewModel.backupNow() }) else null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                            onClick = if (!uiState.isBusy) ({ viewModel.backupNow() }) else null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                            onClick = if (!uiState.isBusy) ({ viewModel.backupNow() }) else null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                            onClick = if (!uiState.isBusy) ({ viewModel.backupNow() }) else null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                            onClick = if (!uiState.isBusy) ({ viewModel.backupNow() }) else null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            iconTint = AppContentColors.secondaryText(),
                        )
                        AppPreferenceDivider(startIndent = 66.dp)
                        AppPreference(
                            icon = rememberSettingsVector(R.drawable.ph_clock_clockwise_24) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                                rememberOriginalThemeAwareSettingsIcon(R.drawable.ms_settings_backup_restore_24, MiuixIcons.Reset)
                            },
                            title = stringResource(R.string.w16a_wd_restore_latest),
                            subtitle = stringResource(R.string.w16a_wd_restore_latest_sub),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            onClick = { showRestoreLatestConfirm = true },
=======
                            onClick = if (!uiState.isBusy) ({ showRestoreLatestConfirm = true }) else null,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                            onClick = if (!uiState.isBusy) ({ showRestoreLatestConfirm = true }) else null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                            onClick = if (!uiState.isBusy) ({ showRestoreLatestConfirm = true }) else null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                                rememberOriginalThemeAwareSettingsIcon(R.drawable.ms_settings_backup_restore_24, MiuixIcons.Symbol.Reset.toCachedImageVector())
                            },
                            title = stringResource(R.string.w16a_wd_restore_latest),
                            subtitle = stringResource(R.string.w16a_wd_restore_latest_sub),
                            onClick = if (!uiState.isBusy) ({ showRestoreLatestConfirm = true }) else null,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            iconTint = AppContentColors.secondaryText(),
                        )
                        AppPreferenceDivider(startIndent = 66.dp)
                        AppPreference(
                            icon = rememberSettingsVector(R.drawable.ph_arrows_clockwise_24, R.drawable.ms_refresh_fill_24),
                            title = stringResource(R.string.w16a_wd_refresh_list),
                            subtitle = stringResource(R.string.w16a_wd_refresh_list_sub),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            onClick = { viewModel.refreshRemoteBackups() },
=======
                            onClick = if (!uiState.isBusy) ({ viewModel.refreshRemoteBackups() }) else null,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                            onClick = if (!uiState.isBusy) ({ viewModel.refreshRemoteBackups() }) else null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                            onClick = if (!uiState.isBusy) ({ viewModel.refreshRemoteBackups() }) else null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                            onClick = if (!uiState.isBusy) ({ viewModel.refreshRemoteBackups() }) else null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                            onClick = if (!uiState.isBusy) ({ viewModel.refreshRemoteBackups() }) else null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                            onClick = if (!uiState.isBusy) ({ viewModel.refreshRemoteBackups() }) else null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                            onClick = if (!uiState.isBusy) ({ viewModel.refreshRemoteBackups() }) else null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            iconTint = AppContentColors.secondaryText(),
                        )
                    }
                }

                item(key = "remote_list", contentType = "remote_list") {
                    AppPreferenceSectionTitle(stringResource(R.string.w16a_wd_snapshots_title))
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    AppPreferenceGroup {
                        if (uiState.remoteBackups.isEmpty()) {
=======
                    if (uiState.remoteBackups.isEmpty()) {
                        AppPreferenceGroup {
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                    if (uiState.remoteBackups.isEmpty()) {
                        AppPreferenceGroup {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    if (uiState.remoteBackups.isEmpty()) {
                        AppPreferenceGroup {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    if (uiState.remoteBackups.isEmpty()) {
                        AppPreferenceGroup {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    if (uiState.remoteBackups.isEmpty()) {
                        AppPreferenceGroup {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    if (uiState.remoteBackups.isEmpty()) {
                        AppPreferenceGroup {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    if (uiState.remoteBackups.isEmpty()) {
                        AppPreferenceGroup {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            AppPreference(
                                icon = rememberSettingsVector(R.drawable.ph_package_24, R.drawable.ms_inventory2_fill_24),
                                title = stringResource(R.string.w16a_wd_no_snapshots),
                                value = stringResource(R.string.w16a_wd_no_snapshots_hint),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                                onClick = null,
                                iconTint = AppContentColors.secondaryText(),
                                showChevron = false,
                            )
                        } else {
                            val visibleEntries = uiState.remoteBackups.take(12)
                            visibleEntries.forEachIndexed { index, entry ->
                                val timeLabel = formatBackupTimestamp(entry.lastModifiedEpochMs)
                                val sizeLabel = formatBackupSize(entry.sizeBytes)
                                AppPreference(
                                    icon = rememberSettingsVector(R.drawable.ph_folders_24, R.drawable.ms_folder_copy_fill_24),
                                    title = entry.fileName,
                                    subtitle = stringResource(R.string.w16a_wd_snap_meta_fmt, timeLabel, sizeLabel),
                                    onClick = { selectedRemoteEntry = entry },
                                    iconTint = AppContentColors.secondaryText(),
                                )
                                if (index != visibleEntries.lastIndex) {
                                    AppPreferenceDivider(startIndent = 66.dp)
                                }
                            }
                        }
                    }
                }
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
                                showChevron = false,
                            )
                        }
                    }
                }
                items(
                    items = uiState.remoteBackups,
                    key = { it.fileName },
                    contentType = { "remote_snapshot" },
                ) { entry ->
                    AppPreferenceGroup {
                        AppPreference(
                            icon = rememberSettingsVector(R.drawable.ph_folders_24, R.drawable.ms_folder_copy_fill_24),
                            title = entry.fileName,
                            subtitle = stringResource(
                                R.string.w16a_wd_snap_meta_fmt,
                                formatBackupTimestamp(entry.lastModifiedEpochMs),
                                formatBackupSize(entry.sizeBytes),
                            ),
                            onClick = if (!uiState.isBusy) ({ selectedRemoteEntry = entry }) else null,
                        )
                    }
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

    if (showEditDialog) {
        val dialogTitle = when (editMode) {
            WebDavEditMode.SERVER -> localizedString(R.string.w16a_wd_server_url, "服务器地址")
            WebDavEditMode.ACCOUNT -> localizedString(R.string.w16a_wd_account_info, "账号信息")
            WebDavEditMode.REMOTE_DIR -> localizedString(R.string.w16a_wd_remote_dir, "云端文件夹")
        }
        AppAlertDialog(
            onDismissRequest = { showEditDialog = false },
            title = { AppText(dialogTitle, fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    when (editMode) {
                        WebDavEditMode.SERVER -> {
                            AppTextField(
                                value = draftBaseUrl,
                                onValueChange = { draftBaseUrl = it },
                                label = localizedString(R.string.w16a_wd_server_url, "服务器地址"),
                                placeholder = "https://dav.example.com/remote.php/dav/files/<user>",
                                singleLine = true,
                            )
                        }

                        WebDavEditMode.ACCOUNT -> {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                            var passwordVisible by remember { mutableStateOf(false) }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                            var passwordVisible by remember { mutableStateOf(false) }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                            var passwordVisible by remember { mutableStateOf(false) }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                            var passwordVisible by remember { mutableStateOf(false) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                            var passwordVisible by remember { mutableStateOf(false) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                            var passwordVisible by remember { mutableStateOf(false) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                            var passwordVisible by remember { mutableStateOf(false) }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            AppTextField(
                                value = draftUsername,
                                onValueChange = { draftUsername = it },
                                label = localizedString(R.string.vp_cmt_label_username, "用户名"),
                                singleLine = true,
                            )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            AppTextField(
                                value = draftPassword,
                                onValueChange = { draftPassword = it },
                                label = localizedString(R.string.login_password_label, "密码"),
                                singleLine = true,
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
                            com.android.purebilibili.core.ui.components.AppOutlinedTextField(
                                value = draftPassword,
                                onValueChange = { draftPassword = it },
                                label = { AppText(localizedString(R.string.login_password_label, "密码")) },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth(),
                                visualTransformation = if (passwordVisible) {
                                    androidx.compose.ui.text.input.VisualTransformation.None
                                } else {
                                    androidx.compose.ui.text.input.PasswordVisualTransformation()
                                },
                                trailingIcon = {
                                    AppIconButton(onClick = { passwordVisible = !passwordVisible }) {
                                        AppIcon(
                                            imageVector = if (passwordVisible) {
                                                rememberSettingsVector(R.drawable.ph_eye_slash_24, R.drawable.ms_visibility_off_24)
                                            } else {
                                                rememberSettingsVector(R.drawable.ph_eye_24, R.drawable.ms_visibility_24)
                                            },
                                            contentDescription = null,
                                        )
                                    }
                                },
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
                            )
                        }

                        WebDavEditMode.REMOTE_DIR -> {
                            AppTextField(
                                value = draftRemoteDir,
                                onValueChange = { draftRemoteDir = it },
                                label = localizedString(R.string.w16a_wd_remote_dir, "云端文件夹"),
                                placeholder = "/BiliPai/backups",
                                singleLine = true,
                            )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                AppText(stringResource(R.string.w16a_wd_enable_auto), modifier = Modifier.weight(1f))
                                AppSwitch(
                                    checked = draftEnabled,
                                    onCheckedChange = { draftEnabled = it },
                                )
                            }
=======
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
                        }
                    }
                }
            },
            confirmButton = {
                AppDialogAction(
                    onClick = {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        viewModel.saveConfig(
                            WebDavBackupConfig(
                                enabled = draftEnabled,
                                baseUrl = draftBaseUrl,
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
                        val trimmedUrl = draftBaseUrl.trim()
                        if (editMode == WebDavEditMode.SERVER && trimmedUrl.isNotBlank() && !validWebDavBaseUrl(trimmedUrl)) {
                            com.android.purebilibili.core.ui.AppStatusPillBus.showOrToast(
                                context, context.getString(R.string.webdav_invalid_server_url),
                            )
                            return@AppDialogAction
                        }
                        viewModel.saveConfig(
                            WebDavBackupConfig(
                                enabled = uiState.config.enabled,
                                baseUrl = trimmedUrl,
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
                                username = draftUsername,
                                password = draftPassword,
                                remoteDir = draftRemoteDir,
                                maxRemoteBackups = uiState.config.maxRemoteBackups,
                            )
                        )
                        showEditDialog = false
                    },
                ) {
                    AppText(saveLabel)
                }
            },
            dismissButton = {
                AppDialogAction(onClick = { showEditDialog = false }) {
                    AppText(cancelLabel)
                }
            },
        )
    }

    if (showQrTransferDialog) {
        com.android.purebilibili.feature.login.BiliPaiTransferDialog(
            onDismiss = { showQrTransferDialog = false },
            onContinueLogin = { showQrTransferDialog = false },
            defaultContentOnly = true,
        )
    }

    if (showRetentionDialog) {
        AppAlertDialog(
            onDismissRequest = { showRetentionDialog = false },
            title = { AppText(stringResource(R.string.w16a_wd_dlg_keep_title), fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    AppText(
                        stringResource(R.string.w16a_wd_dlg_keep_hint),
                        color = AppContentColors.secondaryText(),
                    )
                    WEBDAV_RETENTION_PRESETS.forEach { preset ->
                        val selected = uiState.config.maxRemoteBackups == preset
                        val label = if (preset <= 0) stringResource(R.string.w16a_wd_keep_all) else stringResource(R.string.w16a_wd_vm_keep_n_fmt, preset)
                        AppDialogAction(
                            onClick = {
                                viewModel.setMaxRemoteBackups(preset)
                                showRetentionDialog = false
                            },
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            AppText(
                                text = if (selected) "✓ $label" else label,
                                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                                color = if (selected) AppContentColors.accent() else AppContentColors.primaryText(),
                            )
                        }
                    }
                }
            },
            confirmButton = {
                AppDialogAction(onClick = { showRetentionDialog = false }) {
                    AppText(cancelLabel)
                }
            },
        )
    }

    if (showRestoreLatestConfirm) {
        val scopeSummary = uiState.selectedScopes.joinToString("、") { it.label }
        AppAlertDialog(
            onDismissRequest = { showRestoreLatestConfirm = false },
            title = { AppText(stringResource(R.string.w16a_wd_confirm_rest_latest), fontWeight = FontWeight.Bold) },
            text = {
                AppText(stringResource(R.string.w16a_wd_confirm_rest_msg_fmt, scopeSummary))
            },
            confirmButton = {
                AppDialogAction(
                    onClick = {
                        showRestoreLatestConfirm = false
                        viewModel.restoreLatest()
                    },
                ) {
                    AppText(stringResource(R.string.w16a_wd_confirm_restore_btn))
                }
            },
            dismissButton = {
                AppDialogAction(onClick = { showRestoreLatestConfirm = false }) {
                    AppText(cancelLabel)
                }
            },
        )
    }

    selectedRemoteEntry?.let { entry ->
        val scopeSummary = uiState.selectedScopes.joinToString("、") { it.label }
        AppAlertDialog(
            onDismissRequest = { selectedRemoteEntry = null },
            title = { AppText(stringResource(R.string.w16a_wd_manage_snap), fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    AppText(entry.fileName, fontWeight = FontWeight.Medium)
                    AppText(
                        "${formatBackupTimestamp(entry.lastModifiedEpochMs)} · ${formatBackupSize(entry.sizeBytes)}",
                        color = AppContentColors.secondaryText(),
                    )
                    AppText(stringResource(R.string.w16a_wd_snap_rest_msg_fmt, scopeSummary))
                }
            },
            confirmButton = {
                AppDialogAction(
                    onClick = {
                        selectedRemoteEntry = null
                        viewModel.restoreRemoteBackup(entry)
                    },
                ) {
                    AppText(stringResource(R.string.w16a_wd_restore_this))
                }
            },
            dismissButton = {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AppDialogAction(
                        onClick = {
                            selectedRemoteEntry = null
<<<<<<< HEAD
                            viewModel.deleteRemoteBackup(entry)
=======
                            pendingDeleteRemoteEntry = entry
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
                        },
                    ) {
                        AppText(stringResource(R.string.w11_delete), color = MaterialTheme.colorScheme.error)
                    }
                    AppDialogAction(onClick = { selectedRemoteEntry = null }) {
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
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    AppDialogAction(
                        onClick = {
                            selectedRemoteEntry = null
                            pendingDeleteRemoteEntry = entry
                        },
                        modifier = Modifier.weight(1f),
                        tone = com.android.purebilibili.core.ui.AppDialogActionTone.DESTRUCTIVE,
                    ) {
                        AppText(stringResource(R.string.w11_delete))
                    }
                    AppDialogAction(
                        onClick = { selectedRemoteEntry = null },
                        modifier = Modifier.weight(1f),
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
                        AppText(cancelLabel)
                    }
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
    pendingDeleteRemoteEntry?.let { entry ->
        AppAlertDialog(
            onDismissRequest = { pendingDeleteRemoteEntry = null },
            title = { AppText(stringResource(R.string.w11_delete), fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.error) },
            text = { AppText(entry.fileName) },
            confirmButton = {
                AppDialogAction(
                    onClick = {
                        pendingDeleteRemoteEntry = null
                        viewModel.deleteRemoteBackup(entry)
                    },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                ) {
                    AppText(stringResource(R.string.w11_delete), color = MaterialTheme.colorScheme.error)
=======
                    tone = com.android.purebilibili.core.ui.AppDialogActionTone.DESTRUCTIVE,
                ) {
                    AppText(stringResource(R.string.w11_delete))
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    tone = com.android.purebilibili.core.ui.AppDialogActionTone.DESTRUCTIVE,
                ) {
                    AppText(stringResource(R.string.w11_delete))
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    tone = com.android.purebilibili.core.ui.AppDialogActionTone.DESTRUCTIVE,
                ) {
                    AppText(stringResource(R.string.w11_delete))
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    tone = com.android.purebilibili.core.ui.AppDialogActionTone.DESTRUCTIVE,
                ) {
                    AppText(stringResource(R.string.w11_delete))
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    tone = com.android.purebilibili.core.ui.AppDialogActionTone.DESTRUCTIVE,
                ) {
                    AppText(stringResource(R.string.w11_delete))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    tone = com.android.purebilibili.core.ui.AppDialogActionTone.DESTRUCTIVE,
                ) {
                    AppText(stringResource(R.string.w11_delete))
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                }
            },
            dismissButton = {
                AppDialogAction(onClick = { pendingDeleteRemoteEntry = null }) {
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
    uiState.pendingLocalRestore?.let { session ->
        val inspection = session.inspection
        val detectedLabels = inspection.detectedScopes.joinToString("、") { it.label }.ifBlank { localizedString(R.string.w12_unknown, "未知") }
        val selectedLabels = uiState.selectedScopes.joinToString("、") { it.label }
        val versionSummary = inspection.manifest?.appVersion?.takeIf { it.isNotBlank() }?.let { stringResource(R.string.w16a_shr_prev_ver_fmt, it) }
            ?: if (inspection.isLegacyV1) stringResource(R.string.w16a_wd_fmt_v1) else stringResource(R.string.w16a_wd_fmt_v2)
        AppAlertDialog(
            onDismissRequest = { viewModel.dismissLocalRestore() },
            title = { AppText(stringResource(R.string.w16a_wd_confirm_local_rest), fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    AppText(versionSummary)
                    AppText(stringResource(R.string.w16a_wd_detected_items_fmt, inspection.restorableEntryCount, detectedLabels))
                    AppText(stringResource(R.string.w16a_wd_will_rest_fmt, selectedLabels))
                }
            },
            confirmButton = {
                AppDialogAction(
                    onClick = { viewModel.confirmLocalRestore() },
                ) {
                    AppText(stringResource(R.string.w16a_wd_confirm_restore_btn))
                }
            },
            dismissButton = {
                AppDialogAction(onClick = { viewModel.dismissLocalRestore() }) {
                    AppText(cancelLabel)
                }
            },
        )
    }
}
