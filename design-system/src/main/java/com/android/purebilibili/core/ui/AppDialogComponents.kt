package com.android.purebilibili.core.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.window.DialogProperties

/** Style-neutral dialog entry point backed by the existing adaptive dialog renderer. */
@Composable
fun AppAlertDialog(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    icon: @Composable (() -> Unit)? = null,
    title: @Composable (() -> Unit)? = null,
    text: @Composable (() -> Unit)? = null,
    confirmButton: @Composable (() -> Unit)? = null,
    dismissButton: @Composable (() -> Unit)? = null,
    shape: Shape? = null,
    containerColor: Color? = null,
    tonalElevation: Dp? = null,
    properties: DialogProperties = DialogProperties(),
    contentLayout: AppContentDialogLayoutPolicy = resolveAppCompactContentDialogLayoutPolicy(),
) = AdaptiveAlertDialog(
    onDismissRequest = onDismissRequest,
    modifier = modifier,
    icon = icon,
    title = title,
    text = text,
    confirmButton = confirmButton,
    dismissButton = dismissButton,
    shape = shape,
    containerColor = containerColor,
    tonalElevation = tonalElevation,
    properties = properties,
    contentLayout = contentLayout,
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
/** Semantic visual tone for [AppDialogAction]. */
enum class AppDialogActionTone {
    DEFAULT,
    DESTRUCTIVE,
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
/** Style-neutral action slot for [AppAlertDialog]. */
@Composable
fun AppDialogAction(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    content: @Composable () -> Unit,
) = AdaptiveDialogAction(onClick = onClick, modifier = modifier, content = content)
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
    enabled: Boolean = true,
    tone: AppDialogActionTone = AppDialogActionTone.DEFAULT,
    content: @Composable () -> Unit,
) = AdaptiveDialogAction(
    onClick = onClick,
    modifier = modifier,
    enabled = enabled,
    tone = tone,
    content = content,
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
