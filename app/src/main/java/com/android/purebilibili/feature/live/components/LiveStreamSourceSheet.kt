package com.android.purebilibili.feature.live.components

import com.android.purebilibili.app.rememberStatusBarLazyListState

import com.android.purebilibili.core.ui.AppContentColors

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import com.android.purebilibili.core.ui.components.AppLazyColumn as LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.SettingsInputComponent
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.android.purebilibili.core.ui.AppModalBottomSheet
import com.android.purebilibili.core.ui.AppShapes
import com.android.purebilibili.core.ui.AppSpacingTokens
import com.android.purebilibili.core.ui.AppSurfaceTokens
import com.android.purebilibili.core.ui.ContainerLevel
import com.android.purebilibili.core.ui.components.AppButton
import com.android.purebilibili.core.ui.components.AppTextButton
import com.android.purebilibili.core.ui.components.AppIcon
import com.android.purebilibili.core.ui.components.AppSingleChoiceRow
import com.android.purebilibili.core.ui.components.AppSurface
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.feature.live.LiveCdnHealthStore
import com.android.purebilibili.feature.live.LiveHostProbeResult
import com.android.purebilibili.feature.live.LivePlaybackCandidate
import com.android.purebilibili.feature.live.extractLiveHost
import com.android.purebilibili.feature.live.resolveFastestProbedLiveTarget
import com.android.purebilibili.R
import androidx.compose.ui.res.stringResource
import com.android.purebilibili.core.util.localizedString

