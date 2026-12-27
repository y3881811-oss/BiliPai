package com.android.purebilibili.feature.settings

import com.android.purebilibili.core.ui.AppContentColors

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.runtime.remember
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
import androidx.compose.runtime.remember
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.runtime.remember
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.runtime.remember
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.runtime.remember
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.runtime.remember
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.runtime.remember
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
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
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val mappedOptions = remember(options) {
        options.map { option ->
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val mappedOptions = remember(options) {
        options.map { option ->
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val mappedOptions = remember(options) {
        options.map { option ->
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val mappedOptions = remember(options) {
        options.map { option ->
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val mappedOptions = remember(options) {
        options.map { option ->
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            AppChoiceOption(
                value = option.value,
                label = option.label,
                description = option.description,
            )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        },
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
        }
    }
    AppSingleChoicePreference(
        title = title.substringBefore("："),
        selectedValue = selectedValue,
        options = mappedOptions,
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
