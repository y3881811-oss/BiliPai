package com.android.purebilibili.core.ui.components

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.android.purebilibili.core.theme.AppUiStyle
import com.android.purebilibili.core.theme.LocalAppUiStyle
import com.android.purebilibili.core.ui.renderer.material3.AppMaterial3IconButton
import com.android.purebilibili.core.ui.renderer.miuix.AppMiuixIconButton
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.ui.liquidglass.primitives.withGlassCorners
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.liquidglass.primitives.withGlassCorners
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.runtime.remember
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.android.purebilibili.core.theme.AppUiStyle
import com.android.purebilibili.core.theme.LocalAppUiStyle
import com.android.purebilibili.core.ui.AppChromeSizeTokens
import com.android.purebilibili.core.ui.AppSurfaceTokens
import com.android.purebilibili.core.ui.LocalAppThemeConfig
import com.android.purebilibili.core.ui.renderer.material3.AppMaterial3IconButton
import com.android.purebilibili.core.ui.renderer.miuix.AppMiuixIconButton
import com.android.purebilibili.core.ui.transition.AppBackCapsuleLabelChip
import com.android.purebilibili.core.ui.transition.LocalNavBackButtonAnchorRegistry
import com.android.purebilibili.core.ui.transition.LocalNavBackButtonAutoLabel
import com.android.purebilibili.core.ui.transition.navBackButtonTransitionAnchor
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

@Immutable
data class AppIconButtonColors(
    val containerColor: Color = Color.Unspecified,
    val contentColor: Color = Color.Unspecified,
    val disabledContainerColor: Color = Color.Unspecified,
    val disabledContentColor: Color = Color.Unspecified,
)

object AppIconButtonDefaults {
    fun colors(
        containerColor: Color = Color.Unspecified,
        contentColor: Color = Color.Unspecified,
        disabledContainerColor: Color = Color.Unspecified,
        disabledContentColor: Color = Color.Unspecified,
    ): AppIconButtonColors = AppIconButtonColors(
        containerColor = containerColor,
        contentColor = contentColor,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor,
    )
}

internal enum class AppIconButtonVariant {
    Standard,
    Filled,
}

@Composable
fun AppIconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: AppIconButtonColors? = null,
    interactionSource: MutableInteractionSource? = null,
    content: @Composable () -> Unit,
) = AppIconButtonImpl(
    onClick = onClick,
    modifier = modifier,
    enabled = enabled,
    colors = colors,
    interactionSource = interactionSource,
    variant = AppIconButtonVariant.Standard,
    content = content,
)

@Composable
fun AppFilledIconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: AppIconButtonColors? = null,
    interactionSource: MutableInteractionSource? = null,
    content: @Composable () -> Unit,
) = AppIconButtonImpl(
    onClick = onClick,
    modifier = modifier,
    enabled = enabled,
    colors = colors,
    interactionSource = interactionSource,
    variant = AppIconButtonVariant.Filled,
    content = content,
)

