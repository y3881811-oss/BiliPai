package com.android.purebilibili.feature.settings
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.android.purebilibili.core.store.TokenManager
import com.android.purebilibili.core.ui.AppAlertDialog
import com.android.purebilibili.core.ui.components.AppPreferenceDivider
import com.android.purebilibili.core.ui.components.AppPreferenceSectionTitle
import com.android.purebilibili.core.ui.components.AppSwitchPreference
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.ui.components.AppTextButton
import com.android.purebilibili.feature.settings.ui.SettingsPageScaffold
import com.android.purebilibili.R
import com.android.purebilibili.core.util.localizedString
import androidx.compose.ui.res.stringResource
import com.android.purebilibili.core.ui.AppStatusPillBus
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

@Composable
internal fun SpacePrivacySettingsScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    model: SpacePrivacyViewModel = viewModel(),
) {
    val context = LocalContext.current
    val identity by TokenManager.accountIdentity.collectAsStateWithLifecycle()
    val rawState by model.state.collectAsStateWithLifecycle()
    val state = rawState.takeIf { it.identity == identity } ?: SpacePrivacyUiState(identity = identity, loading = true)
    LaunchedEffect(model) { model.load() }
    LaunchedEffect(model, context) {
        model.events.collect { message ->
            AppStatusPillBus.showOrToast(context, message)
        }
    }
    SpacePrivacySettingsContent(state, model::change, model::save, model::load, onBack, modifier)
}

@Composable
internal fun SpacePrivacySettingsContent(
    state: SpacePrivacyUiState,
    onChange: (SpacePrivacyOption, Boolean) -> Unit,
    onSave: () -> Unit,
    onReload: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var confirmDiscard by rememberSaveable(state.identity.mid, state.identity.generation) { mutableStateOf(false) }
    val dirty = state.changes.isNotEmpty()
    val requestBack: () -> Unit = {
        if (!state.saving) {
            if (dirty) confirmDiscard = true else onBack()
        }
    }
    SettingsLocalBackHandler(enabled = dirty || state.saving, onBackCompleted = requestBack)
    SettingsPageScaffold(
        title = settingsDestinationCopy(SettingsSearchTarget.SPACE_PRIVACY).title,
        onBack = requestBack,
        backContentDescription = localizedString(R.string.w11_back, "返回"),
        bottomContentPadding = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding(),
        modifier = modifier,
        actions = {
            AppTextButton(onClick = onSave, enabled = dirty && !state.saving && !state.loading) {
                AppText(if (state.saving) localizedString(R.string.w12_saving, "保存中…") else localizedString(R.string.w11_save, "保存"))
            }
        },
        lazyListContent = {
            item(key = "account") {
                val uid = state.identity.mid ?: 0L
                AppText(
                    if (uid > 0L) stringResource(R.string.w16b_priv_uid_banner_fmt, uid)
                    else localizedString(R.string.w16b_priv_login_banner, "请先登录后管理空间公开范围。"),
                    modifier = Modifier.padding(16.dp),
                )
            }
            state.error?.let { error -> item(key = "error") { AppText(error, Modifier.padding(16.dp)) } }
            if (state.loading) {
                item(key = "loading") { AppText(stringResource(R.string.w16b_priv_loading), Modifier.padding(16.dp)) }
            }
            if ((state.identity.mid ?: 0L) > 0L && !state.loading) {
                item(key = "reload") {
                    AppTextButton(onClick = onReload, enabled = !state.saving && !dirty) {
                        AppText(if (state.original == null) localizedString(R.string.w11_retry, "重试") else localizedString(R.string.w14_reload_short, "重新读取"))
                    }
                }
            }
            if (state.original != null) {
                SpacePrivacyGroup.entries.forEach { group ->
                    item(key = group.name) {
                        AppPreferenceSectionTitle(group.title)
                        SettingsCardGroup {
                            SpacePrivacyOption.entries.filter { it.group == group }.forEachIndexed { index, option ->
                                if (index > 0) AppPreferenceDivider()
                                val checked = option.checked(state.draft[option.field])
                                AppSwitchPreference(
                                    icon = rememberSettingsSemanticIcon(
                                        if (checked == true) SettingsIconRole.SPACE_PRIVACY
                                        else SettingsIconRole.SPACE_PRIVACY_HIDDEN
                                    ),
                                    title = option.title,
                                    subtitle = if (checked == null) stringResource(R.string.w16b_priv_opt_unavail) else null,
                                    checked = checked == true,
                                    onCheckedChange = { onChange(option, it) },
                                    enabled = checked != null && !state.loading && !state.saving,
                                )
                            }
                        }
                    }
                }
            }
        },
    )
    if (confirmDiscard) {
        AppAlertDialog(
            onDismissRequest = { confirmDiscard = false },
            title = { AppText(stringResource(R.string.w9v_menu_discard_title)) },
            text = { AppText(stringResource(R.string.w16b_priv_unsaved_desc)) },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            confirmButton = { AppTextButton(onClick = { confirmDiscard = false; onBack() }) { AppText(localizedString(R.string.w9v_menu_discard, "放弃修改")) } },
            dismissButton = { AppTextButton(onClick = { confirmDiscard = false }) { AppText(localizedString(R.string.w11_continue_edit, "继续编辑")) } },
=======
            confirmButton = { AppDialogAction(onClick = { confirmDiscard = false; onBack() }) { AppText(localizedString(R.string.w9v_menu_discard, "放弃修改")) } },
            dismissButton = { AppDialogAction(onClick = { confirmDiscard = false }) { AppText(localizedString(R.string.w11_continue_edit, "继续编辑")) } },
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            confirmButton = { AppDialogAction(onClick = { confirmDiscard = false; onBack() }) { AppText(localizedString(R.string.w9v_menu_discard, "放弃修改")) } },
            dismissButton = { AppDialogAction(onClick = { confirmDiscard = false }) { AppText(localizedString(R.string.w11_continue_edit, "继续编辑")) } },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            confirmButton = { AppDialogAction(onClick = { confirmDiscard = false; onBack() }) { AppText(localizedString(R.string.w9v_menu_discard, "放弃修改")) } },
            dismissButton = { AppDialogAction(onClick = { confirmDiscard = false }) { AppText(localizedString(R.string.w11_continue_edit, "继续编辑")) } },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            confirmButton = { AppDialogAction(onClick = { confirmDiscard = false; onBack() }) { AppText(localizedString(R.string.w9v_menu_discard, "放弃修改")) } },
            dismissButton = { AppDialogAction(onClick = { confirmDiscard = false }) { AppText(localizedString(R.string.w11_continue_edit, "继续编辑")) } },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            confirmButton = { AppDialogAction(onClick = { confirmDiscard = false; onBack() }) { AppText(localizedString(R.string.w9v_menu_discard, "放弃修改")) } },
            dismissButton = { AppDialogAction(onClick = { confirmDiscard = false }) { AppText(localizedString(R.string.w11_continue_edit, "继续编辑")) } },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            confirmButton = { AppDialogAction(onClick = { confirmDiscard = false; onBack() }) { AppText(localizedString(R.string.w9v_menu_discard, "放弃修改")) } },
            dismissButton = { AppDialogAction(onClick = { confirmDiscard = false }) { AppText(localizedString(R.string.w11_continue_edit, "继续编辑")) } },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        )
    }
}
