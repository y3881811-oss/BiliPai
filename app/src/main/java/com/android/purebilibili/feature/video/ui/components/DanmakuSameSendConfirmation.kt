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
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            AppTextButton(onClick = onConfirm, enabled = !isSending && text.isNotBlank()) {
                AppText(stringResource(if (isSending) R.string.w9v_sending_dots else R.string.w9v_send))
            }
        },
        dismissButton = { AppTextButton(onClick = onDismiss, enabled = !isSending) { AppText(stringResource(R.string.w9v_cancel)) } },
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
            AppDialogAction(onClick = onConfirm, enabled = !isSending && text.isNotBlank()) {
                AppText(stringResource(if (isSending) R.string.w9v_sending_dots else R.string.w9v_send))
            }
        },
        dismissButton = { AppDialogAction(onClick = onDismiss, enabled = !isSending) { AppText(stringResource(R.string.w9v_cancel)) } },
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
