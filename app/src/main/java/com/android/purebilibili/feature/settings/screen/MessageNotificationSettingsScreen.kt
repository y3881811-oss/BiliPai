package com.android.purebilibili.feature.settings

import com.android.purebilibili.app.StatusBarScrollableContent

import com.android.purebilibili.core.ui.AppContentColors

import android.Manifest
import android.content.Context
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.provider.Settings
=======
import android.content.pm.PackageManager
import android.os.Build
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
import android.content.pm.PackageManager
import android.os.Build
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import android.content.pm.PackageManager
import android.os.Build
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import android.content.pm.PackageManager
import android.os.Build
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import android.content.pm.PackageManager
import android.os.Build
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import android.content.pm.PackageManager
import android.os.Build
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import android.content.pm.PackageManager
import android.os.Build
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import com.android.purebilibili.core.ui.components.appVerticalScroll as verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.android.purebilibili.R
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.android.purebilibili.core.ui.components.AppChoiceOption
import com.android.purebilibili.core.ui.components.AppPreference as SettingClickableItem
import com.android.purebilibili.core.ui.components.AppPreferenceDivider
import com.android.purebilibili.core.ui.components.AppPreferenceSectionTitle
import com.android.purebilibili.core.ui.components.AppSingleChoicePreference
import com.android.purebilibili.core.ui.components.AppSwitchPreference as SettingSwitchItem
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.push.CustomPushConfig
import com.android.purebilibili.core.push.PushChannelMode
import com.android.purebilibili.core.push.PushConfigStore
import com.android.purebilibili.feature.message.notification.MessageNotificationMode
import com.android.purebilibili.feature.message.notification.MessageNotificationNotifier
import com.android.purebilibili.feature.message.notification.MessageNotificationSettings
import com.android.purebilibili.feature.message.notification.MessageNotificationSettingsStore
import com.android.purebilibili.feature.message.notification.MessageNotificationSync
import com.android.purebilibili.feature.settings.ui.LocalSettingsTopContentPadding
import com.android.purebilibili.feature.settings.ui.SettingsPageScaffold
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.ui.AppStatusPillBus

private enum class NotificationPermissionRequest {
    MASTER_ENABLE,
    PERMISSION_ROW,
}

@Composable
fun MessageNotificationSettingsScreen(
    onBack: () -> Unit,
    onCustomPushClick: () -> Unit = {},
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val scope = rememberCoroutineScope()
    val settingsFlow = remember(context) { MessageNotificationSettingsStore.getSettings(context) }
    val settings by settingsFlow.collectAsStateWithLifecycle(initialValue = MessageNotificationSettings())
    val customPushFlow = remember(context) { PushConfigStore.observeConfig(context) }
    val customPushConfig by customPushFlow.collectAsStateWithLifecycle(initialValue = CustomPushConfig())
    val customPushCopy = remember { settingsDestinationCopy(SettingsSearchTarget.CUSTOM_PUSH) }
    val bottomContentPadding = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()

    var notificationPermissionGranted by remember(context) {
        mutableStateOf(resolveNotificationPermissionGranted(context))
    }
    var notificationsCanPost by remember(context) { mutableStateOf(false) }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    var notificationStatusLoaded by remember(context) { mutableStateOf(false) }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    var notificationStatusLoaded by remember(context) { mutableStateOf(false) }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    var notificationStatusLoaded by remember(context) { mutableStateOf(false) }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    var notificationStatusLoaded by remember(context) { mutableStateOf(false) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    var notificationStatusLoaded by remember(context) { mutableStateOf(false) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    var notificationStatusLoaded by remember(context) { mutableStateOf(false) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    var notificationStatusLoaded by remember(context) { mutableStateOf(false) }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    var permissionRequestAttempted by rememberSaveable {
        mutableStateOf(false)
    }
    var pendingPermissionRequest by rememberSaveable {
        mutableStateOf<NotificationPermissionRequest?>(null)
    }
    var statusMessage by remember { mutableStateOf<String?>(null) }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun refreshNotificationStatus(): Boolean {
        val permissionGranted = resolveNotificationPermissionGranted(context)
        val canPost = runCatching {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                MessageNotificationNotifier.ensureChannels(context)
            }
            MessageNotificationNotifier.canPost(context)
        }.getOrDefault(false)
        notificationPermissionGranted = permissionGranted
        notificationsCanPost = canPost
=======
=======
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
    suspend fun refreshNotificationStatus(): Boolean {
        val (permissionGranted, canPost) = withContext(Dispatchers.IO) {
            val granted = resolveNotificationPermissionGranted(context)
            val available = try {
                MessageNotificationNotifier.ensureChannels(context)
                MessageNotificationNotifier.canPost(context)
            } catch (_: SecurityException) {
                false
            }
            granted to available
        }
        notificationPermissionGranted = permissionGranted
        notificationsCanPost = canPost
        notificationStatusLoaded = true
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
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
        return permissionGranted && canPost
    }

    fun openNotificationSettings() {
        statusMessage = if (notificationsCanPost) null else context.getString(R.string.notify_open_permission_message)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val notificationIntent = Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS).apply {
            putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName)
        }
        runCatching {
            context.startActivity(notificationIntent)
        }.onFailure {
            runCatching {
                context.startActivity(
                    Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                        data = android.net.Uri.parse("package:${context.packageName}")
                    },
                )
            }.onFailure {
                AppStatusPillBus.showOrToast(context, context.getString(R.string.notify_open_settings_failed))
            }
        }
    }


=======
        openSystemNotificationSettings(context)
    }

