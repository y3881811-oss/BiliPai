package com.android.purebilibili.feature.settings

import com.android.purebilibili.core.theme.LocalAppUiStyle
import com.android.purebilibili.core.theme.AppUiStyle
import com.android.purebilibili.core.ui.AppContentColors
import com.android.purebilibili.core.ui.components.AppIcon
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.ui.components.AppHorizontalDivider

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.launch
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Lightbulb
import com.android.purebilibili.core.ui.components.AppPreferenceGroup
import com.android.purebilibili.core.ui.components.AppSwitchPreference
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.annotation.DrawableRes
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.purebilibili.R
import com.android.purebilibili.core.ui.AppSpacingTokens
import com.android.purebilibili.core.ui.AppShapes
import com.android.purebilibili.core.ui.AppSurfaceTokens
import com.android.purebilibili.core.ui.ContainerLevel
import com.android.purebilibili.core.ui.resolveBottomSafeAreaPadding
import com.android.purebilibili.core.ui.animation.EntranceGroup
import com.android.purebilibili.core.ui.animation.entrance
import com.android.purebilibili.core.ui.components.rememberAdaptivePreferenceIconContentColor
import com.android.purebilibili.core.ui.components.rememberAdaptivePreferenceIconContainerColor
import com.android.purebilibili.core.ui.components.rememberAdaptiveSemanticIconTint
import com.android.purebilibili.core.ui.components.AppPreferenceSectionTitle
import com.android.purebilibili.core.plugin.BuiltinPluginIds
import com.android.purebilibili.core.ui.components.AppTextButton
import com.android.purebilibili.feature.settings.ui.SettingsPageScaffold
import com.android.purebilibili.navigation3.BiliPaiNavKey

