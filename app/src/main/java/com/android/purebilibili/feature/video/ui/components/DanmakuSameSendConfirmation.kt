package com.android.purebilibili.feature.video.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.android.purebilibili.core.ui.AppAlertDialog
import com.android.purebilibili.core.ui.AppContentColors
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.ui.components.AppTextButton
import androidx.compose.ui.res.stringResource
import com.android.purebilibili.R
<<<<<<< HEAD
=======
import com.android.purebilibili.core.ui.AppDialogAction
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c

@Composable
internal fun DanmakuSameSendConfirmation(
    text: String,
    isSending: Boolean,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
    errorMessage: String? = null,
) {
    AppAlertDialog(
        onDismissRequest = { if (!isSending) onDismiss() },
        title = { AppText(stringResource(R.string.w9v_same_send_title)) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                AppText(stringResource(R.string.w9v_same_send_body_fmt, text))
                errorMessage?.let { AppText(it, color = AppContentColors.error()) }
            }
        },
        confirmButton = {
<<<<<<< HEAD
            AppTextButton(onClick = onConfirm, enabled = !isSending && text.isNotBlank()) {
                AppText(stringResource(if (isSending) R.string.w9v_sending_dots else R.string.w9v_send))
            }
        },
        dismissButton = { AppTextButton(onClick = onDismiss, enabled = !isSending) { AppText(stringResource(R.string.w9v_cancel)) } },
=======
            AppDialogAction(onClick = onConfirm, enabled = !isSending && text.isNotBlank()) {
                AppText(stringResource(if (isSending) R.string.w9v_sending_dots else R.string.w9v_send))
            }
        },
        dismissButton = { AppDialogAction(onClick = onDismiss, enabled = !isSending) { AppText(stringResource(R.string.w9v_cancel)) } },
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
    )
}
