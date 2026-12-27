package com.android.purebilibili.core.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorProducer
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import com.android.purebilibili.core.theme.AppUiStyle
import com.android.purebilibili.core.theme.LocalAppUiStyle
import com.android.purebilibili.core.ui.currentAppContentColor
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.ui.rememberPlatformIcon
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.ui.rememberPlatformIcon
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.ui.rememberPlatformIcon
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.ui.rememberPlatformIcon
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.ui.rememberPlatformIcon
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.rememberPlatformIcon
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.ui.renderer.material3.AppMaterial3Icon
import com.android.purebilibili.core.ui.renderer.miuix.AppMiuixIcon

@Composable
fun AppIcon(
    imageVector: ImageVector,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    tint: Color = currentAppContentColor(),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
) = when (LocalAppUiStyle.current) {
    AppUiStyle.MATERIAL3 -> AppMaterial3Icon(imageVector, contentDescription, modifier, tint)
    AppUiStyle.MIUIX -> AppMiuixIcon(imageVector, contentDescription, modifier, tint)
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
) {
    val resolvedIcon = rememberPlatformIcon(imageVector)
    when (LocalAppUiStyle.current) {
        AppUiStyle.MATERIAL3 -> AppMaterial3Icon(resolvedIcon, contentDescription, modifier, tint)
        AppUiStyle.MIUIX -> AppMiuixIcon(resolvedIcon, contentDescription, modifier, tint)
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

@Composable
fun AppIcon(
    bitmap: ImageBitmap,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    tint: Color = currentAppContentColor(),
) = when (LocalAppUiStyle.current) {
    AppUiStyle.MATERIAL3 -> AppMaterial3Icon(bitmap, contentDescription, modifier, tint)
    AppUiStyle.MIUIX -> AppMiuixIcon(bitmap, contentDescription, modifier, tint)
}

@Composable
fun AppIcon(
    painter: Painter,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    tint: Color = currentAppContentColor(),
) = when (LocalAppUiStyle.current) {
    AppUiStyle.MATERIAL3 -> AppMaterial3Icon(painter, contentDescription, modifier, tint)
    AppUiStyle.MIUIX -> AppMiuixIcon(painter, contentDescription, modifier, tint)
}

@Composable
fun AppIcon(
    painter: Painter,
    tint: ColorProducer?,
    contentDescription: String?,
    modifier: Modifier = Modifier,
) = when (LocalAppUiStyle.current) {
    AppUiStyle.MATERIAL3 -> AppMaterial3Icon(painter, tint, contentDescription, modifier)
    AppUiStyle.MIUIX -> AppMiuixIcon(painter, tint, contentDescription, modifier)
}
