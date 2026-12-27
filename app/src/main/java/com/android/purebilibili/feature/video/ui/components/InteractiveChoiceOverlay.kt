package com.android.purebilibili.feature.video.ui.components

import com.android.purebilibili.core.ui.AppContentColors

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import com.android.purebilibili.core.ui.components.AppButton
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.ui.components.AppTextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.android.purebilibili.feature.video.interaction.InteractiveChoicePanelUiState
import com.android.purebilibili.core.ui.AppShapes
import com.android.purebilibili.core.ui.ContainerLevel
import androidx.compose.ui.res.stringResource
import com.android.purebilibili.R

<<<<<<< HEAD
<<<<<<< HEAD
=======
@OptIn(ExperimentalLayoutApi::class)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
@OptIn(ExperimentalLayoutApi::class)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
@Composable
fun InteractiveChoiceOverlay(
    state: InteractiveChoicePanelUiState,
    onSelectChoice: (edgeId: Long, cid: Long) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (!state.visible || state.choices.isEmpty()) return

    val isCoordinateMode = state.questionType == 2 &&
        state.sourceVideoWidth > 0 &&
        state.sourceVideoHeight > 0 &&
        state.choices.any { it.x != null && it.y != null }

    Box(
        modifier = modifier
            .fillMaxSize()
<<<<<<< HEAD
<<<<<<< HEAD
            .background(Color.Black.copy(alpha = 0.28f))
=======
            .then(if (isCoordinateMode) Modifier.background(Color.Black.copy(alpha = 0.24f)) else Modifier)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            .then(if (isCoordinateMode) Modifier.background(Color.Black.copy(alpha = 0.24f)) else Modifier)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            .padding(horizontal = 16.dp, vertical = 20.dp),
        contentAlignment = if (isCoordinateMode) Alignment.Center else Alignment.BottomCenter
    ) {
        if (isCoordinateMode) {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                CoordinateModeHeader(
                    title = state.title,
                    remainingMs = state.remainingMs,
                    onDismiss = onDismiss,
                    modifier = Modifier.align(Alignment.TopEnd)
                )

                state.choices.forEach { choice ->
                    val x = choice.x ?: return@forEach
                    val y = choice.y ?: return@forEach
                    val ratioX = (x.toFloat() / state.sourceVideoWidth.toFloat()).coerceIn(0f, 1f)
                    val ratioY = (y.toFloat() / state.sourceVideoHeight.toFloat()).coerceIn(0f, 1f)
                    val textAlign = when (choice.textAlign) {
                        1 -> TextAlign.Left
                        3 -> TextAlign.Right
                        else -> TextAlign.Center
                    }
                    AppButton(
                        onClick = { onSelectChoice(choice.edgeId, choice.cid) },
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .offset(
                                x = (maxWidth * ratioX) - 84.dp,
                                y = (maxHeight * ratioY) - 22.dp
                            )
                            .width(168.dp),
                        colors = ButtonDefaults.buttonColors(
<<<<<<< HEAD
<<<<<<< HEAD
                            containerColor = MaterialTheme.colorScheme.secondaryContainer,
=======
                            containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.88f),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                            containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.88f),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    ) {
                        val label = if (choice.isDefault) stringResource(R.string.w10v_choice_default_fmt, choice.text) else choice.text
                        AppText(text = label, textAlign = textAlign)
                    }
                }
            }
        } else {
<<<<<<< HEAD
<<<<<<< HEAD
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.97f),
                            shape = AppShapes.container(ContainerLevel.Card)
                        )
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AppText(
                            text = state.title,
                            modifier = Modifier.weight(1f),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = AppContentColors.primaryText(),
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        val countdown = state.remainingMs
                        if (countdown != null) {
                            AppText(
                                text = "${(countdown / 1000L).coerceAtLeast(0L)}s",
                                style = MaterialTheme.typography.bodySmall,
                                color = AppContentColors.error()
                            )
                        }
                        AppTextButton(
                            onClick = onDismiss,
                            modifier = Modifier.size(width = 56.dp, height = 32.dp)
                        ) {
                            AppText(stringResource(R.string.w10v_close))
                        }
                    }

=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            // 对齐 PiliPlus 底部居中轻量包裹按钮布局，不遮挡整屏画面。
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 56.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier
                        .background(
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.86f),
                            shape = AppShapes.container(ContainerLevel.Card)
                        )
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AppText(
                        text = state.title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = AppContentColors.primaryText(),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    val countdown = state.remainingMs
                    if (countdown != null) {
                        AppText(
                            text = "${(countdown / 1000L).coerceAtLeast(0L)}s",
                            style = MaterialTheme.typography.bodySmall,
                            color = AppContentColors.error()
                        )
                    }
                    AppTextButton(
                        onClick = onDismiss,
                        modifier = Modifier.size(width = 48.dp, height = 28.dp),
                        contentPadding = PaddingValues(horizontal = 4.dp, vertical = 0.dp)
                    ) {
                        AppText(
                            text = stringResource(R.string.w10v_close),
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                }

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    state.choices.forEach { choice ->
                        val label = if (choice.isDefault) stringResource(R.string.w10v_choice_default_fmt, choice.text) else choice.text
                        AppButton(
                            onClick = { onSelectChoice(choice.edgeId, choice.cid) },
<<<<<<< HEAD
<<<<<<< HEAD
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.secondaryContainer,
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.86f),
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        ) {
                            AppText(text = label)
                        }
                    }
<<<<<<< HEAD
<<<<<<< HEAD

=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                }
            }
        }
    }
}

@Composable
private fun CoordinateModeHeader(
    title: String,
    remainingMs: Long?,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .background(
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
                shape = AppShapes.container(ContainerLevel.Card)
            )
            .padding(horizontal = 10.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AppText(
            text = title,
            style = MaterialTheme.typography.bodyMedium,
            color = AppContentColors.primaryText()
        )
        if (remainingMs != null) {
            AppText(
                text = "${(remainingMs / 1000L).coerceAtLeast(0L)}s",
                style = MaterialTheme.typography.bodySmall,
                color = AppContentColors.error()
            )
        }
        AppTextButton(
            onClick = onDismiss,
            modifier = Modifier.size(width = 56.dp, height = 28.dp)
        ) {
            AppText(
                text = stringResource(R.string.w10v_close),
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}
