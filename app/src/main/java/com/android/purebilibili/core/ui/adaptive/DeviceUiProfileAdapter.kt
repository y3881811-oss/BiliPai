package com.android.purebilibili.core.ui.adaptive

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import android.app.ActivityManager
import android.content.Context
import android.os.Build
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import android.app.ActivityManager
import android.content.Context
import android.os.Build
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import android.app.ActivityManager
import android.content.Context
import android.os.Build
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.util.AppFoldPosture
import com.android.purebilibili.core.util.WindowWidthSizeClass

data class DeviceUiProfile(
    val widthSizeClass: WindowWidthSizeClass,
    val isTablet: Boolean,
    val motionTier: MotionTier,
    val foldPosture: AdaptiveFoldPosture = AdaptiveFoldPosture.None,
)

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
fun resolveDeviceUiProfile(
    widthSizeClass: WindowWidthSizeClass,
    foldPosture: AppFoldPosture = AppFoldPosture.None,
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
fun resolveLowEndDeviceBaseline(context: Context): Boolean {
    val activityManager = context.getSystemService(ActivityManager::class.java)
    return isLowEndDeviceHardware(
        isLowRamDevice = activityManager?.isLowRamDevice == true,
        maxHeapBytes = Runtime.getRuntime().maxMemory(),
        sdkInt = Build.VERSION.SDK_INT,
        availableProcessors = Runtime.getRuntime().availableProcessors(),
    )
}

fun resolveDeviceUiProfile(
    widthSizeClass: WindowWidthSizeClass,
    foldPosture: AppFoldPosture = AppFoldPosture.None,
    isLowEndDevice: Boolean = false,
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
): DeviceUiProfile {
    val spec = resolveDeviceUiProfileSpec(
        widthClass = widthSizeClass.toAdaptiveWidthClass(),
        foldPosture = foldPosture.toAdaptiveFoldPosture(),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        isLowEndDevice = isLowEndDevice,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        isLowEndDevice = isLowEndDevice,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        isLowEndDevice = isLowEndDevice,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    )
    return DeviceUiProfile(
        widthSizeClass = widthSizeClass,
        isTablet = spec.isTablet,
        motionTier = spec.motionTier,
        foldPosture = spec.foldPosture,
    )
}

internal fun WindowWidthSizeClass.toAdaptiveWidthClass(): AdaptiveWidthClass = when (this) {
    WindowWidthSizeClass.Compact -> AdaptiveWidthClass.Compact
    WindowWidthSizeClass.Medium -> AdaptiveWidthClass.Medium
    WindowWidthSizeClass.Expanded -> AdaptiveWidthClass.Expanded
    WindowWidthSizeClass.Large -> AdaptiveWidthClass.Large
    WindowWidthSizeClass.ExtraLarge -> AdaptiveWidthClass.ExtraLarge
}

internal fun AppFoldPosture.toAdaptiveFoldPosture(): AdaptiveFoldPosture = when (this) {
    AppFoldPosture.None -> AdaptiveFoldPosture.None
    AppFoldPosture.Flat -> AdaptiveFoldPosture.Flat
    AppFoldPosture.Book -> AdaptiveFoldPosture.Book
    AppFoldPosture.Tabletop -> AdaptiveFoldPosture.Tabletop
}
