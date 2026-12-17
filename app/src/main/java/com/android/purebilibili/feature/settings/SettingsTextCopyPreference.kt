package com.android.purebilibili.feature.settings

import com.android.purebilibili.core.ui.AppContentColors

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.runtime.remember
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
import androidx.compose.runtime.remember
>>>>>>> a6fabf8509623dae3eb2d5407bb831f4ceac55f0
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.android.purebilibili.core.store.SettingsManager
import com.android.purebilibili.core.ui.components.AppSwitchPreference
import kotlinx.coroutines.launch
import com.android.purebilibili.R
import androidx.compose.ui.res.stringResource

@Composable
internal fun SettingsTextCopyPreference() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
<<<<<<< HEAD
<<<<<<< HEAD
    val enabled by SettingsManager.getGlobalTextTapCopyEnabled(context)
=======
    val enabled by remember(context) { SettingsManager.getGlobalTextTapCopyEnabled(context) }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    val enabled by remember(context) { SettingsManager.getGlobalTextTapCopyEnabled(context) }
>>>>>>> a6fabf8509623dae3eb2d5407bb831f4ceac55f0
        .collectAsStateWithLifecycle(initialValue = false)
    SettingsItemAnchor("animation.global_text_tap_copy_enabled") {
        AppSwitchPreference(
            icon = rememberSettingsSemanticIcon(SettingsIconRole.COPY_TEXT),
            title = settingItemTitle("animation.global_text_tap_copy_enabled"),
            subtitle = stringResource(R.string.animation_tap_copy_summary),
            checked = enabled,
            onCheckedChange = { scope.launch { SettingsManager.setGlobalTextTapCopyEnabled(context, it) } },
            iconTint = AppContentColors.secondaryText(),
        )
    }
}
