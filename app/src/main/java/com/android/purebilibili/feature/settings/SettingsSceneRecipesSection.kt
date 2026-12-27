package com.android.purebilibili.feature.settings

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import android.os.Build
import com.android.purebilibili.core.ui.components.appHorizontalScroll as horizontalScroll
import androidx.compose.foundation.layout.Arrangement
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
import com.android.purebilibili.core.ui.components.appHorizontalScroll as horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import com.android.purebilibili.core.ui.components.appVerticalScroll as verticalScroll
import com.android.purebilibili.core.store.PlaybackCompletionBehavior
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
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.Headphones
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.Movie
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material.icons.outlined.Restore
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import com.android.purebilibili.R
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.android.purebilibili.core.store.SettingsManager
import com.android.purebilibili.core.theme.AppUiStyle
import com.android.purebilibili.core.theme.LocalAppUiStyle
import com.android.purebilibili.core.ui.AppAlertDialog
import com.android.purebilibili.core.ui.AppContentColors
import com.android.purebilibili.core.ui.AppHapticScene
import com.android.purebilibili.core.ui.AppShapes
import com.android.purebilibili.core.ui.AppSurfaceTokens
import com.android.purebilibili.core.ui.ContainerLevel
import com.android.purebilibili.core.ui.LocalAppThemeConfig
import com.android.purebilibili.core.ui.components.AppIcon
import com.android.purebilibili.core.ui.components.AppIconButton
import com.android.purebilibili.core.ui.components.AppPreferenceDivider
import com.android.purebilibili.core.ui.components.AppPreferenceSectionTitle
import com.android.purebilibili.core.ui.components.AppSurface
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.ui.components.AppTextButton
import com.android.purebilibili.core.ui.rememberAppHapticFeedback
import com.android.purebilibili.feature.audio.player.SLEEP_TIMER_FADE_DURATION_DEFAULT_SEC
import androidx.compose.runtime.mutableStateOf
import kotlinx.coroutines.launch
import com.android.purebilibili.core.util.localizedString
import com.android.purebilibili.core.ui.AppStatusPillBus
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

private fun AppearanceSceneRecipe.semanticIcon(): ImageVector = when (this) {
    AppearanceSceneRecipe.NATIVE_MD3 -> Icons.Outlined.Palette
    AppearanceSceneRecipe.FLUID_MIUIX -> Icons.Outlined.Tune
    AppearanceSceneRecipe.LIQUID_GLASS -> Icons.Outlined.AutoAwesome
    AppearanceSceneRecipe.MIDNIGHT_AMOLED -> Icons.Outlined.DarkMode
}

private fun PlaybackSceneRecipe.semanticIcon(): ImageVector = when (this) {
    PlaybackSceneRecipe.BINGE_IMMERSIVE -> Icons.Outlined.Movie
    PlaybackSceneRecipe.LATE_NIGHT_PODCAST -> Icons.Outlined.Headphones
    PlaybackSceneRecipe.SPEED_RUNNER -> Icons.Outlined.Bolt
}

/**
 * 外观设置顶部场景化一键配方栏（受「配方与玩法引导」开关控制，默认开启）。
 */
