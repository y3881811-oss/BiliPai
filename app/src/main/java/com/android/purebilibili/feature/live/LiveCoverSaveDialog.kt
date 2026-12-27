package com.android.purebilibili.feature.live
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import com.android.purebilibili.core.ui.AppAlertDialog
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.ui.components.AppTextButton
import com.android.purebilibili.feature.download.DownloadManager
import kotlinx.coroutines.launch
import com.android.purebilibili.R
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
internal fun LiveCoverSaveDialog(card: LiveRoomCardUiModel, onDismiss: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    AppAlertDialog(
        onDismissRequest = onDismiss,
        title = { AppText(stringResource(R.string.w12_live_save_cover)) },
        text = { AppText(card.title) },
        confirmButton = {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            AppTextButton(onClick = {
=======
            AppDialogAction(onClick = {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            AppDialogAction(onClick = {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            AppDialogAction(onClick = {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            AppDialogAction(onClick = {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            AppDialogAction(onClick = {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            AppDialogAction(onClick = {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                scope.launch {
                    val saved = DownloadManager.saveImageToGallery(context, card.coverUrl, card.title)
                    AppStatusPillBus.showOrToast(context, context.getString(if (saved) R.string.w12_live_cover_saved else R.string.w12_live_cover_save_failed))
                    onDismiss()
                }
            }) { AppText(stringResource(R.string.w12_save)) }
        },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        dismissButton = { AppTextButton(onClick = onDismiss) { AppText(stringResource(R.string.w12_cancel)) } },
=======
        dismissButton = { AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.w12_cancel)) } },
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        dismissButton = { AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.w12_cancel)) } },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        dismissButton = { AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.w12_cancel)) } },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        dismissButton = { AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.w12_cancel)) } },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        dismissButton = { AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.w12_cancel)) } },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        dismissButton = { AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.w12_cancel)) } },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    )
}
