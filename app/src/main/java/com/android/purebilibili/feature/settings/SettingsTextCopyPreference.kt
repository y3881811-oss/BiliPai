package com.android.purebilibili.feature.settings

import com.android.purebilibili.core.ui.AppContentColors

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.runtime.remember
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
import androidx.compose.runtime.remember
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.runtime.remember
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.runtime.remember
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.runtime.remember
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.runtime.remember
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.runtime.remember
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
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
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val enabled by SettingsManager.getGlobalTextTapCopyEnabled(context)
=======
    val enabled by remember(context) { SettingsManager.getGlobalTextTapCopyEnabled(context) }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    val enabled by remember(context) { SettingsManager.getGlobalTextTapCopyEnabled(context) }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val enabled by remember(context) { SettingsManager.getGlobalTextTapCopyEnabled(context) }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val enabled by remember(context) { SettingsManager.getGlobalTextTapCopyEnabled(context) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val enabled by remember(context) { SettingsManager.getGlobalTextTapCopyEnabled(context) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val enabled by remember(context) { SettingsManager.getGlobalTextTapCopyEnabled(context) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val enabled by remember(context) { SettingsManager.getGlobalTextTapCopyEnabled(context) }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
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