@Composable
internal fun AppearanceSceneRecipesSection(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    viewModel: SettingsViewModel,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    viewModel: SettingsViewModel,
    palettes: ThemeOptionPreviewPalettes,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    viewModel: SettingsViewModel,
    palettes: ThemeOptionPreviewPalettes,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    viewModel: SettingsViewModel,
    palettes: ThemeOptionPreviewPalettes,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    viewModel: SettingsViewModel,
    palettes: ThemeOptionPreviewPalettes,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    viewModel: SettingsViewModel,
    palettes: ThemeOptionPreviewPalettes,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    viewModel: SettingsViewModel,
    palettes: ThemeOptionPreviewPalettes,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val guidesEnabled by remember(context) {
        SettingsManager.getSettingsRecipeGuidesEnabled(context)
    }.collectAsStateWithLifecycle(initialValue = true)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    if (!guidesEnabled) return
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
    val undo by viewModel.appearanceUndo.collectAsStateWithLifecycle()
    if (!guidesEnabled) {
        undo?.let { AppearanceUndoButton(viewModel, it) }
        return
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

    val scope = rememberCoroutineScope()
    val haptics = rememberAppHapticFeedback(AppHapticScene.CONTROLS)
    val recipes = remember { filterAppearanceRecipesForApi() }
    val uiStyle = LocalAppUiStyle.current
    val themeConfig = LocalAppThemeConfig.current
    val themeMode by remember(context) { SettingsManager.getThemeMode(context) }
        .collectAsStateWithLifecycle(initialValue = AppThemeMode.FOLLOW_SYSTEM)
    val darkThemeStyle by remember(context) { SettingsManager.getDarkThemeStyle(context) }
        .collectAsStateWithLifecycle(initialValue = DarkThemeStyle.DEFAULT)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val dynamicColorEnabled by remember(context) { SettingsManager.getDynamicColor(context) }
        .collectAsStateWithLifecycle(initialValue = true)
    val customizedItems = remember(uiStyle, themeMode, darkThemeStyle, themeConfig.liquidGlassEnabled, dynamicColorEnabled, themeConfig.focusViewingHideStatsEnabled) {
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
    val colorSource by remember(context) { SettingsManager.getMd3ColorSource(context) }
        .collectAsStateWithLifecycle(initialValue = Md3ColorSource.FOLLOW_WALLPAPER)
    val schedule by remember(context) { SettingsManager.getDarkThemeSchedule(context) }
        .collectAsStateWithLifecycle(initialValue = DarkThemeSchedule())
    val customizedItems = remember(schedule.enabled, uiStyle, themeMode, darkThemeStyle, themeConfig.liquidGlassEnabled, colorSource, themeConfig.focusViewingHideStatsEnabled) {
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
        collectCustomizedAppearanceSettings(
            uiStyleLabel = if (uiStyle == AppUiStyle.MIUIX) "Miuix" else "Material 3",
            isDefaultUiStyle = uiStyle == AppUiStyle.MATERIAL3,
            themeModeLabel = themeMode.label,
            isFollowSystemTheme = themeMode == AppThemeMode.FOLLOW_SYSTEM,
            amoledDarkEnabled = darkThemeStyle == DarkThemeStyle.AMOLED,
            liquidGlassEnabled = themeConfig.liquidGlassEnabled,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            dynamicColorEnabled = dynamicColorEnabled,
            focusViewingHideStatsEnabled = themeConfig.focusViewingHideStatsEnabled,
        )
    }
    var showCustomizedDialog by remember { mutableStateOf(false) }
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
            colorSource = colorSource,
            focusViewingHideStatsEnabled = themeConfig.focusViewingHideStatsEnabled,
            scheduleEnabled = schedule.enabled,
        )
    }
    var showCustomizedDialog by remember { mutableStateOf(false) }
    var confirmReset by remember { mutableStateOf(false) }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    var pendingRecipe by rememberSaveable { mutableStateOf<AppearanceSceneRecipe?>(null) }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    var pendingRecipe by rememberSaveable { mutableStateOf<AppearanceSceneRecipe?>(null) }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    var pendingRecipe by rememberSaveable { mutableStateOf<AppearanceSceneRecipe?>(null) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    var pendingRecipe by rememberSaveable { mutableStateOf<AppearanceSceneRecipe?>(null) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    var pendingRecipe by rememberSaveable { mutableStateOf<AppearanceSceneRecipe?>(null) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    var pendingRecipe by rememberSaveable { mutableStateOf<AppearanceSceneRecipe?>(null) }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    Column(modifier = modifier.fillMaxWidth()) {
        RecipeSectionHeader(
            title = stringResource(R.string.w16b_recipe_app_title),
            customizedCount = customizedItems.size,
            onShowCustomized = { showCustomizedDialog = true },
            onHide = {
                scope.launch {
                    SettingsManager.setSettingsRecipeGuidesEnabled(context, false)
                    AppStatusPillBus.showOrToast(context, localizedString(R.string.w16b_recipe_hidden_msg, "已隐藏配方引导，可在使用技巧中重新开启"))
                }
            },
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            recipes.forEach { recipe ->
                SceneRecipeCard(
                    icon = recipe.semanticIcon(),
                    title = recipe.title,
                    subtitle = recipe.subtitle,
                    onClick = {
                        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        scope.launch {
                            when (recipe) {
                                AppearanceSceneRecipe.NATIVE_MD3 -> {
                                    SettingsManager.setUiStyle(context, AppUiStyle.MATERIAL3)
                                    SettingsManager.setAndroidNativeLiquidGlassEnabled(context, false)
                                    SettingsManager.setDynamicColor(context, true)
                                }
                                AppearanceSceneRecipe.FLUID_MIUIX -> {
                                    SettingsManager.setUiStyle(context, AppUiStyle.MIUIX)
                                    SettingsManager.setAndroidNativeLiquidGlassEnabled(context, false)
=======
                        viewModel.applySceneRecipe { context ->
                            when (recipe) {
                                AppearanceSceneRecipe.NATIVE_MD3 -> {
                                    SettingsManager.setThemePresentation(context, AppUiStyle.MATERIAL3, false)
                                    SettingsManager.setDynamicColor(context, true)
                                }
                                AppearanceSceneRecipe.FLUID_MIUIX -> {
                                    SettingsManager.setThemePresentation(context, AppUiStyle.MIUIX, false)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
                                }
                                AppearanceSceneRecipe.LIQUID_GLASS -> {
                                    SettingsManager.setAndroidNativeLiquidGlassEnabled(context, true)
                                    SettingsManager.setDynamicColor(context, true)
                                }
                                AppearanceSceneRecipe.MIDNIGHT_AMOLED -> {
<<<<<<< HEAD
                                    SettingsManager.setThemeMode(context, AppThemeMode.DARK)
=======
                                    SettingsManager.setThemeMode(context, AppThemeMode.DARK, disableSchedule = true)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
                                    SettingsManager.setDarkThemeStyle(context, DarkThemeStyle.AMOLED)
                                }
                            }
                            com.android.purebilibili.core.util.AnalyticsHelper.logRecipeApplied(
                                category = "appearance",
                                recipeId = recipe.name.lowercase(),
                            )
                            AppStatusPillBus.showOrToast(context, recipe.summaryToast)
                        }
                    },
=======
                        pendingRecipe = recipe
                    },
                    preview = { RecipeThumbnail(recipe, palettes) },
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                        pendingRecipe = recipe
                    },
                    preview = { RecipeThumbnail(recipe, palettes) },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                        pendingRecipe = recipe
                    },
                    preview = { RecipeThumbnail(recipe, palettes) },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        pendingRecipe = recipe
                    },
                    preview = { RecipeThumbnail(recipe, palettes) },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        pendingRecipe = recipe
                    },
                    preview = { RecipeThumbnail(recipe, palettes) },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        pendingRecipe = recipe
                    },
                    preview = { RecipeThumbnail(recipe, palettes) },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                )
            }
            SceneRecipeCard(
                icon = Icons.Outlined.Restore,
                title = stringResource(R.string.w16b_recipe_reset_app),
                subtitle = stringResource(R.string.w16b_recipe_m3_sys),
                onClick = {
                    haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    scope.launch {
                        SettingsManager.setUiStyle(context, AppUiStyle.MATERIAL3)
                        SettingsManager.setThemeMode(context, AppThemeMode.FOLLOW_SYSTEM)
                        SettingsManager.setDarkThemeStyle(context, DarkThemeStyle.DEFAULT)
                        SettingsManager.setAndroidNativeLiquidGlassEnabled(
                            context,
                            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU,
                        )
                        SettingsManager.setDynamicColor(context, true)
                        AppStatusPillBus.showOrToast(context, localizedString(R.string.w16b_recipe_reset_app_msg, "已恢复默认外观风格"))
                    }
=======
                    confirmReset = true
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
                },
            )
        }
    }

<<<<<<< HEAD
=======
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
                    confirmReset = true
                },
            )
        }
        undo?.let { AppearanceUndoButton(viewModel, it) }
    }

    pendingRecipe?.let { recipe ->
        AppearanceRecipeDialog(
            recipe = recipe,
            onDismiss = { pendingRecipe = null },
            onApply = {
                pendingRecipe = null
                viewModel.applyAppearanceRecipe(recipe)
            },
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
    if (confirmReset) {
        CustomizedSettingsSummaryDialog(
            title = stringResource(R.string.w16b_recipe_reset_app),
            items = customizedItems,
            onDismiss = { confirmReset = false },
            onReset = {
                viewModel.applySceneRecipe { context ->
                    SettingsManager.setThemePresentation(
                        context,
                        AppUiStyle.MATERIAL3,
                        liquidGlassEnabled = false,
                    )
                    SettingsManager.setThemeMode(context, AppThemeMode.FOLLOW_SYSTEM, disableSchedule = true)
                    SettingsManager.setDarkThemeStyle(context, DarkThemeStyle.DEFAULT)
                    SettingsManager.setDynamicColor(context, true)
                    SettingsManager.setFocusViewingHideStatsEnabled(context, false)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                    viewModel.clearAppearanceUndo()
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    viewModel.clearAppearanceUndo()
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    viewModel.clearAppearanceUndo()
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    viewModel.clearAppearanceUndo()
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    viewModel.clearAppearanceUndo()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    viewModel.clearAppearanceUndo()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    AppStatusPillBus.showOrToast(context, localizedString(R.string.w16b_recipe_reset_app_msg, "已恢复默认外观风格"))
                }
            },
        )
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
    if (showCustomizedDialog) {
        CustomizedSettingsSummaryDialog(
            title = stringResource(R.string.w16b_recipe_custom_app),
            items = customizedItems,
            onDismiss = { showCustomizedDialog = false },
        )
    }
}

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
@Composable
private fun RecipeThumbnail(recipe: AppearanceSceneRecipe, palettes: ThemeOptionPreviewPalettes) {
    when (recipe) {
        AppearanceSceneRecipe.NATIVE_MD3 -> SettingsOptionPreviewThumb(SettingsOptionPreview.ThemeStyle(false))
        AppearanceSceneRecipe.FLUID_MIUIX -> SettingsOptionPreviewThumb(SettingsOptionPreview.ThemeStyle(true))
        AppearanceSceneRecipe.MIDNIGHT_AMOLED -> ThemeOptionPreviewThumb(ThemeOptionPreviewKind.AMOLED, palettes)
        AppearanceSceneRecipe.LIQUID_GLASS -> AppIcon(
            imageVector = recipe.semanticIcon(), contentDescription = null,
            tint = AppContentColors.accent(), modifier = Modifier.size(30.dp),
        )
    }
}

@Composable
private fun AppearanceUndoButton(viewModel: SettingsViewModel, change: AppearanceUndo) {
    AppTextButton(
        onClick = { viewModel.undoAppearanceRecipe(change) },
        modifier = Modifier.fillMaxWidth(),
    ) {
        AppText(stringResource(R.string.recipe_undo, change.recipe.title))
    }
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
/**
 * 播放设置顶部高频场景配方栏（受「配方与玩法引导」开关控制，默认开启）。
 */
@Composable
internal fun PlaybackSceneRecipesSection(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    viewModel: SettingsViewModel,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    viewModel: SettingsViewModel,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    viewModel: SettingsViewModel,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    viewModel: SettingsViewModel,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    viewModel: SettingsViewModel,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    viewModel: SettingsViewModel,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    viewModel: SettingsViewModel,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val guidesEnabled by remember(context) {
        SettingsManager.getSettingsRecipeGuidesEnabled(context)
    }.collectAsStateWithLifecycle(initialValue = true)
<<<<<<< HEAD
<<<<<<< HEAD
    if (!guidesEnabled) return
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val playbackUndo by viewModel.playbackUndo.collectAsStateWithLifecycle()
    if (!guidesEnabled) {
        playbackUndo?.let { PlaybackUndoButton(viewModel, it) }
        return
    }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    val scope = rememberCoroutineScope()
    val haptics = rememberAppHapticFeedback(AppHapticScene.CONTROLS)
    val autoPlayEnabled by remember(context) { SettingsManager.getAutoPlay(context) }
        .collectAsStateWithLifecycle(initialValue = remember(context) { SettingsManager.getAutoPlaySync(context) })
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val completion by remember(context) { SettingsManager.getPlaybackCompletionBehavior(context) }
        .collectAsStateWithLifecycle(initialValue = PlaybackCompletionBehavior.STOP_AFTER_CURRENT)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    val completion by remember(context) { SettingsManager.getPlaybackCompletionBehavior(context) }
        .collectAsStateWithLifecycle(initialValue = PlaybackCompletionBehavior.STOP_AFTER_CURRENT)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val completion by remember(context) { SettingsManager.getPlaybackCompletionBehavior(context) }
        .collectAsStateWithLifecycle(initialValue = PlaybackCompletionBehavior.STOP_AFTER_CURRENT)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val completion by remember(context) { SettingsManager.getPlaybackCompletionBehavior(context) }
        .collectAsStateWithLifecycle(initialValue = PlaybackCompletionBehavior.STOP_AFTER_CURRENT)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val completion by remember(context) { SettingsManager.getPlaybackCompletionBehavior(context) }
        .collectAsStateWithLifecycle(initialValue = PlaybackCompletionBehavior.STOP_AFTER_CURRENT)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val completion by remember(context) { SettingsManager.getPlaybackCompletionBehavior(context) }
        .collectAsStateWithLifecycle(initialValue = PlaybackCompletionBehavior.CONTINUE_CURRENT_LOGIC)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val completion by remember(context) { SettingsManager.getPlaybackCompletionBehavior(context) }
        .collectAsStateWithLifecycle(initialValue = PlaybackCompletionBehavior.CONTINUE_CURRENT_LOGIC)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val bgPlayEnabled by remember(context) { SettingsManager.getBackgroundPlaybackEnabled(context) }
        .collectAsStateWithLifecycle(initialValue = remember(context) { SettingsManager.getBackgroundPlaybackEnabledSync(context) })
    val loudnessEnabled by remember(context) { SettingsManager.getLoudnessNormalizationEnabled(context) }
        .collectAsStateWithLifecycle(initialValue = remember(context) { SettingsManager.getLoudnessNormalizationEnabledSync(context) })
    val sleepFadeEnabled by remember(context) { SettingsManager.getSleepTimerFadeOutEnabled(context) }
        .collectAsStateWithLifecycle(initialValue = remember(context) { SettingsManager.getSleepTimerFadeOutEnabledSync(context) })
    val sleepFadeDurationSec by remember(context) { SettingsManager.getSleepTimerFadeDurationSec(context) }
        .collectAsStateWithLifecycle(initialValue = remember(context) { SettingsManager.getSleepTimerFadeDurationSecSync(context) })
    val longPressSpeedLockEnabled by remember(context) { SettingsManager.getLongPressSpeedLockEnabled(context) }
        .collectAsStateWithLifecycle(initialValue = remember(context) { SettingsManager.getLongPressSpeedLockEnabledSync(context) })
    val twoFingerVerticalSpeedEnabled by remember(context) { SettingsManager.getTwoFingerVerticalSpeedEnabled(context) }
        .collectAsStateWithLifecycle(initialValue = false)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val customizedItems = remember(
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
    val twoFingerHorizontalSpeedEnabled by remember(context) { SettingsManager.getTwoFingerHorizontalSpeedEnabled(context) }
        .collectAsStateWithLifecycle(initialValue = false)
    val stopOnExit by remember(context) { SettingsManager.getStopPlaybackOnExit(context) }
        .collectAsStateWithLifecycle(initialValue = true)
    val ambient by remember(context) { SettingsManager.getVideoAmbientSettings(context) }
        .collectAsStateWithLifecycle(initialValue = com.android.purebilibili.feature.video.ambient.AmbientSettings())
    val customizedItems = remember(
        completion,
        stopOnExit,
        ambient.enabled,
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
        autoPlayEnabled,
        bgPlayEnabled,
        loudnessEnabled,
        sleepFadeEnabled,
        sleepFadeDurationSec,
        longPressSpeedLockEnabled,
        twoFingerVerticalSpeedEnabled,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        twoFingerHorizontalSpeedEnabled,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        twoFingerHorizontalSpeedEnabled,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        twoFingerHorizontalSpeedEnabled,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        twoFingerHorizontalSpeedEnabled,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        twoFingerHorizontalSpeedEnabled,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        twoFingerHorizontalSpeedEnabled,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        twoFingerHorizontalSpeedEnabled,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    ) {
        collectCustomizedPlaybackSettings(
            autoPlayEnabled = autoPlayEnabled,
            bgPlayEnabled = bgPlayEnabled,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            completion = completion,
            stopOnExit = stopOnExit,
            ambientEnabled = ambient.enabled,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
            completion = completion,
            stopOnExit = stopOnExit,
            ambientEnabled = ambient.enabled,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            completion = completion,
            stopOnExit = stopOnExit,
            ambientEnabled = ambient.enabled,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            completion = completion,
            stopOnExit = stopOnExit,
            ambientEnabled = ambient.enabled,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            completion = completion,
            stopOnExit = stopOnExit,
            ambientEnabled = ambient.enabled,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            completion = completion,
            stopOnExit = stopOnExit,
            ambientEnabled = ambient.enabled,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            completion = completion,
            stopOnExit = stopOnExit,
            ambientEnabled = ambient.enabled,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            loudnessEnabled = loudnessEnabled,
            sleepFadeEnabled = sleepFadeEnabled,
            sleepFadeDurationSec = sleepFadeDurationSec,
            longPressSpeedLockEnabled = longPressSpeedLockEnabled,
            twoFingerVerticalSpeedEnabled = twoFingerVerticalSpeedEnabled,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        )
    }
    var showCustomizedDialog by remember { mutableStateOf(false) }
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
            twoFingerHorizontalSpeedEnabled = twoFingerHorizontalSpeedEnabled,
        )
    }
    var showCustomizedDialog by remember { mutableStateOf(false) }
    var confirmReset by remember { mutableStateOf(false) }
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

    Column(modifier = modifier.fillMaxWidth()) {
        RecipeSectionHeader(
            title = stringResource(R.string.w16b_recipe_pb_title),
            customizedCount = customizedItems.size,
            onShowCustomized = { showCustomizedDialog = true },
            onHide = {
                scope.launch {
                    SettingsManager.setSettingsRecipeGuidesEnabled(context, false)
                    AppStatusPillBus.showOrToast(context, localizedString(R.string.w16b_recipe_hidden_msg, "已隐藏配方引导，可在使用技巧中重新开启"))
                }
            },
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            PlaybackSceneRecipe.entries.forEach { recipe ->
                SceneRecipeCard(
                    icon = recipe.semanticIcon(),
                    title = recipe.title,
                    subtitle = recipe.subtitle,
                    onClick = {
                        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        scope.launch {
                            when (recipe) {
                                PlaybackSceneRecipe.BINGE_IMMERSIVE -> {
=======
=======
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
                        viewModel.applySceneRecipe { context ->
                            when (recipe) {
                                PlaybackSceneRecipe.BINGE_IMMERSIVE -> {
                                    SettingsManager.setPlaybackCompletionBehavior(context, PlaybackCompletionBehavior.CONTINUE_CURRENT_LOGIC)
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
                                    SettingsManager.setAutoPlay(context, true)
                                    SettingsManager.setVideoAmbientEnabled(context, true)
                                }
                                PlaybackSceneRecipe.LATE_NIGHT_PODCAST -> {
                                    SettingsManager.setStopPlaybackOnExit(context, false)
                                    SettingsManager.setBackgroundPlaybackEnabled(context, true)
                                    SettingsManager.setLoudnessNormalizationEnabled(context, true)
                                    SettingsManager.setSleepTimerFadeOutEnabled(context, true)
                                    SettingsManager.setSleepTimerFadeDurationSec(context, 20)
                                }
                                PlaybackSceneRecipe.SPEED_RUNNER -> {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                                    SettingsManager.setPlaybackCompletionBehavior(context, PlaybackCompletionBehavior.CONTINUE_CURRENT_LOGIC)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                                    SettingsManager.setPlaybackCompletionBehavior(context, PlaybackCompletionBehavior.CONTINUE_CURRENT_LOGIC)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                                    SettingsManager.setPlaybackCompletionBehavior(context, PlaybackCompletionBehavior.CONTINUE_CURRENT_LOGIC)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                                    SettingsManager.setPlaybackCompletionBehavior(context, PlaybackCompletionBehavior.CONTINUE_CURRENT_LOGIC)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                                    SettingsManager.setPlaybackCompletionBehavior(context, PlaybackCompletionBehavior.CONTINUE_CURRENT_LOGIC)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
                                    SettingsManager.setAutoPlay(context, true)
                                    SettingsManager.setLongPressSpeedLockEnabled(context, true)
                                    SettingsManager.setTwoFingerVerticalSpeedEnabled(context, true)
                                }
                            }
                            com.android.purebilibili.core.util.AnalyticsHelper.logRecipeApplied(
                                category = "playback",
                                recipeId = recipe.name.lowercase(),
                            )
                            AppStatusPillBus.showOrToast(context, recipe.summaryToast)
                        }
=======
                        viewModel.applyPlaybackRecipe(recipe)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        viewModel.applyPlaybackRecipe(recipe)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    },
                )
            }
            SceneRecipeCard(
                icon = Icons.Outlined.Restore,
                title = stringResource(R.string.w16b_recipe_reset_pb),
                subtitle = stringResource(R.string.w16b_recipe_reset_pb_sub),
                onClick = {
                    haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    scope.launch {
                        SettingsManager.setVideoAmbientEnabled(context, false)
                        SettingsManager.setLoudnessNormalizationEnabled(context, false)
                        SettingsManager.setLongPressSpeedLockEnabled(context, false)
                        SettingsManager.setTwoFingerVerticalSpeedEnabled(context, false)
                        SettingsManager.setSleepTimerFadeOutEnabled(context, true)
                        SettingsManager.setSleepTimerFadeDurationSec(context, SLEEP_TIMER_FADE_DURATION_DEFAULT_SEC)
                        AppStatusPillBus.showOrToast(context, localizedString(R.string.w16b_recipe_reset_pb_msg, "已恢复默认播放配方项"))
                    }
=======
                    confirmReset = true
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                    confirmReset = true
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    confirmReset = true
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    confirmReset = true
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    confirmReset = true
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
                },
            )
        }
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    confirmReset = true
                },
            )
        }
        playbackUndo?.let { PlaybackUndoButton(viewModel, it) }
    }

<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    if (confirmReset) {
        CustomizedSettingsSummaryDialog(
            title = stringResource(R.string.w16b_recipe_reset_pb),
            items = customizedItems,
            onDismiss = { confirmReset = false },
            onReset = {
                viewModel.applySceneRecipe { context ->
<<<<<<< HEAD
<<<<<<< HEAD
                    SettingsManager.setPlaybackCompletionBehavior(context, PlaybackCompletionBehavior.STOP_AFTER_CURRENT)
                    SettingsManager.setAutoPlay(context, false)
=======
                    SettingsManager.setPlaybackCompletionBehavior(context, PlaybackCompletionBehavior.CONTINUE_CURRENT_LOGIC)
                    SettingsManager.setAutoPlay(context, true)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    SettingsManager.setPlaybackCompletionBehavior(context, PlaybackCompletionBehavior.CONTINUE_CURRENT_LOGIC)
                    SettingsManager.setAutoPlay(context, true)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    SettingsManager.setBackgroundPlaybackEnabled(context, false)
                    SettingsManager.setStopPlaybackOnExit(context, true)
                    SettingsManager.setVideoAmbientEnabled(context, false)
                    SettingsManager.setLoudnessNormalizationEnabled(context, false)
                    SettingsManager.setLongPressSpeedLockEnabled(context, false)
                    SettingsManager.setTwoFingerVerticalSpeedEnabled(context, false)
<<<<<<< HEAD
<<<<<<< HEAD
                    SettingsManager.setSleepTimerFadeOutEnabled(context, true)
                    SettingsManager.setSleepTimerFadeDurationSec(context, SLEEP_TIMER_FADE_DURATION_DEFAULT_SEC)
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    SettingsManager.setTwoFingerHorizontalSpeedEnabled(context, false)
                    SettingsManager.setSleepTimerFadeOutEnabled(context, true)
                    SettingsManager.setSleepTimerFadeDurationSec(context, SLEEP_TIMER_FADE_DURATION_DEFAULT_SEC)
                    viewModel.clearPlaybackUndo()
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    AppStatusPillBus.showOrToast(context, localizedString(R.string.w16b_recipe_reset_pb_msg, "已恢复默认播放配方项"))
                }
            },
        )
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
    if (showCustomizedDialog) {
        CustomizedSettingsSummaryDialog(
            title = stringResource(R.string.w16b_recipe_custom_pb),
            items = customizedItems,
            onDismiss = { showCustomizedDialog = false },
        )
    }
}

@Composable
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
private fun PlaybackUndoButton(viewModel: SettingsViewModel, change: SettingsViewModel.PlaybackUndo) {
    AppTextButton(
        onClick = { viewModel.undoPlaybackRecipe(change) },
        modifier = Modifier.fillMaxWidth(),
    ) {
        AppText(stringResource(R.string.recipe_undo, change.recipe.title))
    }
}

@Composable
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
private fun RecipeSectionHeader(
    title: String,
    customizedCount: Int,
    onShowCustomized: () -> Unit,
    onHide: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(end = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        AppPreferenceSectionTitle(title)
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (customizedCount > 0) {
                AppTextButton(onClick = onShowCustomized) {
                    AppText(
                        text = stringResource(R.string.w16b_modified_cnt_fmt, customizedCount),
                        style = MaterialTheme.typography.labelMedium,
                        color = AppContentColors.accent(),
                    )
                }
            }
            AppTextButton(onClick = onHide) {
                AppText(
                    text = localizedString(R.string.w11_hide, "隐藏"),
                    style = MaterialTheme.typography.labelMedium,
                    color = AppContentColors.secondaryText(),
                )
            }
        }
    }
}

@Composable
private fun CustomizedSettingsSummaryDialog(
    title: String,
    items: List<CustomizedSettingSummary>,
    onDismiss: () -> Unit,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    onReset: (() -> Unit)? = null,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    onReset: (() -> Unit)? = null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    onReset: (() -> Unit)? = null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    onReset: (() -> Unit)? = null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    onReset: (() -> Unit)? = null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    onReset: (() -> Unit)? = null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    onReset: (() -> Unit)? = null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
) {
    AppAlertDialog(
        onDismissRequest = onDismiss,
        title = { AppText(title) },
        text = {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
=======
            Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
            Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                if (items.isEmpty()) {
                    AppText(
                        text = localizedString(R.string.w16b_all_common_default, "当前常用设置均为默认值。"),
                        style = MaterialTheme.typography.bodyMedium,
                        color = AppContentColors.secondaryText(),
                    )
                } else {
                    items.forEachIndexed { index, entry ->
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            AppText(
                                text = entry.title,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Medium,
                                color = AppContentColors.primaryText(),
                            )
                            AppText(
                                text = stringResource(R.string.w16b_cur_vs_def_fmt, entry.currentValue, entry.defaultValue),
                                style = MaterialTheme.typography.bodySmall,
                                color = AppContentColors.secondaryText(),
                            )
                        }
                        if (index < items.lastIndex) AppPreferenceDivider(startIndent = 0.dp)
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
<<<<<<< HEAD
            AppTextButton(onClick = onDismiss) { AppText(localizedString(R.string.w11_got_it, "知道了")) }
=======
            if (onReset != null && items.isNotEmpty()) {
                AppTextButton(onClick = {
=======
            if (onReset != null && items.isNotEmpty()) {
                AppDialogAction(onClick = {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            if (onReset != null && items.isNotEmpty()) {
                AppDialogAction(onClick = {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            if (onReset != null && items.isNotEmpty()) {
                AppDialogAction(onClick = {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            if (onReset != null && items.isNotEmpty()) {
                AppDialogAction(onClick = {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            if (onReset != null && items.isNotEmpty()) {
                AppDialogAction(onClick = {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            if (onReset != null && items.isNotEmpty()) {
                AppDialogAction(onClick = {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    onDismiss()
                    onReset()
                }) { AppText(title) }
            } else {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                AppTextButton(onClick = onDismiss) { AppText(stringResource(R.string.w11_got_it)) }
=======
                AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.w11_got_it)) }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.w11_got_it)) }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.w11_got_it)) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.w11_got_it)) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.w11_got_it)) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.w11_got_it)) }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            }
        },
        dismissButton = {
            if (onReset != null && items.isNotEmpty()) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                AppTextButton(onClick = onDismiss) { AppText(stringResource(R.string.common_cancel)) }
            }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.common_cancel)) }
            }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.common_cancel)) }
            }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.common_cancel)) }
            }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.common_cancel)) }
            }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.common_cancel)) }
            }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.common_cancel)) }
            }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        },
    )
}

