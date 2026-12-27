package com.android.purebilibili.feature.plugin

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.*
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.ui.graphics.vector.ImageVector
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.ui.graphics.vector.ImageVector
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.ui.graphics.vector.ImageVector
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.ui.graphics.vector.ImageVector
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.ui.graphics.vector.ImageVector
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.ui.graphics.vector.ImageVector
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.android.purebilibili.R
import com.android.purebilibili.core.store.ContentFilterRules
import com.android.purebilibili.core.store.ContentFilterScope
import com.android.purebilibili.core.store.ContentFilterSnapshot
import com.android.purebilibili.core.ui.AppAlertDialog
import com.android.purebilibili.core.ui.components.*
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.feature.settings.SettingsIconRole
import com.android.purebilibili.feature.settings.rememberSettingsSemanticIcon
import kotlinx.coroutines.launch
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
import com.android.purebilibili.core.store.LiveBlockField
import com.android.purebilibili.core.store.RecommendationBlockField
import com.android.purebilibili.feature.home.RecommendationBlockPreference
import com.android.purebilibili.feature.live.LiveBlockPreference
import com.android.purebilibili.feature.settings.SettingsIconRole
import com.android.purebilibili.feature.settings.rememberSettingsSemanticIcon
import kotlinx.coroutines.launch
import com.android.purebilibili.core.ui.AppDialogAction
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

