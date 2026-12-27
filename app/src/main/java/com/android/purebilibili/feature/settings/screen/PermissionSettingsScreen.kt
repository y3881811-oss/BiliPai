// 文件路径: feature/settings/PermissionSettingsScreen.kt
package com.android.purebilibili.feature.settings

import com.android.purebilibili.app.StatusBarScrollableContent

import com.android.purebilibili.core.theme.LocalAppUiStyle
import com.android.purebilibili.core.theme.AppUiStyle
import com.android.purebilibili.core.ui.AppContentColors
import com.android.purebilibili.core.ui.components.AppIcon
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.ui.components.AppHorizontalDivider

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import com.android.purebilibili.core.ui.components.appVerticalScroll as verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.android.purebilibili.R
import com.android.purebilibili.core.ui.components.*
import com.android.purebilibili.core.ui.adaptiveSquircleBackground
import com.android.purebilibili.core.ui.animation.EntranceGroup
import com.android.purebilibili.core.ui.animation.entrance
import com.android.purebilibili.feature.settings.ui.LocalSettingsTopContentPadding
import com.android.purebilibili.feature.settings.ui.SettingsPageScaffold
import com.android.purebilibili.core.theme.iOSPink  // 存储权限图标色
import com.android.purebilibili.feature.settings.SettingsPageScrollHost
import com.android.purebilibili.feature.cast.hasRawLocalNetworkAccess
import com.android.purebilibili.feature.cast.localNetworkRuntimePermissions
import androidx.lifecycle.Lifecycle
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.lifecycle.LifecycleEventObserver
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
import androidx.lifecycle.repeatOnLifecycle
import androidx.core.app.NotificationManagerCompat
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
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

/**
 *  权限管理页面
 * 显示应用所有权限的用途说明和当前状态
 */
