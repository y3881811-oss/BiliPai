package com.android.purebilibili.feature.comment

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.android.purebilibili.R
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.core.ui.components.LocalAppBulletinController
import com.android.purebilibili.core.ui.components.showOrToast

=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.store.SettingsManager
import com.android.purebilibili.core.ui.components.LocalAppBulletinController
import com.android.purebilibili.core.ui.components.showOrToast

/** 失败始终提示；点赞/取消点赞成功默认静默，仅当用户显式开启横条开关时显示。 */
internal fun shouldShowLikeFeedbackMessage(
    success: Boolean,
    bannerEnabled: Boolean,
): Boolean = !success || bannerEnabled

<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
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
<<<<<<< HEAD
        showMessage(context.getString(if (liked) R.string.w10b_liked else R.string.w10b_unliked))
=======
        if (shouldShowLikeFeedbackMessage(success = true, bannerEnabled = SettingsManager.isLikeFeedbackBannerEnabledSync(context))) {
            showMessage(context.getString(if (liked) R.string.w10b_liked else R.string.w10b_unliked))
        }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        if (shouldShowLikeFeedbackMessage(success = true, bannerEnabled = SettingsManager.isLikeFeedbackBannerEnabledSync(context))) {
            showMessage(context.getString(if (liked) R.string.w10b_liked else R.string.w10b_unliked))
        }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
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
<<<<<<< HEAD
    val showMessage = rememberCommentLikeMessage()
    return { rpid -> request(rpid) { success, message -> if (success) showMessage(message) } }
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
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
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
}
