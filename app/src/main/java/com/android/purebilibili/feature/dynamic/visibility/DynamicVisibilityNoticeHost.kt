package com.android.purebilibili.feature.dynamic.visibility

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.window.DialogProperties
import com.android.purebilibili.feature.comment.visibility.VISIBILITY_APPEAL_URL
import androidx.compose.ui.text.AnnotatedString
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.compose.currentStateAsState
import com.android.purebilibili.core.store.TokenManager
import com.android.purebilibili.core.ui.AppAlertDialog
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.ui.components.AppTextButton
import androidx.compose.ui.res.stringResource
import com.android.purebilibili.R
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

/** 发布入口共用结果提示，账号变化时丢弃旧结果，后台不弹出。 */
@Composable
internal fun DynamicVisibilityNoticeHost() {
    val identity by TokenManager.accountIdentity.collectAsStateWithLifecycle()
    val notices by DynamicVisibilityFeedback.notices.collectAsStateWithLifecycle()
    val lifecycle by LocalLifecycleOwner.current.lifecycle.currentStateAsState()
    val clipboard = LocalClipboardManager.current
    val uriHandler = LocalUriHandler.current
    LaunchedEffect(identity) { DynamicVisibilityFeedback.retainAccount(identity) }
    val notice = notices.firstOrNull { it.identity == identity }
    if (notice != null && lifecycle.isAtLeast(Lifecycle.State.RESUMED)) {
        AppAlertDialog(
            onDismissRequest = { DynamicVisibilityFeedback.dismiss(notice) },
            properties = DialogProperties(dismissOnClickOutside = notice.manual),
            title = { AppText(stringResource(R.string.w11_vis_result_title)) },
            text = {
                Column {
                    AppText(notice.status.localizedMessage())
                    notice.text?.takeIf { it.isNotBlank() }?.let { AppText(stringResource(R.string.w11_vis_content_fmt, it)) }
                }
            },
            confirmButton = {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                AppTextButton(onClick = { DynamicVisibilityFeedback.dismiss(notice) }) { AppText(stringResource(R.string.w11_got_it)) }
=======
                AppDialogAction(onClick = { DynamicVisibilityFeedback.dismiss(notice) }) { AppText(stringResource(R.string.w11_got_it)) }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                AppDialogAction(onClick = { DynamicVisibilityFeedback.dismiss(notice) }) { AppText(stringResource(R.string.w11_got_it)) }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                AppDialogAction(onClick = { DynamicVisibilityFeedback.dismiss(notice) }) { AppText(stringResource(R.string.w11_got_it)) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                AppDialogAction(onClick = { DynamicVisibilityFeedback.dismiss(notice) }) { AppText(stringResource(R.string.w11_got_it)) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                AppDialogAction(onClick = { DynamicVisibilityFeedback.dismiss(notice) }) { AppText(stringResource(R.string.w11_got_it)) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                AppDialogAction(onClick = { DynamicVisibilityFeedback.dismiss(notice) }) { AppText(stringResource(R.string.w11_got_it)) }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            },
            dismissButton = if (notice.status == DynamicVisibilityStatus.UNAVAILABLE) {
                {
                    AppTextButton(onClick = {
                        clipboard.setText(AnnotatedString("https://www.bilibili.com/opus/${notice.dynamicId}"))
                        DynamicVisibilityFeedback.dismiss(notice)
                        uriHandler.openUri(VISIBILITY_APPEAL_URL)
                    }) { AppText(stringResource(R.string.w11_appeal)) }
                }
            } else null,
        )
    }
}