/**
 * 手动线路选择弹层
 *
 * 列出直播流的全部候选（协议/格式/编码）与各候选内的 CDN 线路，
 * 点击即切换；当前播放的候选与线路高亮。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun LiveStreamSourceSheet(
    candidates: List<LivePlaybackCandidate>,
    activeCandidateIndex: Int,
    activeUrlIndex: Int,
    probeResults: Map<String, LiveHostProbeResult> = emptyMap(),
    isProbing: Boolean = false,
    onProbeSources: (() -> Unit)? = null,
    onApplyFastest: (() -> Unit)? = null,
    onSelect: (candidateIndex: Int, urlIndex: Int) -> Unit,
    onDismiss: () -> Unit
) {
    val active = candidates.getOrNull(activeCandidateIndex)
    val expanded = remember(candidates) {
        mutableStateMapOf<String, Boolean>().apply {
            active?.let {
                put(it.protocolName, true)
                put("${it.protocolName}/${it.formatName}", true)
                put("${it.protocolName}/${it.formatName}/${it.codecName}/${it.currentQuality}", true)
            }
        }
    }
    val groups = remember(candidates) { candidates.withIndex().groupBy { it.value.protocolName } }
    val configuration = androidx.compose.ui.platform.LocalConfiguration.current
    val panelFraction = if (configuration.orientation == android.content.res.Configuration.ORIENTATION_LANDSCAPE) 1f else 0.7f
    val listHeight = (configuration.screenHeightDp * panelFraction - 100f).coerceAtLeast(48f).dp
    AppModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = AppSpacingTokens.ExtraLarge,
                    vertical = AppSpacingTokens.Small,
                ),
            verticalArrangement = Arrangement.spacedBy(AppSpacingTokens.Large)
        ) {
            AppText(
                text = stringResource(R.string.w12_live_stream_sources_title),
                color = AppContentColors.primaryText(),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            if (candidates.isNotEmpty() && onProbeSources != null) {
                val fastestTarget = resolveFastestProbedLiveTarget(
                    candidates = candidates,
                    activeCandidateIndex = activeCandidateIndex,
                    probes = probeResults,
                )
                val isAlreadyFastest = fastestTarget != null &&
                    fastestTarget.candidateIndex == activeCandidateIndex &&
                    fastestTarget.urlIndex == activeUrlIndex
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    AppButton(
                        onClick = onProbeSources,
                        enabled = !isProbing,
                    ) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        AppText(if (isProbing) "测速中..." else "线路测速")
=======
                        AppText(if (isProbing) stringResource(R.string.live_probing) else stringResource(R.string.live_probe))
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                        AppText(if (isProbing) stringResource(R.string.live_probing) else stringResource(R.string.live_probe))
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                        AppText(if (isProbing) stringResource(R.string.live_probing) else stringResource(R.string.live_probe))
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        AppText(if (isProbing) stringResource(R.string.live_probing) else stringResource(R.string.live_probe))
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        AppText(if (isProbing) stringResource(R.string.live_probing) else stringResource(R.string.live_probe))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        AppText(if (isProbing) stringResource(R.string.live_probing) else stringResource(R.string.live_probe))
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    }
                    if (!isProbing && fastestTarget != null && onApplyFastest != null) {
                        if (isAlreadyFastest) {
                            AppText(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                                text = "当前已是最快 (${fastestTarget.latencyMs}ms)",
=======
                                text = stringResource(R.string.live_fastest, fastestTarget.latencyMs),
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                                text = stringResource(R.string.live_fastest, fastestTarget.latencyMs),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                                text = stringResource(R.string.live_fastest, fastestTarget.latencyMs),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                                text = stringResource(R.string.live_fastest, fastestTarget.latencyMs),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                                text = stringResource(R.string.live_fastest, fastestTarget.latencyMs),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                                text = stringResource(R.string.live_fastest, fastestTarget.latencyMs),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                                color = AppContentColors.secondaryText(),
                                style = MaterialTheme.typography.labelSmall,
                            )
                        } else {
                            AppTextButton(onClick = onApplyFastest) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                                AppText("切到最快 (${fastestTarget.latencyMs}ms)")
=======
                                AppText(stringResource(R.string.live_switch_fastest, fastestTarget.latencyMs))
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                                AppText(stringResource(R.string.live_switch_fastest, fastestTarget.latencyMs))
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                                AppText(stringResource(R.string.live_switch_fastest, fastestTarget.latencyMs))
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                                AppText(stringResource(R.string.live_switch_fastest, fastestTarget.latencyMs))
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                                AppText(stringResource(R.string.live_switch_fastest, fastestTarget.latencyMs))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                                AppText(stringResource(R.string.live_switch_fastest, fastestTarget.latencyMs))
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            }
                        }
                    } else if (!isProbing && probeResults.isNotEmpty() && fastestTarget == null) {
                        AppText(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            text = "暂未探测到可用线路",
=======
                            text = stringResource(R.string.live_no_route),
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                            text = stringResource(R.string.live_no_route),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                            text = stringResource(R.string.live_no_route),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                            text = stringResource(R.string.live_no_route),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                            text = stringResource(R.string.live_no_route),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                            text = stringResource(R.string.live_no_route),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            color = AppContentColors.secondaryText(),
                            style = MaterialTheme.typography.labelSmall,
                        )
                    }
                }
            }
            if (candidates.isEmpty()) {
                AppText(
                    text = stringResource(R.string.w12_live_no_stream_sources),
                    color = AppContentColors.secondaryText(),
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(vertical = AppSpacingTokens.Large)
                )
            } else {
                LazyColumn(
                    state = rememberStatusBarLazyListState(overlay = true),
                    verticalArrangement = Arrangement.spacedBy(AppSpacingTokens.Small),
                    modifier = Modifier.heightIn(max = listHeight)
                ) {
                    items(groups.entries.toList(), key = { it.key }) { protocol ->
                        Column(Modifier.fillMaxWidth()) {
                            AppTextButton(onClick = { expanded[protocol.key] = expanded[protocol.key] != true }) {
                                AppText(resolveLiveStreamProtocolLabel(protocol.key), fontWeight = FontWeight.Bold)
                            }
                            if (expanded[protocol.key] == true) {
                                protocol.value.groupBy { it.value.formatName }.forEach { (format, formats) ->
                                    val formatKey = "${protocol.key}/$format"
                                    Column(Modifier.fillMaxWidth().padding(start = 12.dp)) {
                                        AppTextButton(onClick = { expanded[formatKey] = expanded[formatKey] != true }) { AppText(format) }
                                        if (expanded[formatKey] == true) formats.forEach { indexed ->
                                            val candidate = indexed.value
                                            val candidateKey = "$formatKey/${candidate.codecName}/${candidate.currentQuality}"
                                            val quality = candidate.qualityList.firstOrNull { it.qn == candidate.currentQuality }?.desc ?: candidate.currentQuality.toString()
                                            Column(Modifier.fillMaxWidth().padding(start = 12.dp)) {
                                                AppTextButton(onClick = { expanded[candidateKey] = expanded[candidateKey] != true }) {
                                                    AppText("${candidate.codecName.uppercase()} · $quality", fontWeight = if (indexed.index == activeCandidateIndex) FontWeight.Bold else FontWeight.Normal)
                                                }
                                                if (expanded[candidateKey] == true) candidate.urls.forEachIndexed { urlIndex, url ->
                                                    val host = extractLiveHost(url)
                                                    val probe = probeResults[host]
                                                    val cooling = LiveCdnHealthStore.isHostCooling(null, host)
                                                    val statusLabel = when {
                                                        probe != null && probe.reachable && probe.latencyMs != null -> "${probe.latencyMs}ms"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                                                        probe != null && !probe.reachable -> "连接失败"
                                                        cooling -> "冷却中"
=======
                                                        probe != null && !probe.reachable -> stringResource(R.string.live_connect_failed)
                                                        cooling -> stringResource(R.string.live_cooling)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                                                        probe != null && !probe.reachable -> stringResource(R.string.live_connect_failed)
                                                        cooling -> stringResource(R.string.live_cooling)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                                                        probe != null && !probe.reachable -> stringResource(R.string.live_connect_failed)
                                                        cooling -> stringResource(R.string.live_cooling)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                                                        probe != null && !probe.reachable -> stringResource(R.string.live_connect_failed)
                                                        cooling -> stringResource(R.string.live_cooling)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                                                        probe != null && !probe.reachable -> stringResource(R.string.live_connect_failed)
                                                        cooling -> stringResource(R.string.live_cooling)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                                                        probe != null && !probe.reachable -> stringResource(R.string.live_connect_failed)
                                                        cooling -> stringResource(R.string.live_cooling)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                                                        else -> null
                                                    }
                                                    LiveSourceRow(
                                                        candidate = candidate,
                                                        urlIndex = urlIndex,
                                                        totalUrls = candidate.urls.size,
                                                        host = host,
                                                        statusLabel = statusLabel,
                                                        isActive = indexed.index == activeCandidateIndex && urlIndex == activeUrlIndex,
                                                        onClick = { onSelect(indexed.index, urlIndex) },
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LiveSourceRow(
    candidate: LivePlaybackCandidate,
    urlIndex: Int,
    totalUrls: Int,
    host: String,
    statusLabel: String? = null,
    isActive: Boolean,
    onClick: () -> Unit
) {
    AppSingleChoiceRow(
        selected = isActive,
        enabled = !isActive,
        onClick = onClick,
        shape = AppShapes.container(ContainerLevel.Card),
        modifier = Modifier.fillMaxWidth()
    ) {
            AppIcon(
                imageVector = Icons.Outlined.SettingsInputComponent,
                contentDescription = null,
                tint = AppSurfaceTokens.onSurfaceVariantActions()
            )
            Spacer(Modifier.width(AppSpacingTokens.Medium))
            Column(modifier = Modifier.weight(1f)) {
                AppText(
                    text = buildString {
                        append(resolveLiveStreamProtocolLabel(candidate.protocolName))
                        append(" · ")
                        append(candidate.formatName.ifBlank { "?" })
                        append(" · ")
                        append(candidate.codecName.uppercase().ifBlank { "?" })
                    },
                    color = AppSurfaceTokens.onSurfaceContainerHigh(),
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                AppText(
                    text = buildString {
                        append(stringResource(R.string.w12_live_stream_source_item_fmt, urlIndex + 1, totalUrls, host))
                        if (!statusLabel.isNullOrBlank()) {
                            append(" · ")
                            append(statusLabel)
                        }
                    },
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = AppSurfaceTokens.onSurfaceVariantSummary(),
                    style = MaterialTheme.typography.bodySmall
                )
            }
    }
}

internal fun resolveLiveStreamProtocolLabel(protocolName: String): String {
    return when (protocolName) {
        "http_hls" -> "HLS"
        "http_stream" -> "FLV"
        else -> protocolName.ifBlank { localizedString(R.string.w12_unknown, "未知") }
    }
}
