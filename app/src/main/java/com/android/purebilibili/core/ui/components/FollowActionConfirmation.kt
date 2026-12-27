package com.android.purebilibili.core.ui.components

import androidx.compose.ui.res.stringResource
import com.android.purebilibili.R
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import com.android.purebilibili.core.ui.AppAlertDialog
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

/**
 * Keep the existing follow action, but require an explicit second step before unfollowing.
 * UI state belongs to this target and relationship; changing either discards a pending choice.
 * Shared interaction only: the adaptive dialog preserves each material's native appearance.
 */
@Composable
internal fun rememberFollowActionWithConfirmation(
    targetKey: Any,
    userName: String,
    isFollowing: Boolean,
    onFollowClick: () -> Unit,
): () -> Unit {
    var showConfirmation by remember(targetKey, isFollowing) { mutableStateOf(false) }
    val latestAction = rememberUpdatedState(onFollowClick)
    val latestTarget = rememberUpdatedState(targetKey)
    val latestFollowing = rememberUpdatedState(isFollowing)

    if (showConfirmation && isFollowing) {
        AppAlertDialog(
            onDismissRequest = { showConfirmation = false },
            title = { AppText(stringResource(R.string.w8s_unfollow_title)) },
            text = {
                val name = userName.ifBlank { stringResource(R.string.w8s_unfollow_fallback_up) }
                AppText(stringResource(R.string.w8s_unfollow_confirm_body, name))
            },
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
                    // Dismiss first to reject repeated taps. A stale dialog must never
                    // toggle a different UP or re-follow someone whose state changed.
                    if (showConfirmation) {
                        showConfirmation = false
                        if (latestTarget.value == targetKey && latestFollowing.value) {
                            latestAction.value()
                        }
                    }
                }) { AppText(stringResource(R.string.w8s_unfollow_continue)) }
            },
            dismissButton = {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                AppTextButton(onClick = { showConfirmation = false }) { AppText(stringResource(R.string.w8s_action_cancel)) }
=======
                AppDialogAction(onClick = { showConfirmation = false }) { AppText(stringResource(R.string.w8s_action_cancel)) }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                AppDialogAction(onClick = { showConfirmation = false }) { AppText(stringResource(R.string.w8s_action_cancel)) }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                AppDialogAction(onClick = { showConfirmation = false }) { AppText(stringResource(R.string.w8s_action_cancel)) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                AppDialogAction(onClick = { showConfirmation = false }) { AppText(stringResource(R.string.w8s_action_cancel)) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                AppDialogAction(onClick = { showConfirmation = false }) { AppText(stringResource(R.string.w8s_action_cancel)) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                AppDialogAction(onClick = { showConfirmation = false }) { AppText(stringResource(R.string.w8s_action_cancel)) }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            },
        )
    }
    return {
        if (latestTarget.value == targetKey) {
            if (latestFollowing.value) showConfirmation = true else latestAction.value()
        }
    }
}