/**
 *  权限管理页面内容
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PermissionSettingsScreen(
    onBack: () -> Unit
) {
    val screenTitle = stringResource(R.string.permission_management_title)
    val backLabel = stringResource(R.string.common_back)
    val bottomPadding = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
    EntranceGroup {
        SettingsPageScaffold(
            title = screenTitle,
            onBack = onBack,
            backContentDescription = backLabel,
            bottomContentPadding = bottomPadding,
            scrollHost = SettingsPageScrollHost.External,
        ) {
            PermissionSettingsContent()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PermissionSettingsContent(
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    // 权限列表数据
    val glyphs = currentSettingsIconGlyphs()
    val rememberedSecondaryTextColor = AppContentColors.secondaryText()
    val permissions = remember(rememberedSecondaryTextColor, glyphs) {
        listOf(
            PermissionInfo(
                nameResId = R.string.permission_network_access,
                permission = Manifest.permission.INTERNET,
                descriptionResId = R.string.permission_network_access_description,
                iconResId = glyphs.selectResource(R.drawable.ph_wifi_high_24, R.drawable.ms_wifi_24),
                iconTint = rememberedSecondaryTextColor,
                isNormal = true,
                alwaysGranted = true
            ),
            PermissionInfo(
                nameResId = R.string.permission_network_status,
                permission = Manifest.permission.ACCESS_NETWORK_STATE,
                descriptionResId = R.string.permission_network_status_description,
                iconResId = glyphs.selectResource(R.drawable.ph_chart_bar_24, R.drawable.ms_bar_chart_24),
                iconTint = rememberedSecondaryTextColor,
                isNormal = true,
                alwaysGranted = true
            ),
            PermissionInfo(
                nameResId = R.string.permission_notifications,
                permission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    Manifest.permission.POST_NOTIFICATIONS
                } else {
                    "android.permission.POST_NOTIFICATIONS"
                },
                descriptionResId = R.string.permission_notifications_description,
                iconResId = glyphs.selectResource(R.drawable.ph_bell_24, R.drawable.ms_notifications_24),
                iconTint = rememberedSecondaryTextColor,
                isNormal = false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                alwaysGranted = Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU
=======
                customCheck = { NotificationManagerCompat.from(it).areNotificationsEnabled() }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                customCheck = { NotificationManagerCompat.from(it).areNotificationsEnabled() }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                customCheck = { NotificationManagerCompat.from(it).areNotificationsEnabled() }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                customCheck = { NotificationManagerCompat.from(it).areNotificationsEnabled() }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                customCheck = { NotificationManagerCompat.from(it).areNotificationsEnabled() }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                customCheck = { NotificationManagerCompat.from(it).areNotificationsEnabled() }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                customCheck = { NotificationManagerCompat.from(it).areNotificationsEnabled() }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            ),
            PermissionInfo(
                nameResId = R.string.permission_background_service,
                permission = Manifest.permission.FOREGROUND_SERVICE,
                descriptionResId = R.string.permission_background_service_description,
                iconResId = glyphs.selectResource(R.drawable.ph_play_circle_24, R.drawable.ms_play_circle_24),
                iconTint = rememberedSecondaryTextColor,
                isNormal = true,
                alwaysGranted = true
            ),
            PermissionInfo(
                nameResId = R.string.permission_media_playback_service,
                permission = "android.permission.FOREGROUND_SERVICE_MEDIA_PLAYBACK",
                descriptionResId = R.string.permission_media_playback_service_description,
                iconResId = glyphs.selectResource(R.drawable.ph_file_audio_24, R.drawable.ms_audio_file_24),
                iconTint = rememberedSecondaryTextColor,
                isNormal = true,
                alwaysGranted = true
            ),
            //  DLNA 投屏所需权限
            PermissionInfo(
                nameResId = if (Build.VERSION.SDK_INT >= 37) R.string.permission_local_network_cast else R.string.permission_local_network_dlna,
                permission = localNetworkRuntimePermissions().firstOrNull()
                    ?: "android.permission.ACCESS_LOCAL_NETWORK",
                descriptionResId = if (Build.VERSION.SDK_INT >= 37) R.string.permission_local_network_cast_description else R.string.permission_local_network_dlna_description,
                iconResId = glyphs.selectResource(R.drawable.ph_television_simple_24, R.drawable.ms_tv_24),
                iconTint = rememberedSecondaryTextColor,
                isNormal = false,
                alwaysGranted = localNetworkRuntimePermissions().isEmpty(),
                customCheck = { permissionContext -> hasRawLocalNetworkAccess(permissionContext) }
            ),
             // 📁 存储写入（使用 MediaStore/SAF，不申请所有文件访问）
            PermissionInfo(
                nameResId = R.string.permission_save_images_downloads,
                permission = "scoped_storage",
                descriptionResId = R.string.permission_save_images_downloads_description,
                iconResId = glyphs.selectResource(R.drawable.ph_folder_user_24, R.drawable.ms_folder_shared_24),
                iconTint = rememberedSecondaryTextColor,
                isNormal = true,
                alwaysGranted = true
            ),

        )
    }

    // 检查权限状态
    var permissionStates by remember { mutableStateOf<Map<String, Boolean>>(emptyMap()) }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun refreshPermissionStates() {
        permissionStates = permissions.associate { info ->
            info.permission to if (info.alwaysGranted) {
                true
            } else {
                info.customCheck?.invoke(context)
                    ?: (ContextCompat.checkSelfPermission(context, info.permission) == PackageManager.PERMISSION_GRANTED)
            }
        }
    }
    LaunchedEffect(permissions) { refreshPermissionStates() }
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner, permissions) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) refreshPermissionStates()
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }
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
    val lifecycleOwner = LocalLifecycleOwner.current
    LaunchedEffect(lifecycleOwner, permissions, context) {
        lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            permissionStates = withContext(Dispatchers.IO) {
                permissions.filterNot { it.isNormal }.associate { info ->
                    info.permission to (info.alwaysGranted || (info.customCheck?.invoke(context)
                        ?: (ContextCompat.checkSelfPermission(context, info.permission) == PackageManager.PERMISSION_GRANTED)))
                }
            }
        }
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
    val scrollState = rememberScrollState()
    StatusBarScrollableContent(scrollState)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(scrollState),
    ) {
            Spacer(modifier = Modifier.height(LocalSettingsTopContentPadding.current))
            Box(modifier = Modifier.entrance()) {
                AppText(
                    text = stringResource(R.string.permission_settings_intro),
                    style = MaterialTheme.typography.bodySmall,
                    color = AppContentColors.secondaryText(),
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                )
            }

            Box(modifier = Modifier.entrance()) {
                AppPreferenceSectionTitle(stringResource(R.string.permission_settings_required_section))
            }
            Box(modifier = Modifier.entrance()) {
                AppPreferenceGroup {
                    permissions.filter { !it.isNormal }.forEachIndexed { index, info ->
                        if (index > 0) AppHorizontalDivider()
                        PermissionItem(
                            info = info,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            isGranted = permissionStates[info.permission] ?: false,
                            onOpenSettings = { openAppSettings(context) },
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
                            isGranted = permissionStates[info.permission],
                            onOpenSettings = {
                                if (info.nameResId == R.string.permission_notifications) openSystemNotificationSettings(context)
                                else openAppSettings(context)
                            },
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
                        )
                    }
                }
            }

            Box(modifier = Modifier.entrance()) {
                AppPreferenceSectionTitle(stringResource(R.string.permission_settings_auto_granted_section))
            }
            Box(modifier = Modifier.entrance()) {
                AppPreferenceGroup {
                    permissions.filter { it.isNormal }.forEachIndexed { index, info ->
                        if (index > 0) AppHorizontalDivider()
                        PermissionItem(
                            info = info,
                            isGranted = true,
                            onOpenSettings = null,
                        )
                    }
                }
            }

            Box(modifier = Modifier.entrance()) {
                Column {
                    Spacer(modifier = Modifier.height(16.dp))
                    AppText(
                        text = stringResource(R.string.permission_settings_footer),
                        style = MaterialTheme.typography.bodySmall,
                        color = AppContentColors.secondaryText(),
                        modifier = Modifier.padding(horizontal = 16.dp),
                    )
                }
            }
        }
}

private data class PermissionInfo(
    @StringRes val nameResId: Int,
    val permission: String,
    @StringRes val descriptionResId: Int,
    @DrawableRes val iconResId: Int,
    val iconTint: Color,
    val isNormal: Boolean,  // 是否是普通权限（自动授予）
    val alwaysGranted: Boolean = false,  // 是否总是被授予
    val customCheck: ((Context) -> Boolean)? = null // 自定义检查逻辑
)

/**
 * 单个权限项
 */
