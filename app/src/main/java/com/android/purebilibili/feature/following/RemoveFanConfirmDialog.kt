package com.android.purebilibili.feature.following

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.android.purebilibili.core.ui.AppAlertDialog
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.ui.components.AppTextButton
import com.android.purebilibili.R
import androidx.compose.ui.res.stringResource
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
internal fun RemoveFanConfirmDialog(
    name: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    AppAlertDialog(
        modifier = modifier,
        onDismissRequest = onDismiss,
        title = { AppText(stringResource(R.string.w14_remove_fan)) },
        text = { AppText(stringResource(R.string.w14_remove_fan_confirm_fmt, name.ifBlank { stringResource(R.string.w14_that_user) })) },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        confirmButton = { AppTextButton(onClick = onConfirm) { AppText(stringResource(R.string.w14_remove)) } },
        dismissButton = { AppTextButton(onClick = onDismiss) { AppText(stringResource(R.string.w14_cancel)) } },
=======
        confirmButton = { AppDialogAction(onClick = onConfirm) { AppText(stringResource(R.string.w14_remove)) } },
        dismissButton = { AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.w14_cancel)) } },
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        confirmButton = { AppDialogAction(onClick = onConfirm) { AppText(stringResource(R.string.w14_remove)) } },
        dismissButton = { AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.w14_cancel)) } },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        confirmButton = { AppDialogAction(onClick = onConfirm) { AppText(stringResource(R.string.w14_remove)) } },
        dismissButton = { AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.w14_cancel)) } },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        confirmButton = { AppDialogAction(onClick = onConfirm) { AppText(stringResource(R.string.w14_remove)) } },
        dismissButton = { AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.w14_cancel)) } },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        confirmButton = { AppDialogAction(onClick = onConfirm) { AppText(stringResource(R.string.w14_remove)) } },
        dismissButton = { AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.w14_cancel)) } },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        confirmButton = { AppDialogAction(onClick = onConfirm) { AppText(stringResource(R.string.w14_remove)) } },
        dismissButton = { AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.w14_cancel)) } },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    )
}