@Composable
private fun SceneRecipeCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    preview: (@Composable () -> Unit)? = null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    preview: (@Composable () -> Unit)? = null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    preview: (@Composable () -> Unit)? = null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    preview: (@Composable () -> Unit)? = null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    preview: (@Composable () -> Unit)? = null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    preview: (@Composable () -> Unit)? = null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
) {
    AppSurface(
        onClick = onClick,
        shape = AppShapes.container(ContainerLevel.Card),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        color = AppSurfaceTokens.cardContainer(),
=======
        color = com.android.purebilibili.core.ui.components.adaptivePreferenceGroupContainerColor(),
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        color = com.android.purebilibili.core.ui.components.adaptivePreferenceGroupContainerColor(),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        color = com.android.purebilibili.core.ui.components.adaptivePreferenceGroupContainerColor(),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        color = com.android.purebilibili.core.ui.components.adaptivePreferenceGroupContainerColor(),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        color = com.android.purebilibili.core.ui.components.adaptivePreferenceGroupContainerColor(),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        color = com.android.purebilibili.core.ui.components.adaptivePreferenceGroupContainerColor(),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        modifier = Modifier
            .width(172.dp)
            .heightIn(min = 82.dp),
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 11.dp),
            verticalArrangement = Arrangement.spacedBy(5.dp),
        ) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            preview?.invoke()
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            preview?.invoke()
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            preview?.invoke()
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            preview?.invoke()
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            preview?.invoke()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            preview?.invoke()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                AppIcon(
=======
                if (preview == null) AppIcon(
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                if (preview == null) AppIcon(
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                if (preview == null) AppIcon(
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                if (preview == null) AppIcon(
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                if (preview == null) AppIcon(
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                if (preview == null) AppIcon(
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    imageVector = icon,
                    contentDescription = null,
                    tint = AppContentColors.accent(),
                    modifier = Modifier.size(16.dp),
                )
                AppText(
                    text = title,
                    style = com.android.purebilibili.core.ui.appSectionLabelTextStyle(),
                    fontWeight = FontWeight.SemiBold,
                    color = AppContentColors.primaryText(),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            AppText(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = AppContentColors.secondaryText(),
                minLines = 2,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

/**
 * 设置搜索空态的「隐藏手感精选」轮换卡片（同样受「配方与玩法引导」开关控制）。
 */
@Composable
internal fun SettingsHiddenGemsSpotlightCard(
    onExploreGem: (SettingsHiddenGem) -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val guidesEnabled by remember(context) {
        SettingsManager.getSettingsRecipeGuidesEnabled(context)
    }.collectAsStateWithLifecycle(initialValue = true)
    if (!guidesEnabled) return

    val gems = SETTINGS_HIDDEN_GEMS
    if (gems.isEmpty()) return
    var index by rememberSaveable { mutableIntStateOf(0) }
    val current = gems[index.coerceIn(0, gems.lastIndex)]
    val haptics = rememberAppHapticFeedback(AppHapticScene.CONTROLS)

    AppSurface(
        shape = AppShapes.container(ContainerLevel.Card),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        color = AppSurfaceTokens.cardContainer(),
=======
        color = com.android.purebilibili.core.ui.components.adaptivePreferenceGroupContainerColor(),
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        color = com.android.purebilibili.core.ui.components.adaptivePreferenceGroupContainerColor(),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        color = com.android.purebilibili.core.ui.components.adaptivePreferenceGroupContainerColor(),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        color = com.android.purebilibili.core.ui.components.adaptivePreferenceGroupContainerColor(),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        color = com.android.purebilibili.core.ui.components.adaptivePreferenceGroupContainerColor(),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        color = com.android.purebilibili.core.ui.components.adaptivePreferenceGroupContainerColor(),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    AppIcon(
                        imageVector = Icons.Outlined.Lightbulb,
                        contentDescription = null,
                        tint = AppContentColors.accent(),
                        modifier = Modifier.size(16.dp),
                    )
                    AppText(
                        text = stringResource(R.string.settings_search_hidden_gems_title),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = AppContentColors.accent(),
                    )
                }
                AppIconButton(
                    onClick = {
                        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        index = resolveNextHiddenGemIndex(index, gems.size)
                    },
                    modifier = Modifier.size(32.dp),
                ) {
                    AppIcon(
                        imageVector = Icons.Rounded.Refresh,
                        contentDescription = stringResource(R.string.settings_search_hidden_gems_next),
                        tint = AppContentColors.secondaryText(),
                        modifier = Modifier.size(16.dp),
                    )
                }
            }
            AppText(
                text = current.title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = AppContentColors.primaryText(),
            )
            AppText(
                text = current.description,
                style = MaterialTheme.typography.bodySmall,
                color = AppContentColors.secondaryText(),
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
            ) {
                AppTextButton(
                    onClick = {
                        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onExploreGem(current)
                    },
                ) {
                    AppText(stringResource(R.string.settings_search_hidden_gems_explore))
                }
            }
        }
    }
}
