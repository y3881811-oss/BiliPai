package com.android.purebilibili.feature.settings

import com.android.purebilibili.core.ui.AppContentColors

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.runtime.remember
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
import androidx.compose.runtime.remember
>>>>>>> a6fabf8509623dae3eb2d5407bb831f4ceac55f0
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.android.purebilibili.core.ui.components.AppChoiceOption
import com.android.purebilibili.core.ui.components.AppSegmentOption
import com.android.purebilibili.core.ui.components.AppSingleChoicePreference

@Composable
internal fun <T> SettingsSingleChoicePreference(
    title: String,
    options: List<AppSegmentOption<T>>,
    selectedValue: T?,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    enabled: Boolean = true,
    icon: ImageVector? = null,
    iconTint: Color = AppContentColors.accent(),
    leadingContent: (@Composable () -> Unit)? = null,
    /** 可选的每项前导视觉，例如色彩风格的三色小样；各材质菜单共用前导内容槽。 */
    optionLeading: (@Composable (T) -> Unit)? = null,
    onSelectionChange: (T) -> Unit,
) {
<<<<<<< HEAD
<<<<<<< HEAD
    AppSingleChoicePreference(
        title = title.substringBefore("："),
        selectedValue = selectedValue,
        options = options.map { option ->
=======
    val mappedOptions = remember(options) {
        options.map { option ->
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    val mappedOptions = remember(options) {
        options.map { option ->
>>>>>>> a6fabf8509623dae3eb2d5407bb831f4ceac55f0
            AppChoiceOption(
                value = option.value,
                label = option.label,
                description = option.description,
            )
<<<<<<< HEAD
<<<<<<< HEAD
        },
=======
=======
>>>>>>> a6fabf8509623dae3eb2d5407bb831f4ceac55f0
        }
    }
    AppSingleChoicePreference(
        title = title.substringBefore("："),
        selectedValue = selectedValue,
        options = mappedOptions,
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
>>>>>>> a6fabf8509623dae3eb2d5407bb831f4ceac55f0
        onValueChange = onSelectionChange,
        modifier = modifier,
        icon = icon,
        subtitle = subtitle,
        enabled = enabled,
        iconTint = iconTint,
        leadingContent = leadingContent,
        optionLeading = optionLeading,
    )
}
