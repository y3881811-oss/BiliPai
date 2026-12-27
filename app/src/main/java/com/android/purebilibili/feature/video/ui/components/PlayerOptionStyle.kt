package com.android.purebilibili.feature.video.ui.components

<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.ui.liquidglass.primitives.withGlassCorners
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.liquidglass.primitives.withGlassCorners
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import com.android.purebilibili.core.theme.AppUiStyle
import com.android.purebilibili.core.theme.resolveCustomSelectionContentColor
import com.android.purebilibili.core.ui.AppContentColors
import com.android.purebilibili.core.ui.AppShapes
import com.android.purebilibili.core.ui.AppSurfaceTokens
import com.android.purebilibili.core.ui.isMiuixNonGlassEnabled

/** 自绘选项仅在 Miuix 非玻璃路径收口；MD3 与玻璃继续使用调用方原有样式。
 * 画面上的深色面板显式传入深色底面，避免跟随浅色应用主题生成浅底选中块。
 */
@Composable
internal fun playerOptionContainerColor(
    selected: Boolean,
    fallback: Color,
    surface: Color = AppSurfaceTokens.background(),
): Color = if (selected && isMiuixNonGlassEnabled()) {
    AppSurfaceTokens.resolveSelectionContainer(AppContentColors.accent(), surface, AppUiStyle.MIUIX, false)
} else fallback

@Composable
internal fun playerOptionContentColor(
    selected: Boolean,
    fallback: Color,
    surface: Color = AppSurfaceTokens.background(),
): Color = if (selected && isMiuixNonGlassEnabled()) {
    resolveCustomSelectionContentColor(
        AppContentColors.accent(), playerOptionContainerColor(true, fallback, surface),
    )
} else fallback

@Composable
internal fun playerOptionShape(fallback: Shape): Shape =
<<<<<<< HEAD
<<<<<<< HEAD
    if (isMiuixNonGlassEnabled()) AppShapes.SelectionIndicator else fallback
=======
    if (isMiuixNonGlassEnabled()) AppShapes.SelectionIndicator else fallback.withGlassCorners(
        com.android.purebilibili.core.ui.LocalAppThemeConfig.current.liquidGlassEnabled,
    )
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    if (isMiuixNonGlassEnabled()) AppShapes.SelectionIndicator else fallback.withGlassCorners(
        com.android.purebilibili.core.ui.LocalAppThemeConfig.current.liquidGlassEnabled,
    )
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
