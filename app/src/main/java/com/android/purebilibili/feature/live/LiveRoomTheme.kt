package com.android.purebilibili.feature.live

import androidx.compose.material3.MaterialTheme
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.material3.ColorScheme
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.material3.ColorScheme
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.material3.ColorScheme
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.material3.ColorScheme
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.material3.ColorScheme
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.material3.ColorScheme
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import com.android.purebilibili.core.theme.alignMaterialSurfacesWithMiuix
import com.android.purebilibili.core.theme.resolveNativeMiuixColors
import com.android.purebilibili.core.theme.AppUiStyle
import com.android.purebilibili.core.theme.LocalAppUiStyle
import com.android.purebilibili.core.ui.AppIconStyle
import com.android.purebilibili.core.ui.AppThemeConfig
import com.android.purebilibili.core.ui.LocalAppIconStyle
import com.android.purebilibili.core.ui.LocalAppThemeConfig
import com.android.purebilibili.core.ui.ProvideAppContentColors
import com.android.purebilibili.core.ui.components.LocalAppGlassMenuBackdrop
import top.yukonga.miuix.kmp.blur.Backdrop
import top.yukonga.miuix.kmp.theme.MiuixTheme

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
/** 直播间保留深色播放配色，菜单材质跟随用户液态玻璃开关。 */
=======
/** 直播间保留深色播放配色与用户主色，菜单材质跟随用户液态玻璃开关。 */
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
/** 直播间保留深色播放配色与用户主色，菜单材质跟随用户液态玻璃开关。 */
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
/** 直播间保留深色播放配色与用户主色，菜单材质跟随用户液态玻璃开关。 */
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
/** 直播间保留深色播放配色与用户主色，菜单材质跟随用户液态玻璃开关。 */
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
/** 直播间保留深色播放配色与用户主色，菜单材质跟随用户液态玻璃开关。 */
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
/** 直播间保留深色播放配色与用户主色，菜单材质跟随用户液态玻璃开关。 */
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
internal fun liveRoomThemeConfig(appConfig: AppThemeConfig): AppThemeConfig = appConfig.copy(
    liquidControlsUseThemeColor = false,
    nativeMiuixPopupsEnabled = false,
    headerBlurEnabled = false,
    bottomBarBlurEnabled = false,
    progressiveTopBlurEnabled = false,
    progressiveTopFadeEnabled = false,
)

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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
internal fun liveRoomColorScheme(hostScheme: ColorScheme): ColorScheme = darkColorScheme().copy(
    primary = hostScheme.primary,
    onPrimary = hostScheme.onPrimary,
    primaryContainer = hostScheme.primaryContainer,
    onPrimaryContainer = hostScheme.onPrimaryContainer,
    primaryFixed = hostScheme.primaryFixed,
    onPrimaryFixed = hostScheme.onPrimaryFixed,
    secondary = hostScheme.secondary,
    onSecondary = hostScheme.onSecondary,
    secondaryContainer = hostScheme.secondaryContainer,
    onSecondaryContainer = hostScheme.onSecondaryContainer,
    tertiary = hostScheme.tertiary,
    onTertiary = hostScheme.onTertiary,
    tertiaryContainer = hostScheme.tertiaryContainer,
    onTertiaryContainer = hostScheme.onTertiaryContainer,
    surfaceTint = hostScheme.surfaceTint,
)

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
@Composable
internal fun LiveRoomTheme(
    uiStyle: AppUiStyle = AppUiStyle.MATERIAL3,
    iconStyle: AppIconStyle = AppIconStyle.MD3_STANDARD,
    popupBackdrop: Backdrop? = LocalAppGlassMenuBackdrop.current,
    content: @Composable () -> Unit,
) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val accent = MaterialTheme.colorScheme
    val roomColors = remember(accent.primary, accent.onPrimary, accent.secondary, accent.tertiary) {
        darkColorScheme(
            primary = accent.primary,
            onPrimary = accent.onPrimary,
            secondary = accent.secondary,
            tertiary = accent.tertiary,
        )
    }
=======
    val hostColorScheme = MaterialTheme.colorScheme
    val roomColors = remember(hostColorScheme) { liveRoomColorScheme(hostColorScheme) }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val hostColorScheme = MaterialTheme.colorScheme
    val roomColors = remember(hostColorScheme) { liveRoomColorScheme(hostColorScheme) }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val hostColorScheme = MaterialTheme.colorScheme
    val roomColors = remember(hostColorScheme) { liveRoomColorScheme(hostColorScheme) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val hostColorScheme = MaterialTheme.colorScheme
    val roomColors = remember(hostColorScheme) { liveRoomColorScheme(hostColorScheme) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val hostColorScheme = MaterialTheme.colorScheme
    val roomColors = remember(hostColorScheme) { liveRoomColorScheme(hostColorScheme) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val hostColorScheme = MaterialTheme.colorScheme
    val roomColors = remember(hostColorScheme) { liveRoomColorScheme(hostColorScheme) }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val config = liveRoomThemeConfig(LocalAppThemeConfig.current)
    // 原生弹幕菜单跟随弹窗材质，独立于播放器按钮的玻璃开关。
    val sceneConfig = if (uiStyle == AppUiStyle.MIUIX) config.copy(liquidGlassEnabled = false) else config
    CompositionLocalProvider(
        LocalAppThemeConfig provides sceneConfig,
        LocalAppUiStyle provides uiStyle,
        LocalAppIconStyle provides iconStyle,
        LocalAppGlassMenuBackdrop provides popupBackdrop,
    ) {
        if (uiStyle == AppUiStyle.MIUIX) {
            val nativeColors = remember(roomColors) { resolveNativeMiuixColors(roomColors, darkTheme = true) }
            val bridgedColors = remember(roomColors, nativeColors) {
                alignMaterialSurfacesWithMiuix(roomColors, nativeColors)
            }
            MiuixTheme(colors = nativeColors) {
                MaterialTheme(colorScheme = bridgedColors) {
                    ProvideAppContentColors(nativeInteractionColors = true, content = content)
                }
            }
        } else {
            MaterialTheme(colorScheme = roomColors) {
                ProvideAppContentColors(nativeInteractionColors = false, content = content)
            }
        }
    }
}