private data class TipEntry(
    @DrawableRes val iconResId: Int,
    val iconTint: Color,
    @androidx.annotation.StringRes val titleResId: Int,
    @androidx.annotation.StringRes val contentResId: Int,
    @androidx.annotation.StringRes val actionLabelResId: Int? = null,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val containerTarget: BiliPaiNavKey? = null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val containerTarget: BiliPaiNavKey? = null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val containerTarget: BiliPaiNavKey? = null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val containerTarget: BiliPaiNavKey? = null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val containerTarget: BiliPaiNavKey? = null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val containerTarget: BiliPaiNavKey? = null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val onAction: (() -> Unit)? = null,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun TipsSettingsScreen(
    onBack: () -> Unit,
    onNavigate: (BiliPaiNavKey) -> Unit = {},
) {
    val screenTitle = stringResource(R.string.tips_title)
    val backLabel = stringResource(R.string.common_back)
    val contentBottomPadding = resolveBottomSafeAreaPadding(
        navigationBarsBottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding(),
        extraBottomPadding = 32.dp
    )

    val glyphs = currentSettingsIconGlyphs()
    val context = androidx.compose.ui.platform.LocalContext.current
    val scope = rememberCoroutineScope()
    val recipeGuidesEnabled by remember(context) {
        com.android.purebilibili.core.store.SettingsManager.getSettingsRecipeGuidesEnabled(context)
    }.collectAsStateWithLifecycle(initialValue = true)
    val rememberedSecondaryTextColor = AppContentColors.secondaryText()
    val basicTips = remember(rememberedSecondaryTextColor, glyphs, onNavigate) {
        listOf(
            TipEntry(
                iconResId = glyphs.selectResource(R.drawable.ph_pencil_line_24, R.drawable.ms_draw_fill_24),
                iconTint = rememberedSecondaryTextColor,
                titleResId = R.string.tips_01_title,
                contentResId = R.string.tips_01_content,
                actionLabelResId = R.string.tips_action_fullscreen_gestures,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                onAction = {
                    SettingsSearchFocusController.submit(
                        SettingsSearchTarget.PLAYBACK,
                        SettingsSearchFocusIds.PLAYBACK_FULLSCREEN,
                    )
                    onNavigate(BiliPaiNavKey.PlaybackSettings)
                },
            ),
            TipEntry(
                iconResId = glyphs.selectResource(R.drawable.ph_caret_up_24, R.drawable.ms_keyboard_arrow_up_24),
                iconTint = rememberedSecondaryTextColor,
                titleResId = R.string.tips_02_title,
                contentResId = R.string.tips_02_content,
            ),
            TipEntry(
                iconResId = glyphs.selectResource(R.drawable.ph_vibrate_24, R.drawable.ms_touch_app_fill_24),
                iconTint = rememberedSecondaryTextColor,
                titleResId = R.string.tips_03_title,
                contentResId = R.string.tips_03_content,
            ),
            TipEntry(
                iconResId = glyphs.selectResource(R.drawable.ph_file_magnifying_glass_24, R.drawable.ms_find_in_page_24),
                iconTint = rememberedSecondaryTextColor,
                titleResId = R.string.tips_04_title,
                contentResId = R.string.tips_04_content,
                actionLabelResId = R.string.tips_action_try_search,
                onAction = { onNavigate(BiliPaiNavKey.Search()) },
            )
        )
    }

    val hiddenTips = remember(rememberedSecondaryTextColor, glyphs, onNavigate) {
        listOf(
            TipEntry(
                iconResId = glyphs.selectResource(R.drawable.ph_skip_forward_24, R.drawable.ms_skip_next_fill_24),
                iconTint = rememberedSecondaryTextColor,
                titleResId = R.string.tips_05_title,
                contentResId = R.string.tips_05_content,
                actionLabelResId = R.string.tips_action_playback_settings,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                onAction = {
                    SettingsSearchFocusController.submit(
                        SettingsSearchTarget.PLAYBACK,
                        SettingsSearchFocusIds.PLAYBACK_INTERACTION,
                    )
                    onNavigate(BiliPaiNavKey.PlaybackSettings)
                },
            ),
            TipEntry(
                iconResId = glyphs.selectResource(R.drawable.ph_camera_rotate_24, R.drawable.ms_cameraswitch_fill_24),
                iconTint = rememberedSecondaryTextColor,
                titleResId = R.string.tips_06_title,
                contentResId = R.string.tips_06_content,
                actionLabelResId = R.string.tips_action_fullscreen_gestures,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                onAction = {
                    SettingsSearchFocusController.submit(
                        SettingsSearchTarget.PLAYBACK,
                        SettingsSearchFocusIds.PLAYBACK_FULLSCREEN,
                    )
                    onNavigate(BiliPaiNavKey.PlaybackSettings)
                },
            ),
            TipEntry(
                iconResId = glyphs.selectResource(R.drawable.ph_picture_in_picture_24, R.drawable.ms_picture_in_picture_fill_24),
                iconTint = rememberedSecondaryTextColor,
                titleResId = R.string.tips_07_title,
                contentResId = R.string.tips_07_content,
                actionLabelResId = R.string.tips_action_mini_background,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                onAction = {
                    SettingsSearchFocusController.submit(
                        SettingsSearchTarget.PLAYBACK,
                        SettingsSearchFocusIds.PLAYBACK_MINI_PLAYER,
                        "playback.mini_player_mode",
                    )
                    onNavigate(BiliPaiNavKey.PlaybackSettings)
                },
            ),
            TipEntry(
                iconResId = glyphs.selectResource(R.drawable.ph_thumbs_up_24, R.drawable.ms_thumb_up_fill_24),
                iconTint = rememberedSecondaryTextColor,
                titleResId = R.string.tips_08_title,
                contentResId = R.string.tips_08_content,
                actionLabelResId = R.string.tips_action_gesture_toggles,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                containerTarget = BiliPaiNavKey.PlaybackSettings,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                onAction = {
                    SettingsSearchFocusController.submit(
                        SettingsSearchTarget.PLAYBACK,
                        SettingsSearchFocusIds.PLAYBACK_INTERACTION,
                    )
                    onNavigate(BiliPaiNavKey.PlaybackSettings)
                },
            ),
            TipEntry(
                iconResId = glyphs.selectResource(R.drawable.ph_caret_up_24, R.drawable.ms_keyboard_arrow_up_24),
                iconTint = rememberedSecondaryTextColor,
                titleResId = R.string.tips_13_title,
                contentResId = R.string.tips_13_content,
            ),
            TipEntry(
                iconResId = glyphs.selectResource(R.drawable.ph_vibrate_24, R.drawable.ms_touch_app_fill_24),
                iconTint = rememberedSecondaryTextColor,
                titleResId = R.string.tips_14_title,
                contentResId = R.string.tips_14_content,
            ),
        )
    }

    val advancedTips = remember(rememberedSecondaryTextColor, glyphs, onNavigate) {
        listOf(
            TipEntry(
                iconResId = R.drawable.ms_flare_24,
                iconTint = rememberedSecondaryTextColor,
                titleResId = R.string.tips_09_title,
                contentResId = R.string.tips_09_content,
                actionLabelResId = R.string.tips_action_sponsor_block,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                containerTarget = BiliPaiNavKey.BuiltinPluginSettings(BuiltinPluginIds.SPONSOR_BLOCK),
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                containerTarget = BiliPaiNavKey.BuiltinPluginSettings(BuiltinPluginIds.SPONSOR_BLOCK),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                containerTarget = BiliPaiNavKey.BuiltinPluginSettings(BuiltinPluginIds.SPONSOR_BLOCK),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                containerTarget = BiliPaiNavKey.BuiltinPluginSettings(BuiltinPluginIds.SPONSOR_BLOCK),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                containerTarget = BiliPaiNavKey.BuiltinPluginSettings(BuiltinPluginIds.SPONSOR_BLOCK),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                containerTarget = BiliPaiNavKey.BuiltinPluginSettings(BuiltinPluginIds.SPONSOR_BLOCK),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                onAction = {
                    onNavigate(BiliPaiNavKey.BuiltinPluginSettings(BuiltinPluginIds.SPONSOR_BLOCK))
                },
            ),
            TipEntry(
                iconResId = glyphs.selectResource(R.drawable.ph_tag_simple_24, R.drawable.ms_label_fill_24),
                iconTint = rememberedSecondaryTextColor,
                titleResId = R.string.tips_10_title,
                contentResId = R.string.tips_10_content,
            ),
            TipEntry(
                iconResId = glyphs.selectResource(R.drawable.ph_gift_24, R.drawable.ms_card_giftcard_fill_24),
                iconTint = rememberedSecondaryTextColor,
                titleResId = R.string.tips_11_title,
                contentResId = R.string.tips_11_content,
            ),
            TipEntry(
                iconResId = glyphs.selectResource(R.drawable.ph_link_24, R.drawable.ms_link_24),
                iconTint = rememberedSecondaryTextColor,
                titleResId = R.string.tips_12_title,
                contentResId = R.string.tips_12_content,
                actionLabelResId = R.string.tips_action_permissions_links,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                containerTarget = BiliPaiNavKey.PermissionSettings,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                containerTarget = BiliPaiNavKey.PermissionSettings,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                containerTarget = BiliPaiNavKey.PermissionSettings,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                containerTarget = BiliPaiNavKey.PermissionSettings,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                containerTarget = BiliPaiNavKey.PermissionSettings,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                containerTarget = BiliPaiNavKey.PermissionSettings,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                onAction = { onNavigate(BiliPaiNavKey.PermissionSettings) },
            )
        )
    }

    EntranceGroup {
        SettingsPageScaffold(
            title = screenTitle,
            onBack = onBack,
            backContentDescription = backLabel,
            bottomContentPadding = contentBottomPadding,
            lazyListContent = {
            item(key = "recipe_guides_toggle") {
                Column(modifier = Modifier.entrance()) {
                    AppPreferenceSectionTitle(stringResource(R.string.tips_section_guides))
                    AppPreferenceGroup {
                        AppSwitchPreference(
                            icon = Icons.Outlined.Lightbulb,
                            title = stringResource(R.string.tips_recipe_guides_title),
                            subtitle = stringResource(R.string.tips_recipe_guides_summary),
                            checked = recipeGuidesEnabled,
                            onCheckedChange = { enabled ->
                                scope.launch {
                                    com.android.purebilibili.core.store.SettingsManager
                                        .setSettingsRecipeGuidesEnabled(context, enabled)
                                }
                            },
                        )
                    }
                }
            }
            item {
                Box(modifier = Modifier.entrance()) {
                    AppPreferenceSectionTitle(stringResource(R.string.tips_section_basics))
                }
            }
            item {
                Box(modifier = Modifier.entrance()) {
                    TipSection(items = basicTips)
                }
            }

            item {
                Box(modifier = Modifier.entrance()) {
                    AppPreferenceSectionTitle(stringResource(R.string.tips_section_hidden))
                }
            }
            item {
                Box(modifier = Modifier.entrance()) {
                    TipSection(items = hiddenTips)
                }
            }

            item {
                Box(modifier = Modifier.entrance()) {
                    AppPreferenceSectionTitle(stringResource(R.string.tips_section_advanced))
                }
            }
            item {
                Box(modifier = Modifier.entrance()) {
                    TipSection(items = advancedTips)
                }
            }
        },
        )
    }
}

@Composable
private fun TipSection(items: List<TipEntry>) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(AppShapes.container(ContainerLevel.Field))
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            .background(AppSurfaceTokens.cardContainer())
    ) {
        items.forEachIndexed { index, tip ->
            TipItem(
                iconResId = tip.iconResId,
                iconTint = tip.iconTint,
                titleResId = tip.titleResId,
                contentResId = tip.contentResId,
                actionLabelResId = tip.actionLabelResId,
                onAction = tip.onAction,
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
            .background(com.android.purebilibili.core.ui.components.adaptivePreferenceGroupContainerColor())
    ) {
        items.forEachIndexed { index, tip ->
            SettingsNavigationContainerOrigin(
                target = tip.containerTarget,
                first = index == 0,
                last = index == items.lastIndex,
                onClick = { tip.onAction?.invoke() },
            ) { contentModifier, open ->
                TipItem(
                    iconResId = tip.iconResId,
                    iconTint = tip.iconTint,
                    titleResId = tip.titleResId,
                    contentResId = tip.contentResId,
                    actionLabelResId = tip.actionLabelResId,
                    onAction = if (tip.onAction != null) open else null,
                    contentModifier = contentModifier,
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
            if (index != items.lastIndex) {
                TipDivider()
            }
        }
    }
}

@Composable
private fun TipItem(
    @DrawableRes iconResId: Int,
    iconTint: Color,
    @androidx.annotation.StringRes titleResId: Int,
    @androidx.annotation.StringRes contentResId: Int,
    @androidx.annotation.StringRes actionLabelResId: Int? = null,
    onAction: (() -> Unit)? = null,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    contentModifier: Modifier = Modifier,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    contentModifier: Modifier = Modifier,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    contentModifier: Modifier = Modifier,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    contentModifier: Modifier = Modifier,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    contentModifier: Modifier = Modifier,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    contentModifier: Modifier = Modifier,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
) {
    val title = stringResource(titleResId)
    val content = stringResource(contentResId)
    val actionLabel = actionLabelResId?.let { stringResource(it) }
    val icon = rememberSettingsVector(iconResId)
    val effectiveIconTint = rememberAdaptivePreferenceIconContainerColor(iconTint)
    val iconContentColor = rememberAdaptivePreferenceIconContentColor(effectiveIconTint)
    Row(
        modifier = Modifier
            .fillMaxWidth()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            .then(contentModifier)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            .then(contentModifier)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            .then(contentModifier)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            .then(contentModifier)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            .then(contentModifier)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            .then(contentModifier)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            .padding(16.dp),
        verticalAlignment = Alignment.Top
    ) {
        if (LocalAppUiStyle.current == AppUiStyle.MIUIX || com.android.purebilibili.core.ui.components.useColorfulPreferenceIcons()) {
            SettingsFunctionIcon(
                title = title,
                imageVector = icon,
            )
        } else Box(
            modifier = Modifier
                .size(36.dp)
                .clip(AppShapes.container(ContainerLevel.Field))
                .background(effectiveIconTint),
            contentAlignment = Alignment.Center,
        ) {
            AppIcon(
                imageVector = icon,
                contentDescription = null,
                tint = iconContentColor,
                modifier = Modifier.size(20.dp),
            )
        }
        Spacer(modifier = Modifier.width(AppSpacingTokens.Medium))
        Column {
            AppText(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = AppContentColors.primaryText()
            )
            Spacer(modifier = Modifier.height(AppSpacingTokens.ExtraSmall))
            AppText(
                text = content,
                style = MaterialTheme.typography.bodyMedium,
                color = AppContentColors.secondaryText()
            )
            if (actionLabel != null && onAction != null) {
                Spacer(modifier = Modifier.height(AppSpacingTokens.ExtraSmall))
                AppTextButton(
                    onClick = onAction,
                    contentPadding = PaddingValues(horizontal = 0.dp, vertical = 4.dp),
                ) {
                    AppText(
                        text = "$actionLabel →",
                        style = MaterialTheme.typography.labelLarge,
                        color = AppContentColors.accent(),
                    )
                }
            }
        }
    }
}

@Composable
private fun TipDivider() {
    AppHorizontalDivider(
        modifier = Modifier.padding(start = 48.dp),
        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.2f),
        thickness = 0.5.dp
    )
}