@Composable
private fun PermissionItem(
    info: PermissionInfo,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    isGranted: Boolean,
=======
    isGranted: Boolean?,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    isGranted: Boolean?,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    isGranted: Boolean?,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    isGranted: Boolean?,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    isGranted: Boolean?,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    isGranted: Boolean?,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    isGranted: Boolean?,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    onOpenSettings: (() -> Unit)?
) {
    val permissionIcon = rememberSettingsVector(info.iconResId)
    val name = stringResource(info.nameResId)
    val description = stringResource(info.descriptionResId)
    val grantedLabel = stringResource(R.string.permission_status_granted)
    val deniedLabel = stringResource(R.string.permission_status_not_granted)
    val visualSpec = rememberAdaptiveListVisualCapabilities().componentSpec
    val effectiveIconTint = rememberAdaptivePreferenceIconContainerColor(info.iconTint)
    val iconContentColor = rememberAdaptivePreferenceIconContentColor(effectiveIconTint)
    val grantedTint = AppContentColors.success()
    val deniedTint = AppContentColors.error()
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = onOpenSettings != null) { onOpenSettings?.invoke() }
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // 图标
        if (LocalAppUiStyle.current == AppUiStyle.MIUIX || com.android.purebilibili.core.ui.components.useColorfulPreferenceIcons()) {
            SettingsFunctionIcon(
                title = name,
                imageVector = permissionIcon,
            )
        } else Box(
            modifier = Modifier
                .size(visualSpec.iconContainerSizeDp.dp)
                .adaptiveSquircleBackground(
                    color = effectiveIconTint,
                    cornerRadius = visualSpec.iconCornerRadiusDp.dp,
                ),
            contentAlignment = Alignment.Center
        ) {
            AppIcon(
                permissionIcon,
                contentDescription = null,
                tint = iconContentColor,
                modifier = Modifier.size(visualSpec.iconGlyphSizeDp.dp)
            )
        }

        Spacer(modifier = Modifier.width(14.dp))

        // 名称和描述
        Column(modifier = Modifier.weight(1f)) {
            AppText(
                text = name,
                style = MaterialTheme.typography.bodyLarge,
                color = AppContentColors.primaryText()
            )
            Spacer(modifier = Modifier.height(2.dp))
            AppText(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = AppContentColors.secondaryText()
            )
        }

        // 状态指示器
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        if (isGranted) {
=======
        if (isGranted == true) {
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        if (isGranted == true) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        if (isGranted == true) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        if (isGranted == true) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        if (isGranted == true) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        if (isGranted == true) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        if (isGranted == true) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            AppIcon(
                rememberSettingsVector(R.drawable.ph_check_circle_24, R.drawable.ms_check_circle_outline_24),
                contentDescription = grantedLabel,
                tint = grantedTint,
                modifier = Modifier.size(22.dp)
            )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        } else {
=======
        } else if (isGranted == false) {
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        } else if (isGranted == false) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        } else if (isGranted == false) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        } else if (isGranted == false) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        } else if (isGranted == false) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        } else if (isGranted == false) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        } else if (isGranted == false) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            // 未授权时显示红色的 X
            AppIcon(
                rememberSettingsVector(R.drawable.ph_x_circle_24, R.drawable.ms_cancel_24),
                contentDescription = deniedLabel,
                tint = deniedTint,
                modifier = Modifier.size(22.dp)
            )
        }
    }
}

/**
 * 打开应用设置页面
 */
private fun openAppSettings(context: Context) {
    val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
        data = Uri.fromParts("package", context.packageName, null)
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    context.startActivity(intent)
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
    try {
        context.startActivity(intent)
    } catch (_: android.content.ActivityNotFoundException) {
        com.android.purebilibili.core.ui.AppStatusPillBus.showOrToast(context, context.getString(R.string.notify_open_settings_failed))
    }
}

internal fun openSystemNotificationSettings(context: Context) {
    try {
        context.startActivity(Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS).apply {
            putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName)
        })
    } catch (_: android.content.ActivityNotFoundException) {
        openAppSettings(context)
    } catch (_: SecurityException) {
        openAppSettings(context)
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
