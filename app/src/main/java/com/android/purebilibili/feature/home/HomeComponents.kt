// 文件路径: feature/home/HomeComponents.kt
// 此文件包含对话框和错误状态展示
// UserState 定义在 HomeViewModel.kt 中
package com.android.purebilibili.feature.home

import com.android.purebilibili.R
import com.android.purebilibili.core.util.LocalWindowSizeClass
import com.android.purebilibili.core.ui.AppContentColors
import com.android.purebilibili.core.ui.resolveFilledButtonContainerColor
import com.android.purebilibili.core.ui.resolveFilledButtonContentColor
import com.android.purebilibili.core.ui.components.AppText

import com.android.purebilibili.core.ui.AppSpacingTokens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.android.purebilibili.core.ui.AppSurfaceTokens
import com.android.purebilibili.core.ui.AppAlertDialog
import com.android.purebilibili.core.ui.components.AppButton
import com.android.purebilibili.core.ui.components.AppSegmentOption
import com.android.purebilibili.core.ui.components.AppThemeAdaptiveTabRow
import com.android.purebilibili.core.ui.components.AppTextButton

// ==========================================
// 对话框组件
// ==========================================

/**
 * 欢迎对话框
 */
@Composable
fun WelcomeDialog(githubUrl: String, onConfirm: () -> Unit) {
    val uriHandler = LocalUriHandler.current
    AppAlertDialog(
        onDismissRequest = { },
        title = { AppText(stringResource(R.string.w8h_welcome_title)) },
        text = {
            Column {
                AppText(stringResource(R.string.w8h_welcome_body))
                AppTextButton(
                    onClick = { uriHandler.openUri(githubUrl) },
                    colors = com.android.purebilibili.core.ui.components.AppTextButtonDefaults.primaryColors(),
                ) {
                    AppText(stringResource(R.string.w8h_opensource_url, githubUrl), fontSize = MaterialTheme.typography.labelSmall.fontSize)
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
            AppButton(onClick = onConfirm, colors = ButtonDefaults.buttonColors(containerColor = resolveFilledButtonContainerColor(MaterialTheme.colorScheme),
contentColor = resolveFilledButtonContentColor(MaterialTheme.colorScheme))) {
=======
            com.android.purebilibili.core.ui.AppDialogAction(onClick = onConfirm) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            com.android.purebilibili.core.ui.AppDialogAction(onClick = onConfirm) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            com.android.purebilibili.core.ui.AppDialogAction(onClick = onConfirm) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            com.android.purebilibili.core.ui.AppDialogAction(onClick = onConfirm) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            com.android.purebilibili.core.ui.AppDialogAction(onClick = onConfirm) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            com.android.purebilibili.core.ui.AppDialogAction(onClick = onConfirm) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                AppText(stringResource(R.string.w8h_enter_app))
            }
        },
        containerColor = AppSurfaceTokens.cardContainer()
    )
}

/**
 * 错误状态展示
 */
@Composable
fun ErrorState(message: String, onRetry: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            AppText(text = message, color = AppContentColors.error())
            Spacer(modifier = Modifier.height(AppSpacingTokens.Large))
            AppButton(
                onClick = onRetry,
                colors = ButtonDefaults.buttonColors(containerColor = resolveFilledButtonContainerColor(MaterialTheme.colorScheme),
contentColor = resolveFilledButtonContentColor(MaterialTheme.colorScheme))
            ) {
                AppText(stringResource(R.string.w8h_retry))
            }
        }
    }
}

// ==========================================
// 直播子分类组件
// ==========================================

/**
 *  直播子分类行（关注/热门切换）
 */
@Composable
fun LiveSubCategoryRow(
    selectedSubCategory: LiveSubCategory,
    onSubCategorySelected: (LiveSubCategory) -> Unit
) {
    val options = LiveSubCategory.entries.map { subCategory ->
        AppSegmentOption(
            value = subCategory,
            label = stringResource(resolveLiveSubCategoryLabelRes(subCategory)),
        )
    }
    AppThemeAdaptiveTabRow(
        // Glass indicator fills the measured slot; native geometry keeps its defaults.
        liquidGlassAdaptIndicatorToLabel = !com.android.purebilibili.core.ui.LocalAppThemeConfig.current.liquidGlassEnabled,
        role = com.android.purebilibili.core.ui.components.AppTabRowRole.SECONDARY,
        // Standalone rails center on wide devices in both materials; compact windows keep their anchor.
        centerContent = LocalWindowSizeClass.current.let { it.isTabletDevice && it.isTablet },
        options = options,
        selectedValue = selectedSubCategory,
        onSelectionChange = onSubCategorySelected,
        dragSelectionEnabled = options.size > 1,
        tapPressRefractionEnabled = true,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = AppSpacingTokens.Small),
    )
}
