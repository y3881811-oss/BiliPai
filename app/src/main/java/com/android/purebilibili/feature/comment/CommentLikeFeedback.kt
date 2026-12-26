package com.android.purebilibili.feature.comment

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.android.purebilibili.R
<<<<<<< HEAD
import com.android.purebilibili.core.ui.components.LocalAppBulletinController
import com.android.purebilibili.core.ui.components.showOrToast

=======
import com.android.purebilibili.core.store.SettingsManager
import com.android.purebilibili.core.ui.components.LocalAppBulletinController
import com.android.purebilibili.core.ui.components.showOrToast

/** 失败始终提示；点赞/取消点赞成功默认静默，仅当用户显式开启横条开关时显示。 */
internal fun shouldShowLikeFeedbackMessage(
    success: Boolean,
    bannerEnabled: Boolean,
): Boolean = !success || bannerEnabled

>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
@Composable
private fun rememberCommentLikeMessage(): (String) -> Unit {
    val context = LocalContext.current
    val bulletin = LocalAppBulletinController.current
    return { message -> bulletin.showOrToast(context, message) }
}

@Composable
internal fun rememberCommentLikeFeedback(): (Boolean) -> Unit {
    val context = LocalContext.current
    val showMessage = rememberCommentLikeMessage()
    return { liked ->
<<<<<<< HEAD
        showMessage(context.getString(if (liked) R.string.w10b_liked else R.string.w10b_unliked))
=======
        if (shouldShowLikeFeedbackMessage(success = true, bannerEnabled = SettingsManager.isLikeFeedbackBannerEnabledSync(context))) {
            showMessage(context.getString(if (liked) R.string.w10b_liked else R.string.w10b_unliked))
        }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
    }
}

@Composable
internal fun rememberCommentLikeAction(request: (Long, (Boolean) -> Unit) -> Unit): (Long) -> Unit {
    val onConfirmed = rememberCommentLikeFeedback()
    return { rpid -> request(rpid, onConfirmed) }
}

@Composable
internal fun rememberDynamicCommentLikeAction(request: (Long, (Boolean, String) -> Unit) -> Unit): (Long) -> Unit {
<<<<<<< HEAD
    val showMessage = rememberCommentLikeMessage()
    return { rpid -> request(rpid) { success, message -> if (success) showMessage(message) } }
=======
    val context = LocalContext.current
    val showMessage = rememberCommentLikeMessage()
    return { rpid ->
        request(rpid) { success, message ->
            if (message.isNotBlank() && shouldShowLikeFeedbackMessage(
                    success = success,
                    bannerEnabled = SettingsManager.isLikeFeedbackBannerEnabledSync(context),
                )
            ) {
                showMessage(message)
            }
        }
    }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
}
