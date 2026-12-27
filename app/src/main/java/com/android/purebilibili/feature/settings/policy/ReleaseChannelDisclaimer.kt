package com.android.purebilibili.feature.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import com.android.purebilibili.core.ui.components.AppText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.android.purebilibili.core.ui.AppAlertDialog
import com.android.purebilibili.core.ui.components.AppTextButton
import com.android.purebilibili.R
import com.android.purebilibili.core.util.localizedString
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

const val OFFICIAL_GITHUB_URL = "https://github.com/jay3-yy/BiliPai/"
/** 官方 Telegram 频道（公告 / 发布） */
const val OFFICIAL_TELEGRAM_CHANNEL_URL = "https://t.me/bilipai666"
/** 官方 Telegram 交流群（话题入口） */
const val OFFICIAL_TELEGRAM_GROUP_URL = "https://t.me/bilipai888/1"
/** 兼容旧调用：默认打开频道 */
const val OFFICIAL_TELEGRAM_URL = OFFICIAL_TELEGRAM_CHANNEL_URL
@Composable
fun ReleaseChannelDisclaimerDialog(
    onDismiss: () -> Unit,
    onOpenGithub: () -> Unit,
    onOpenTelegram: () -> Unit,
    title: String = stringResource(R.string.w16a_disclaimer_title)
) {
    AppAlertDialog(
        onDismissRequest = onDismiss,
        title = {
            AppText(
                text = title,
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                AppText(text = stringResource(R.string.w16a_disclaimer_body))
                Spacer(modifier = Modifier.height(12.dp))
                // 渠道入口独立成行，避免在 Miuix 等分操作槽中与「我已知晓」共挤导致文字折行错位。
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    AppTextButton(onClick = onOpenGithub) {
                        AppText("GitHub", maxLines = 1, softWrap = false)
                    }
                    AppTextButton(onClick = onOpenTelegram) {
                        AppText(localizedString(R.string.settings_channel_label, "频道"), maxLines = 1, softWrap = false)
                    }
                }
            }
        },
        confirmButton = {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            AppTextButton(onClick = onDismiss) {
=======
            AppDialogAction(onClick = onDismiss) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            AppDialogAction(onClick = onDismiss) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            AppDialogAction(onClick = onDismiss) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            AppDialogAction(onClick = onDismiss) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            AppDialogAction(onClick = onDismiss) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            AppDialogAction(onClick = onDismiss) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                AppText(localizedString(R.string.onboarding_acknowledge, "我已知晓"), maxLines = 1, softWrap = false)
            }
        },
    )
}