>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        openSystemNotificationSettings(context)
    }

>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        openSystemNotificationSettings(context)
    }

>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        openSystemNotificationSettings(context)
    }

>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        openSystemNotificationSettings(context)
    }

>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        openSystemNotificationSettings(context)
    }

>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        openSystemNotificationSettings(context)
    }

>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    suspend fun persistAndSync(save: suspend () -> Unit) {
        try {
            statusMessage = null
            save()
            if (!MessageNotificationSync.sync(context)) {
                statusMessage = context.getString(R.string.notify_background_fallback_status)
                AppStatusPillBus.showOrToast(
                    context,
                    context.getString(R.string.notify_background_fallback_toast),
                )
            }
        } catch (cancellation: CancellationException) {
            throw cancellation
        } catch (error: Exception) {
            val message = error.message?.takeIf { it.isNotBlank() }
                ?: context.getString(R.string.notify_save_failed)
            statusMessage = message
            AppStatusPillBus.showOrToast(context, message)
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) { granted ->
        permissionRequestAttempted = true
        val request = pendingPermissionRequest
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        pendingPermissionRequest = null
        val usable = refreshNotificationStatus()
        if (request == NotificationPermissionRequest.MASTER_ENABLE) {
            if (!granted) {
                statusMessage = context.getString(R.string.notify_permission_denied_status)
                AppStatusPillBus.showOrToast(
                    context,
                    context.getString(R.string.notify_permission_denied),
                )
            } else if (usable) {
                scope.launch {
                    persistAndSync { MessageNotificationSettingsStore.setEnabled(context, true) }
                }
            } else {
                statusMessage = context.getString(R.string.notify_permission_channels_off)
                AppStatusPillBus.showOrToast(context, context.getString(R.string.notify_enable_in_settings))
            }
        } else if (request == NotificationPermissionRequest.PERMISSION_ROW) {
            if (granted && usable) {
                scope.launch {
                    persistAndSync {}
                }
            } else {
                val message = if (!granted) {
                    context.getString(R.string.notify_permission_not_enabled)
                } else {
                    context.getString(R.string.notify_permission_channels_off)
                }
                statusMessage = message
                AppStatusPillBus.showOrToast(context, message)
=======
=======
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
        scope.launch {
            val usable = refreshNotificationStatus()
            pendingPermissionRequest = null
            if (request == NotificationPermissionRequest.MASTER_ENABLE) {
                if (!granted) {
                    statusMessage = context.getString(R.string.notify_permission_denied_status)
                    AppStatusPillBus.showOrToast(
                        context,
                        context.getString(R.string.notify_permission_denied),
                    )
                } else if (usable) {
                    persistAndSync { MessageNotificationSettingsStore.setEnabled(context, true) }
                } else {
                    statusMessage = context.getString(R.string.notify_permission_channels_off)
                    AppStatusPillBus.showOrToast(context, context.getString(R.string.notify_enable_in_settings))
                }
            } else if (request == NotificationPermissionRequest.PERMISSION_ROW) {
                if (granted && usable) {
                    persistAndSync {}
                } else {
                    val message = if (!granted) {
                        context.getString(R.string.notify_permission_not_enabled)
                    } else {
                        context.getString(R.string.notify_permission_channels_off)
                    }
                    statusMessage = message
                    AppStatusPillBus.showOrToast(context, message)
                }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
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
            }
        }
    }
    fun requestNotificationPermission(request: NotificationPermissionRequest) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
            refreshNotificationStatus()
            return
        }
=======
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        pendingPermissionRequest = request
        permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
    }

    LaunchedEffect(context) {
        com.android.purebilibili.core.util.AnalyticsHelper.logScreenView("MessageNotificationSettingsScreen")
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        refreshNotificationStatus()
=======
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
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
    }

    DisposableEffect(lifecycleOwner, context) {
        val observer = LifecycleEventObserver { _, event ->
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            if (event == Lifecycle.Event.ON_RESUME) {
                refreshNotificationStatus()
                scope.launch { persistAndSync {} }
=======
=======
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
            if (event == Lifecycle.Event.ON_RESUME && pendingPermissionRequest == null) {
                scope.launch {
                    refreshNotificationStatus()
                    persistAndSync {}
                }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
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
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    val notificationPermissionValue = when {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        !notificationStatusLoaded -> context.getString(R.string.w16a_processing_dots)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        !notificationStatusLoaded -> context.getString(R.string.w16a_processing_dots)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        !notificationStatusLoaded -> context.getString(R.string.w16a_processing_dots)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        !notificationStatusLoaded -> context.getString(R.string.w16a_processing_dots)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        !notificationStatusLoaded -> context.getString(R.string.w16a_processing_dots)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        !notificationStatusLoaded -> context.getString(R.string.w16a_processing_dots)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        !notificationStatusLoaded -> context.getString(R.string.w16a_processing_dots)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        !notificationPermissionGranted && permissionRequestAttempted -> context.getString(R.string.notify_permission_off_open_settings)
        !notificationPermissionGranted -> context.getString(R.string.notify_permission_off)
        !notificationsCanPost -> context.getString(R.string.notify_system_off_open_settings)
        else -> context.getString(R.string.notify_enabled)
    }
    val masterSubtitle = when {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        !notificationStatusLoaded -> context.getString(R.string.notify_master_subtitle)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        !notificationStatusLoaded -> context.getString(R.string.notify_master_subtitle)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        !notificationStatusLoaded -> context.getString(R.string.notify_master_subtitle)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        !notificationStatusLoaded -> context.getString(R.string.notify_master_subtitle)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        !notificationStatusLoaded -> context.getString(R.string.notify_master_subtitle)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        !notificationStatusLoaded -> context.getString(R.string.notify_master_subtitle)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        !notificationStatusLoaded -> context.getString(R.string.notify_master_subtitle)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        !notificationPermissionGranted -> context.getString(R.string.notify_master_subtitle_permission)
        !notificationsCanPost -> context.getString(R.string.notify_master_subtitle_channels)
        else -> context.getString(R.string.notify_master_subtitle)
    }

    SettingsPageScaffold(
        title = context.getString(R.string.notify_settings_title),
        onBack = onBack,
        backContentDescription = context.getString(R.string.notify_back),
        bottomContentPadding = bottomContentPadding,
        scrollHost = SettingsPageScrollHost.External,
        externalContentHandlesTopPadding = true,
    ) {
        val scrollState = rememberScrollState()
        StatusBarScrollableContent(scrollState)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(scrollState)
                .padding(bottom = 24.dp),
        ) {
            Spacer(modifier = Modifier.height(LocalSettingsTopContentPadding.current))
            AppText(
                text = context.getString(R.string.notify_intro),
                style = MaterialTheme.typography.bodySmall,
                color = AppContentColors.secondaryText(),
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            )
            statusMessage?.let { message ->
                AppText(
                    text = message,
                    style = MaterialTheme.typography.bodySmall,
                    color = AppContentColors.warning(),
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                )
            }

            AppPreferenceSectionTitle(context.getString(R.string.notify_section_background))
            SettingsCardGroup {
                SettingsItemAnchor("notification.enabled") {
                    SettingSwitchItem(
                        icon = rememberSettingsSemanticIcon(SettingsIconRole.MESSAGE_NOTIFICATION),
                        title = context.getString(R.string.notify_item_enabled),
                        subtitle = masterSubtitle,
                        checked = settings.enabled,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                        enabled = notificationStatusLoaded && pendingPermissionRequest == null,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                        enabled = notificationStatusLoaded && pendingPermissionRequest == null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                        enabled = notificationStatusLoaded && pendingPermissionRequest == null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                        enabled = notificationStatusLoaded && pendingPermissionRequest == null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        enabled = notificationStatusLoaded && pendingPermissionRequest == null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        enabled = notificationStatusLoaded && pendingPermissionRequest == null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        enabled = notificationStatusLoaded && pendingPermissionRequest == null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        onCheckedChange = { enabled ->
                            if (!enabled) {
                                scope.launch {
                                    persistAndSync {
                                        MessageNotificationSettingsStore.setEnabled(context, false)
                                    }
                                }
                            } else if (!notificationPermissionGranted) {
                                if (permissionRequestAttempted) {
                                    openNotificationSettings()
                                } else {
                                    requestNotificationPermission(NotificationPermissionRequest.MASTER_ENABLE)
                                }
                            } else if (!notificationsCanPost) {
                                openNotificationSettings()
                            } else {
                                scope.launch {
                                    persistAndSync {
                                        MessageNotificationSettingsStore.setEnabled(context, true)
                                    }
                                }
                            }
                        },
                        iconTint = AppContentColors.secondaryText(),
                    )
                }
                AppPreferenceDivider()
                SettingsItemAnchor("notification.foreground_toast_enabled") {
                    SettingSwitchItem(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        icon = rememberSettingsSemanticIcon(SettingsIconRole.MESSAGE_NOTIFICATION),
=======
                        icon = rememberSettingsSemanticIcon(SettingsIconRole.FOREGROUND_NOTIFICATION),
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                        icon = rememberSettingsSemanticIcon(SettingsIconRole.FOREGROUND_NOTIFICATION),
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                        icon = rememberSettingsSemanticIcon(SettingsIconRole.FOREGROUND_NOTIFICATION),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                        icon = rememberSettingsSemanticIcon(SettingsIconRole.FOREGROUND_NOTIFICATION),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        icon = rememberSettingsSemanticIcon(SettingsIconRole.FOREGROUND_NOTIFICATION),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        icon = rememberSettingsSemanticIcon(SettingsIconRole.FOREGROUND_NOTIFICATION),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        icon = rememberSettingsSemanticIcon(SettingsIconRole.FOREGROUND_NOTIFICATION),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        title = com.android.purebilibili.feature.settings.settingItemTitle("notification.foreground_toast_enabled"),
                        subtitle = context.getString(R.string.notify_foreground_toast_summary),
                        checked = settings.foregroundToastEnabled,
                        onCheckedChange = { enabled ->
                            scope.launch {
                                MessageNotificationSettingsStore.setForegroundToastEnabled(context, enabled)
                            }
                        },
                        iconTint = AppContentColors.secondaryText(),
                    )
                }
                AppPreferenceDivider()
                SettingsItemAnchor("notification.mode") {
                    AppSingleChoicePreference(
                        icon = rememberSettingsSemanticIcon(SettingsIconRole.NOTIFICATION_DELIVERY_MODE),
                        title = context.getString(R.string.notify_item_mode),
                        subtitle = if (!settings.enabled) {
                            context.getString(R.string.notify_enable_master_first)
                        } else {
                            context.getString(R.string.notify_mode_subtitle)
                        },
                        selectedValue = settings.mode,
                        enabled = settings.enabled,
                        options = listOf(
                            AppChoiceOption(
                                value = MessageNotificationMode.POWER_SAVING,
                                label = context.getString(R.string.notify_mode_saving),
                                description = context.getString(R.string.notify_mode_saving_desc),
                            ),
                            AppChoiceOption(
                                value = MessageNotificationMode.MORE_TIMELY,
                                label = context.getString(R.string.notify_mode_timely),
                                description = context.getString(R.string.notify_mode_timely_desc),
                            ),
                        ),
                        onValueChange = { mode ->
                            com.android.purebilibili.core.util.AnalyticsHelper.logSettingChange(
                                "message_notification_mode",
                                mode.name.lowercase(),
                            )
                            scope.launch {
                                persistAndSync {
                                    MessageNotificationSettingsStore.setMode(context, mode)
                                }
                            }
                        },
                        iconTint = AppContentColors.secondaryText(),
                    )
                }
            }

            AppPreferenceSectionTitle(context.getString(R.string.notify_section_scope))
            SettingsCardGroup {
                SettingsItemAnchor("notification.notify_private_messages") {
                    SettingSwitchItem(
                        icon = rememberSettingsSemanticIcon(SettingsIconRole.NOTIFICATION_SCOPE_MESSAGE),
                        title = context.getString(R.string.notify_item_private_messages),
                        subtitle = if (!settings.enabled) context.getString(R.string.notify_enable_master_first) else context.getString(R.string.notify_private_messages),
                        checked = settings.notifyPrivateMessages,
                        enabled = settings.enabled,
                        onCheckedChange = { enabled ->
                            scope.launch {
                                persistAndSync {
                                    MessageNotificationSettingsStore.setPrivateMessagesEnabled(context, enabled)
                                }
                            }
                        },
                        iconTint = AppContentColors.secondaryText(),
                    )
                }
                AppPreferenceDivider()
                SettingsItemAnchor("notification.notify_replies") {
                    SettingSwitchItem(
                        icon = rememberSettingsSemanticIcon(SettingsIconRole.NOTIFICATION_SCOPE_REPLY),
                        title = context.getString(R.string.notify_item_replies),
                        subtitle = if (!settings.enabled) context.getString(R.string.notify_enable_master_first) else context.getString(R.string.notify_replies),
                        checked = settings.notifyReplies,
                        enabled = settings.enabled,
                        onCheckedChange = { enabled ->
                            scope.launch {
                                persistAndSync {
                                    MessageNotificationSettingsStore.setRepliesEnabled(context, enabled)
                                }
                            }
                        },
                        iconTint = AppContentColors.secondaryText(),
                    )
                }
                AppPreferenceDivider()
                SettingsItemAnchor("notification.notify_at_me") {
                    SettingSwitchItem(
                        icon = rememberSettingsSemanticIcon(SettingsIconRole.NOTIFICATION_SCOPE_AT_ME),
                        title = context.getString(R.string.notify_item_at_me),
                        subtitle = if (!settings.enabled) context.getString(R.string.notify_enable_master_first) else context.getString(R.string.notify_at_me),
                        checked = settings.notifyAtMe,
                        enabled = settings.enabled,
                        onCheckedChange = { enabled ->
                            scope.launch {
                                persistAndSync {
                                    MessageNotificationSettingsStore.setAtMeEnabled(context, enabled)
                                }
                            }
                        },
                        iconTint = AppContentColors.secondaryText(),
                    )
                }
                AppPreferenceDivider()
                SettingsItemAnchor("notification.notify_likes") {
                    SettingSwitchItem(
                        icon = rememberSettingsSemanticIcon(SettingsIconRole.NOTIFICATION_SCOPE_LIKE),
                        title = context.getString(R.string.notify_item_likes),
                        subtitle = if (!settings.enabled) context.getString(R.string.notify_enable_master_first) else context.getString(R.string.notify_likes),
                        checked = settings.notifyLikes,
                        enabled = settings.enabled,
                        onCheckedChange = { enabled ->
                            scope.launch {
                                persistAndSync {
                                    MessageNotificationSettingsStore.setLikesEnabled(context, enabled)
                                }
                            }
                        },
                        iconTint = AppContentColors.secondaryText(),
                    )
                }
                AppPreferenceDivider()
                SettingsItemAnchor("notification.notify_system_notices") {
                    SettingSwitchItem(
                        icon = rememberSettingsSemanticIcon(SettingsIconRole.NOTIFICATION_SCOPE_SYSTEM),
                        title = context.getString(R.string.notify_item_system),
                        subtitle = if (!settings.enabled) context.getString(R.string.notify_enable_master_first) else context.getString(R.string.notify_system),
                        checked = settings.notifySystemNotices,
                        enabled = settings.enabled,
                        onCheckedChange = { enabled ->
                            scope.launch {
                                persistAndSync {
                                    MessageNotificationSettingsStore.setSystemNoticesEnabled(context, enabled)
                                }
                            }
                        },
                        iconTint = AppContentColors.secondaryText(),
                    )
                }
                AppPreferenceDivider()
                SettingsItemAnchor("notification.notify_dynamic_updates") {
                    SettingSwitchItem(
                        icon = rememberSettingsSemanticIcon(SettingsIconRole.NOTIFICATION_SCOPE_DYNAMIC_UP),
                        title = context.getString(R.string.notify_item_dynamic),
                        subtitle = if (!settings.enabled) context.getString(R.string.notify_enable_master_first) else context.getString(R.string.notify_dynamic),
                        checked = settings.notifyDynamicUpdates,
                        enabled = settings.enabled,
                        onCheckedChange = { enabled ->
                            scope.launch {
                                persistAndSync {
                                    MessageNotificationSettingsStore.setDynamicUpdatesEnabled(context, enabled)
                                }
                            }
                        },
                        iconTint = AppContentColors.secondaryText(),
                    )
                }
                AppPreferenceDivider()
                SettingsItemAnchor("notification.notify_live_alerts") {
                    SettingSwitchItem(
                        icon = rememberSettingsSemanticIcon(SettingsIconRole.NOTIFICATION_SCOPE_LIVE),
                        title = context.getString(R.string.notify_item_live),
                        subtitle = if (!settings.enabled) context.getString(R.string.notify_enable_master_first) else context.getString(R.string.notify_live),
                        checked = settings.notifyLiveAlerts,
                        enabled = settings.enabled,
                        onCheckedChange = { enabled ->
                            scope.launch {
                                persistAndSync {
                                    MessageNotificationSettingsStore.setLiveAlertsEnabled(context, enabled)
                                }
                            }
                        },
                        iconTint = AppContentColors.secondaryText(),
                    )
                }
            }

            AppPreferenceSectionTitle(context.getString(R.string.notify_section_resident))
            SettingsCardGroup {
                SettingsItemAnchor("notification.resident_enabled") {
                    SettingSwitchItem(
                        icon = rememberSettingsSemanticIcon(SettingsIconRole.BATTERY_STATUS),
                        title = context.getString(R.string.notify_item_resident),
                        subtitle = if (settings.enabled && notificationsCanPost) {
                            context.getString(R.string.notify_resident_enabled_desc)
                        } else {
                            context.getString(R.string.notify_resident_requires_desc)
                        },
                        checked = settings.residentEnabled,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        enabled = settings.enabled,
=======
                        enabled = settings.enabled || settings.residentEnabled,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                        enabled = settings.enabled || settings.residentEnabled,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                        enabled = settings.enabled || settings.residentEnabled,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                        enabled = settings.enabled || settings.residentEnabled,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        enabled = settings.enabled || settings.residentEnabled,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        enabled = settings.enabled || settings.residentEnabled,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        enabled = settings.enabled || settings.residentEnabled,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        onCheckedChange = { enabled ->
                            if (!enabled) {
                                scope.launch {
                                    persistAndSync {
                                        MessageNotificationSettingsStore.setResidentEnabled(context, false)
                                    }
                                }
                            } else if (!settings.enabled) {
                                statusMessage = context.getString(R.string.notify_resident_first_status)
                                AppStatusPillBus.showOrToast(context, context.getString(R.string.notify_resident_first_status))
                            } else if (!notificationPermissionGranted || !notificationsCanPost) {
                                statusMessage = context.getString(R.string.notify_permission_setup_status)
                                AppStatusPillBus.showOrToast(
                                    context,
                                    context.getString(R.string.notify_permission_setup_status),
                                )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                                if (notificationPermissionGranted && !notificationsCanPost) {
                                    openNotificationSettings()
                                }
=======
                                openNotificationSettings()
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                                openNotificationSettings()
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                                openNotificationSettings()
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                                openNotificationSettings()
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                                openNotificationSettings()
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                                openNotificationSettings()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                                openNotificationSettings()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            } else {
                                scope.launch {
                                    persistAndSync {
                                        MessageNotificationSettingsStore.setResidentEnabled(context, true)
                                    }
                                }
                            }
                        },
                        iconTint = AppContentColors.secondaryText(),
                    )
                }

            }

            AppPreferenceSectionTitle(context.getString(R.string.notify_section_remote_push))
            SettingsCardGroup {
                SettingsItemAnchor("notification.custom_push") {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    SettingClickableItem(
                        icon = rememberSettingsSemanticIcon(SettingsIconRole.CUSTOM_PUSH),
                        title = customPushCopy.title,
                        subtitle = customPushCopy.summary,
                        value = when (customPushConfig.mode) {
                            PushChannelMode.DISABLED -> context.getString(R.string.common_close)
                            PushChannelMode.UNIFIED_PUSH -> "UnifiedPush"
                            PushChannelMode.FCM_RELAY -> context.getString(R.string.notify_remote_push_fcm_relay)
                        },
                        onClick = onCustomPushClick,
                        iconTint = AppContentColors.secondaryText(),
                    )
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
                    SettingsNavigationContainerOrigin(
                        target = com.android.purebilibili.navigation3.BiliPaiNavKey.CustomPushSettings,
                        first = true,
                        last = true,
                        onClick = onCustomPushClick,
                    ) { contentModifier, open ->
                        SettingClickableItem(
                            icon = rememberSettingsSemanticIcon(SettingsIconRole.CUSTOM_PUSH),
                            title = customPushCopy.title,
                            subtitle = customPushCopy.summary,
                            value = when (customPushConfig.mode) {
                                PushChannelMode.DISABLED -> context.getString(R.string.common_close)
                                PushChannelMode.UNIFIED_PUSH -> "UnifiedPush"
                                PushChannelMode.FCM_RELAY -> context.getString(R.string.notify_remote_push_fcm_relay)
                            },
                            contentModifier = contentModifier,
                            onClick = open,
                            iconTint = AppContentColors.secondaryText(),
                        )
                    }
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
                }
            }

            AppPreferenceSectionTitle(context.getString(R.string.notify_section_send))
            SettingsCardGroup {
                SettingClickableItem(
                    icon = rememberSettingsSemanticIcon(SettingsIconRole.PERMISSION),
                    title = context.getString(R.string.notify_section_send),
                    value = notificationPermissionValue,
                    subtitle = context.getString(R.string.notify_permission_subtitle),
                    onClick = {
                        if (!notificationPermissionGranted && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                            if (permissionRequestAttempted) {
                                openNotificationSettings()
                            } else {
                                requestNotificationPermission(NotificationPermissionRequest.PERMISSION_ROW)
                            }
                        } else {
                            openNotificationSettings()
                        }
                    },
                    iconTint = AppContentColors.secondaryText(),
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

private fun resolveNotificationPermissionGranted(context: Context): Boolean {
    return Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
        ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.POST_NOTIFICATIONS,
        ) == PackageManager.PERMISSION_GRANTED
}