@Composable
private fun AppIconButtonImpl(
    onClick: () -> Unit,
    modifier: Modifier,
    enabled: Boolean,
    colors: AppIconButtonColors?,
    interactionSource: MutableInteractionSource?,
    variant: AppIconButtonVariant,
    content: @Composable () -> Unit,
): Unit = AppExactTouchTargets {
    val feedbackClick = appActionWithFeedback(onClick)
    val decorator = LocalAppTopBarIconDecorator.current.takeIf {
        LocalAppTopBarIconDecorationEnabled.current
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    if (decorator != null) {
        androidx.compose.runtime.CompositionLocalProvider(LocalAppTopBarIconDecorationEnabled provides false) {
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
    val autoBackLabel = LocalNavBackButtonAutoLabel.current?.takeIf { label ->
        if (!LocalAppTopBarNavBackAutoCapsuleActive.current || variant != AppIconButtonVariant.Standard || label.text.isBlank()) {
            return@takeIf false
        }
        val registry = LocalNavBackButtonAnchorRegistry.current
        registry == null || registry.hostView == null || registry.hostView === LocalView.current
    }
    if (autoBackLabel != null) {
        val baseContentColor = LocalContentColor.current
        val contentColor = if (enabled) {
            colors?.contentColor?.takeIf { it != Color.Unspecified } ?: baseContentColor
        } else {
            colors?.disabledContentColor?.takeIf { it != Color.Unspecified }
                ?: baseContentColor.copy(alpha = 0.38f)
        }
        val resolvedInteractionSource = interactionSource ?: remember { MutableInteractionSource() }
        val anchorModifier = modifier.navBackButtonTransitionAnchor(
            autoSlot = false,
            isCloseIcon = false,
            label = autoBackLabel,
        )
        val capsuleBody: @Composable (Modifier) -> Unit = { shellModifier ->
            val glassSurfaceProvided = LocalAppIconButtonGlassSurfaceProvided.current
<<<<<<< HEAD
<<<<<<< HEAD
=======
            val capsuleShape = CircleShape.withGlassCorners(LocalAppThemeConfig.current.liquidGlassEnabled)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            val capsuleShape = CircleShape.withGlassCorners(LocalAppThemeConfig.current.liquidGlassEnabled)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            val explicitContainer = if (enabled) {
                colors?.containerColor?.takeIf { it != Color.Unspecified }
            } else {
                colors?.disabledContainerColor?.takeIf { it != Color.Unspecified }
            }
            val fallbackBackground = when {
                explicitContainer != null -> explicitContainer
                glassSurfaceProvided || !LocalAppThemeConfig.current.liquidGlassEnabled -> Color.Transparent
                else -> AppSurfaceTokens.surfaceContainer().copy(alpha = 0.72f)
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(3.dp),
                modifier = shellModifier
                    .height(AppChromeSizeTokens.TopBarIconVisualSize)
                    .defaultMinSize(minWidth = AppChromeSizeTokens.TopBarIconVisualSize)
<<<<<<< HEAD
<<<<<<< HEAD
                    .clip(CircleShape)
                    .then(
                        if (fallbackBackground != Color.Transparent) {
                            Modifier.background(fallbackBackground, CircleShape)
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    .clip(capsuleShape)
                    .then(
                        if (fallbackBackground != Color.Transparent) {
                            Modifier.background(fallbackBackground, capsuleShape)
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        } else Modifier
                    )
                    .clickable(
                        interactionSource = resolvedInteractionSource,
                        indication = LocalIndication.current,
                        enabled = enabled,
                        role = Role.Button,
                        onClick = feedbackClick,
                    )
                    .padding(start = 10.dp, end = if (autoBackLabel.isNumericBadge) 10.dp else 13.dp),
            ) {
                CompositionLocalProvider(LocalContentColor provides contentColor) {
                    Box(modifier = Modifier.size(20.dp), contentAlignment = Alignment.Center) {
                        content()
                    }
                    AppBackCapsuleLabelChip(
                        label = autoBackLabel,
                        contentColor = contentColor,
                    )
                }
            }
        }
        CompositionLocalProvider(
            LocalAppTopBarIconDecorationEnabled provides false,
            LocalAppTopBarNavBackAutoCapsuleActive provides false,
        ) {
            if (decorator != null) {
                decorator.RenderCapsule(anchorModifier, enabled = enabled, content = capsuleBody)
            } else {
                capsuleBody(anchorModifier)
            }
        }
        return@AppExactTouchTargets
    }
    if (decorator != null) {
        CompositionLocalProvider(
            LocalAppTopBarIconDecorationEnabled provides false,
            LocalAppTopBarNavBackAutoCapsuleActive provides false,
        ) {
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
            decorator.Render(modifier, enabled) { innerModifier ->
                AppIconButtonImpl(onClick, innerModifier, enabled, colors, interactionSource, variant, content)
            }
        }
        return@AppExactTouchTargets
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    // 玻璃图标的弹性由外层 dock 提供，普通 MD3 图标保留原生涟漪与固定形状。
    val elasticFeedbackEnabled = enabled &&
        ((LocalAppUiStyle.current == AppUiStyle.MIUIX &&
            com.android.purebilibili.core.ui.LocalAppThemeConfig.current.liquidGlassEnabled) ||
            LocalAppIconButtonGlassSurfaceProvided.current)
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
    // 开启液态玻璃时 MD3 与 Miuix 共用统一弹性反馈；关闭玻璃时 MD3 保留原生涟漪与固定形状。
    val glassDecision = com.android.purebilibili.core.ui.liquidglass.policy.currentLiquidGlassDecision(
        scene = com.android.purebilibili.core.ui.AppLiquidGlassScene.OTHER_COMPONENTS,
    )
    val elasticFeedbackEnabled = enabled &&
        glassDecision.motionEnabled &&
        (glassDecision.useGlassSurface || LocalAppIconButtonGlassSurfaceProvided.current)
    val glassHighlightShape = androidx.compose.foundation.shape.RoundedCornerShape(
        com.android.purebilibili.core.ui.AppChromeSizeTokens.MiuixNativeCompactCornerRadiusDp.dp,
<<<<<<< HEAD
<<<<<<< HEAD
    )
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
    ).withGlassCorners(glassDecision.useGlassSurface ||
        (LocalAppIconButtonGlassSurfaceProvided.current && LocalAppThemeConfig.current.liquidGlassEnabled))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    ).withGlassCorners(glassDecision.useGlassSurface ||
        (LocalAppIconButtonGlassSurfaceProvided.current && LocalAppThemeConfig.current.liquidGlassEnabled))
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    ProvideAppElasticFeedback(enabled = elasticFeedbackEnabled) {
        when (LocalAppUiStyle.current) {
            AppUiStyle.MATERIAL3 -> AppMaterial3IconButton(
                onClick = feedbackClick,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                modifier = modifier,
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
                modifier = if (glassDecision.useGlassSurface && !LocalAppIconButtonGlassSurfaceProvided.current) {
                    modifier.appElasticPress(
                        enabled = elasticFeedbackEnabled,
                        highlightShape = glassHighlightShape,
                    )
                } else {
                    modifier
                },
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
                enabled = enabled,
                colors = colors,
                interactionSource = interactionSource,
                variant = variant,
                content = content,
            )
            AppUiStyle.MIUIX -> AppMiuixIconButton(
                onClick = feedbackClick,
                modifier = modifier.appElasticPress(
                    enabled = elasticFeedbackEnabled,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    highlightShape = androidx.compose.foundation.shape.RoundedCornerShape(
                        com.android.purebilibili.core.ui.AppChromeSizeTokens.MiuixNativeCompactCornerRadiusDp.dp,
                    ),
=======
                    highlightShape = glassHighlightShape,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    highlightShape = glassHighlightShape,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    highlightShape = glassHighlightShape,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    highlightShape = glassHighlightShape,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    highlightShape = glassHighlightShape,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    highlightShape = glassHighlightShape,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                ),
                enabled = enabled,
                colors = colors,
                interactionSource = interactionSource,
                variant = variant,
                content = content,
            )
        }
    }
}