@Composable
internal fun SharedContentFilterPreferences() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val rules by remember(context) { ContentFilterRules.observeSettings(context) }
        .collectAsStateWithLifecycle<ContentFilterSnapshot?>(initialValue = null)
    var editing by rememberSaveable { mutableStateOf(false) }
    var text by rememberSaveable { mutableStateOf("") }
    var video by rememberSaveable { mutableStateOf(false) }
    var comment by rememberSaveable { mutableStateOf(true) }
    var danmaku by rememberSaveable { mutableStateOf(false) }
    var dynamic by rememberSaveable { mutableStateOf(false) }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    var editor by rememberSaveable { mutableStateOf<String?>(null) }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    var editor by rememberSaveable { mutableStateOf<String?>(null) }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    var editor by rememberSaveable { mutableStateOf<String?>(null) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    var editor by rememberSaveable { mutableStateOf<String?>(null) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    var editor by rememberSaveable { mutableStateOf<String?>(null) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    var editor by rememberSaveable { mutableStateOf<String?>(null) }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    AppPreference(
        title = stringResource(R.string.w15_cf_shared_kw),
        subtitle = stringResource(R.string.w15_cf_shared_kw_sub),
        value = rules?.let { stringResource(R.string.w15_ad_count_items_fmt, it.keywords.size) } ?: stringResource(R.string.w15_loading),
        icon = rememberSettingsSemanticIcon(SettingsIconRole.COMMENT_BLOCKED_KEYWORDS),
        onClick = rules?.let { current -> {
            text = current.keywords.joinToString("\n")
            video = ContentFilterScope.VIDEO in current.scopes
            comment = ContentFilterScope.COMMENT in current.scopes
            danmaku = ContentFilterScope.DANMAKU in current.scopes
            dynamic = ContentFilterScope.DYNAMIC in current.scopes
            editing = true
        } },
    )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    LegacyContentKeywordEditors(rules)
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
    LegacyPreferenceEntry(
        title = stringResource(R.string.w15_cf_legacy_ad_kw),
        subtitle = stringResource(R.string.w15_cf_legacy_ad_desc),
        value = rules?.adVideoKeywords?.count { it.isNotBlank() },
        icon = rememberSettingsSemanticIcon(SettingsIconRole.BUILD_SOURCE),
        enabled = rules != null,
        onClick = {
            text = rules!!.adVideoKeywords.joinToString("\n")
            editor = "ad"
        },
    )
    LegacyPreferenceEntry(
        title = stringResource(R.string.w15_cf_legacy_dm_kw),
        subtitle = stringResource(R.string.w15_cf_legacy_dm_desc),
        value = rules?.legacyDanmakuKeywords?.count { it.isNotBlank() },
        icon = rememberSettingsSemanticIcon(SettingsIconRole.PIP_DANMAKU),
        enabled = rules != null,
        onClick = {
            text = rules!!.legacyDanmakuKeywords.joinToString("\n")
            editor = "danmaku"
        },
    )
    LegacyPreferenceEntry(
        title = stringResource(R.string.w15_cf_legacy_video_regex),
        subtitle = stringResource(R.string.w15_cf_legacy_video_desc),
        value = rules?.videoTitlePattern?.lineSequence()?.map(String::trim)?.filter(String::isNotEmpty)?.count(),
        icon = rememberSettingsSemanticIcon(SettingsIconRole.BUILD_SOURCE),
        enabled = rules != null,
        onClick = {
            text = rules!!.videoTitlePattern
            editor = "video"
        },
    )
    RecommendationBlockPreference(RecommendationBlockField.UP_NAME)
    LiveBlockPreference(LiveBlockField.TITLE)
    LiveBlockPreference(LiveBlockField.UP_NAME)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    LiveBlockPreference(LiveBlockField.AREA)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    LiveBlockPreference(LiveBlockField.AREA)
    AppSwitchPreference(
        title = stringResource(R.string.live_block_area_recommend_only),
        subtitle = stringResource(R.string.live_block_area_recommend_only_desc),
        checked = rules?.liveAreaBlocksRecommendOnly ?: true,
        enabled = rules != null,
        onCheckedChange = { enabled ->
            scope.launch {
                ContentFilterRules.saveLiveAreaBlocksRecommendOnly(context, enabled)
            }
        },
    )
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    LegacyContentKeywordEditorDialog(
        editor = editor,
        text = text,
        onTextChange = { text = it },
        onDismiss = { editor = null },
    )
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
    if (editing) AppAlertDialog(
        onDismissRequest = { editing = false },
        title = { AppText(stringResource(R.string.w15_cf_shared_kw)) },
        text = {
            Column {
                AppText(stringResource(R.string.w15_cf_shared_kw_desc))
                AppTextField(value = text, onValueChange = { text = it }, label = stringResource(R.string.w15_cf_kw_label),
                    singleLine = false, minLines = 3, maxLines = 5)
                AppSwitchPreference(title = stringResource(R.string.w15_cf_scope_video), checked = video, onCheckedChange = { video = it },
                    icon = rememberSettingsSemanticIcon(SettingsIconRole.PLAYBACK))
                AppSwitchPreference(title = stringResource(R.string.w15_cf_scope_comment), checked = comment, onCheckedChange = { comment = it },
                    icon = rememberSettingsSemanticIcon(SettingsIconRole.INTERACTION_COMMENT))
                AppSwitchPreference(title = stringResource(R.string.w15_cf_scope_danmaku), checked = danmaku, onCheckedChange = { danmaku = it },
                    icon = rememberSettingsSemanticIcon(SettingsIconRole.PIP_DANMAKU))
                AppSwitchPreference(title = stringResource(R.string.w15_cf_scope_dynamic), checked = dynamic, onCheckedChange = { dynamic = it },
                    icon = rememberSettingsSemanticIcon(SettingsIconRole.DYNAMIC_PREVIEW_TEXT))
            }
        },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        confirmButton = { AppTextButton(onClick = {
=======
        confirmButton = { AppDialogAction(onClick = {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        confirmButton = { AppDialogAction(onClick = {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        confirmButton = { AppDialogAction(onClick = {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        confirmButton = { AppDialogAction(onClick = {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        confirmButton = { AppDialogAction(onClick = {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        confirmButton = { AppDialogAction(onClick = {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            scope.launch {
                ContentFilterRules.save(context, text, buildSet {
                    if (video) add(ContentFilterScope.VIDEO)
                    if (comment) add(ContentFilterScope.COMMENT)
                    if (danmaku) add(ContentFilterScope.DANMAKU)
                    if (dynamic) add(ContentFilterScope.DYNAMIC)
                })
                editing = false
            }
        }, enabled = video || comment || danmaku || dynamic || text.isBlank()) { AppText(stringResource(R.string.w15_save)) } },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        dismissButton = { AppTextButton(onClick = { editing = false }) { AppText(stringResource(R.string.w15_cancel)) } },
=======
        dismissButton = { AppDialogAction(onClick = { editing = false }) { AppText(stringResource(R.string.w15_cancel)) } },
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        dismissButton = { AppDialogAction(onClick = { editing = false }) { AppText(stringResource(R.string.w15_cancel)) } },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        dismissButton = { AppDialogAction(onClick = { editing = false }) { AppText(stringResource(R.string.w15_cancel)) } },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        dismissButton = { AppDialogAction(onClick = { editing = false }) { AppText(stringResource(R.string.w15_cancel)) } },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        dismissButton = { AppDialogAction(onClick = { editing = false }) { AppText(stringResource(R.string.w15_cancel)) } },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        dismissButton = { AppDialogAction(onClick = { editing = false }) { AppText(stringResource(R.string.w15_cancel)) } },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    )
}

@Composable
internal fun RepeatedReplyFilterPreference() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val rules by remember(context) { ContentFilterRules.observeSettings(context) }
        .collectAsStateWithLifecycle<ContentFilterSnapshot?>(initialValue = null)
    AppSwitchPreference(
        title = stringResource(R.string.repeated_reply_filter_title),
        subtitle = stringResource(R.string.repeated_reply_filter_description),
        checked = rules?.filterRepeatedReplies == true,
        enabled = rules != null,
        onCheckedChange = { enabled ->
            scope.launch { ContentFilterRules.saveRepeatedReplyFilter(context, enabled) }
        },
        icon = rememberSettingsSemanticIcon(SettingsIconRole.REPEATED_COMMENT_FILTER),
    )
}

@Composable
internal fun SharedBlockedUsersPreference() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val repository = remember(context) { com.android.purebilibili.data.repository.BlockedUpRepository.getInstance(context) }
    val users by remember(repository) { repository.getAllBlockedUps() }
        .collectAsStateWithLifecycle<List<com.android.purebilibili.core.database.entity.BlockedUp>?>(initialValue = null)
    var editing by rememberSaveable { mutableStateOf(false) }
    var text by rememberSaveable { mutableStateOf("") }
    val lines = remember(text) { text.lineSequence().map(String::trim).filter(String::isNotEmpty).toList() }
    val valid = lines.all { it.toLongOrNull()?.let { mid -> mid > 0L } == true }
    AppPreference(
        title = stringResource(R.string.w15_cf_user_blacklist), subtitle = stringResource(R.string.w15_cf_user_blacklist_sub),
        value = users?.let { stringResource(R.string.w15_ad_count_items_fmt, it.size) } ?: stringResource(R.string.w15_loading),
        icon = rememberSettingsSemanticIcon(SettingsIconRole.BLOCKED_LIST),
        onClick = users?.let { current -> {
            text = current.joinToString("\n") { it.mid.toString() }
            editing = true
        } },
    )
    if (editing) AppAlertDialog(
        onDismissRequest = { editing = false },
        title = { AppText(stringResource(R.string.w15_cf_user_blacklist)) },
        text = { Column {
            AppText(stringResource(R.string.w15_cf_user_blacklist_desc))
            AppTextField(value = text, onValueChange = { text = it }, singleLine = false, minLines = 3, maxLines = 8,
                isError = !valid, supportingText = { if (!valid) AppText(stringResource(R.string.w15_cf_invalid_uid)) })
        } },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        confirmButton = { AppTextButton(enabled = valid, onClick = {
=======
        confirmButton = { AppDialogAction(enabled = valid, onClick = {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        confirmButton = { AppDialogAction(enabled = valid, onClick = {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        confirmButton = { AppDialogAction(enabled = valid, onClick = {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        confirmButton = { AppDialogAction(enabled = valid, onClick = {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        confirmButton = { AppDialogAction(enabled = valid, onClick = {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        confirmButton = { AppDialogAction(enabled = valid, onClick = {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            scope.launch {
                val wanted = lines.map(String::toLong).toSet()
                repository.replaceLocalBlockedUserIds(wanted)
                editing = false
            }
        }) { AppText(stringResource(R.string.w15_save)) } },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        dismissButton = { AppTextButton(onClick = { editing = false }) { AppText(stringResource(R.string.w15_cancel)) } },
=======
        dismissButton = { AppDialogAction(onClick = { editing = false }) { AppText(stringResource(R.string.w15_cancel)) } },
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        dismissButton = { AppDialogAction(onClick = { editing = false }) { AppText(stringResource(R.string.w15_cancel)) } },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        dismissButton = { AppDialogAction(onClick = { editing = false }) { AppText(stringResource(R.string.w15_cancel)) } },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        dismissButton = { AppDialogAction(onClick = { editing = false }) { AppText(stringResource(R.string.w15_cancel)) } },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        dismissButton = { AppDialogAction(onClick = { editing = false }) { AppText(stringResource(R.string.w15_cancel)) } },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        dismissButton = { AppDialogAction(onClick = { editing = false }) { AppText(stringResource(R.string.w15_cancel)) } },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    )
}

@Composable
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
private fun LegacyContentKeywordEditors(rules: ContentFilterSnapshot?) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var editor by rememberSaveable { mutableStateOf<String?>(null) }
    var text by rememberSaveable { mutableStateOf("") }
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
private fun LegacyPreferenceEntry(
    title: String,
    subtitle: String,
    value: Int?,
    icon: ImageVector,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    AppPreference(
        title = title,
        subtitle = subtitle,
        value = value?.let { stringResource(R.string.w15_ad_count_items_fmt, it) }
            ?: stringResource(R.string.w15_loading),
        icon = icon,
        onClick = onClick.takeIf { enabled },
    )
}

@Composable
private fun LegacyContentKeywordEditorDialog(
    editor: String?,
    text: String,
    onTextChange: (String) -> Unit,
    onDismiss: () -> Unit,
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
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
    val regexError = remember(text, editor) {
        if (editor != "video") null else try {
            com.android.purebilibili.core.store.compileContentTitlePattern(text)
            null
        } catch (_: IllegalArgumentException) { context.getString(R.string.w15_bad_regex_fix) }
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    AppTextButton(enabled = rules != null, onClick = {
        text = rules!!.videoTitlePattern
        editor = "video"
    }) { AppText(stringResource(R.string.w15_cf_legacy_video_regex)) }
    AppTextButton(enabled = rules != null, onClick = {
        text = rules!!.adVideoKeywords.joinToString("\n")
        editor = "ad"
    }) { AppText(stringResource(R.string.w15_cf_legacy_ad_kw)) }
    AppTextButton(enabled = rules != null, onClick = {
        text = rules!!.legacyDanmakuKeywords.joinToString("\n")
        editor = "danmaku"
    }) { AppText(stringResource(R.string.w15_cf_legacy_dm_kw)) }
    if (editor != null) AppAlertDialog(
        onDismissRequest = { editor = null },
=======
    if (editor != null) AppAlertDialog(
        onDismissRequest = onDismiss,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    if (editor != null) AppAlertDialog(
        onDismissRequest = onDismiss,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    if (editor != null) AppAlertDialog(
        onDismissRequest = onDismiss,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    if (editor != null) AppAlertDialog(
        onDismissRequest = onDismiss,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    if (editor != null) AppAlertDialog(
        onDismissRequest = onDismiss,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    if (editor != null) AppAlertDialog(
        onDismissRequest = onDismiss,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        title = { AppText(when (editor) {
            "video" -> stringResource(R.string.w15_cf_legacy_video_regex)
            "danmaku" -> stringResource(R.string.w15_cf_legacy_dm_kw)
            else -> stringResource(R.string.w15_cf_legacy_title_kw)
        }) },
        text = {
            Column {
                AppText(stringResource(if (editor == "video") R.string.w15_cf_legacy_video_desc else if (editor == "danmaku") R.string.w15_cf_legacy_dm_desc else R.string.w15_cf_legacy_ad_desc))
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                AppTextField(value = text, onValueChange = { text = it }, singleLine = false,
=======
                AppTextField(value = text, onValueChange = onTextChange, singleLine = false,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                AppTextField(value = text, onValueChange = onTextChange, singleLine = false,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                AppTextField(value = text, onValueChange = onTextChange, singleLine = false,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                AppTextField(value = text, onValueChange = onTextChange, singleLine = false,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                AppTextField(value = text, onValueChange = onTextChange, singleLine = false,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                AppTextField(value = text, onValueChange = onTextChange, singleLine = false,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    minLines = 3, maxLines = 8, isError = regexError != null,
                    supportingText = { regexError?.let { AppText(it) } })
            }
        },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        confirmButton = { AppTextButton(enabled = regexError == null, onClick = {
=======
        confirmButton = { AppDialogAction(enabled = regexError == null, onClick = {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        confirmButton = { AppDialogAction(enabled = regexError == null, onClick = {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        confirmButton = { AppDialogAction(enabled = regexError == null, onClick = {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        confirmButton = { AppDialogAction(enabled = regexError == null, onClick = {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        confirmButton = { AppDialogAction(enabled = regexError == null, onClick = {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        confirmButton = { AppDialogAction(enabled = regexError == null, onClick = {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            scope.launch {
                if (editor == "video") ContentFilterRules.saveVideoPattern(context, text)
                else if (editor == "danmaku") ContentFilterRules.saveDanmakuKeywords(context, text)
                else ContentFilterRules.saveAdKeywords(context, text)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                editor = null
            }
        }) { AppText(stringResource(R.string.w15_save)) } },
        dismissButton = { AppTextButton(onClick = { editor = null }) { AppText(stringResource(R.string.w15_cancel)) } },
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
                onDismiss()
            }
        }) { AppText(stringResource(R.string.w15_save)) } },
        dismissButton = { AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.w15_cancel)) } },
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
    )
}
