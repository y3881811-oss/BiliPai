package com.android.purebilibili.feature.bangumi.ui.player

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import com.android.purebilibili.core.ui.components.AppLazyRow as LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.android.purebilibili.core.ui.*
import com.android.purebilibili.core.ui.components.*
import com.android.purebilibili.core.util.FormatUtils
import com.android.purebilibili.data.model.response.BangumiDetail
import com.android.purebilibili.data.model.response.BangumiEpisode
import com.android.purebilibili.R
import androidx.compose.ui.res.stringResource

internal val BangumiCompactPosterWidth = 68.dp
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
internal val BangumiPortraitPosterWidth = 112.dp
=======
internal val BangumiPortraitPosterWidth = 115.dp
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
internal val BangumiPortraitPosterWidth = 115.dp
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
internal val BangumiPortraitPosterWidth = 115.dp
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
internal val BangumiPortraitPosterWidth = 115.dp
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
internal val BangumiPortraitPosterWidth = 115.dp
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
internal val BangumiPortraitPosterWidth = 115.dp
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
internal const val BANGUMI_PLAYER_POSTER_RATIO = 0.75f

/** 竖屏番剧简介；材质由应用组件决定，课程与大屏继续使用各自布局。 */
@Composable
internal fun BangumiPortraitIntroduction(
    detail: BangumiDetail,
    heading: @Composable () -> Unit,
    onShowDetails: () -> Unit,
    onPreviewCover: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val lfmtContext = androidx.compose.ui.platform.LocalContext.current
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        BangumiSeasonPoster(detail = detail, onPreviewCover = onPreviewCover, modifier = Modifier.width(BangumiPortraitPosterWidth))
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        Column(Modifier.weight(1f).clickable(onClick = onShowDetails), verticalArrangement = Arrangement.spacedBy(5.dp)) {
=======
        Column(Modifier.weight(1f).clickable(onClick = onShowDetails), verticalArrangement = Arrangement.spacedBy(4.dp)) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        Column(Modifier.weight(1f).clickable(onClick = onShowDetails), verticalArrangement = Arrangement.spacedBy(4.dp)) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        Column(Modifier.weight(1f).clickable(onClick = onShowDetails), verticalArrangement = Arrangement.spacedBy(4.dp)) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        Column(Modifier.weight(1f).clickable(onClick = onShowDetails), verticalArrangement = Arrangement.spacedBy(4.dp)) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        Column(Modifier.weight(1f).clickable(onClick = onShowDetails), verticalArrangement = Arrangement.spacedBy(4.dp)) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        Column(Modifier.weight(1f).clickable(onClick = onShowDetails), verticalArrangement = Arrangement.spacedBy(4.dp)) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            heading()
            detail.stat?.let { stat ->
                AppText(
                    stringResource(R.string.w12_pgm_views_dm_fmt, com.android.purebilibili.core.util.LocalizedFormatUtils.formatStat(lfmtContext, stat.views), com.android.purebilibili.core.util.LocalizedFormatUtils.formatStat(lfmtContext, stat.danmakus)),
                    style = MaterialTheme.typography.bodySmall,
                    color = AppContentColors.secondaryText(),
                )
            }
            detail.newEp?.desc?.takeIf { it.isNotBlank() }?.let {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                AppText(it, style = MaterialTheme.typography.bodySmall, color = AppContentColors.secondaryText())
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
                AppText(
                    it,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Medium,
                    color = AppContentColors.secondaryText(),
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
            }
            AppText(
                listOf(
                    detail.areas.orEmpty().joinToString(" ") { it.name },
                    detail.publish?.pubTimeShow.orEmpty().ifBlank { detail.publish?.pubTime.orEmpty() },
                ).filter { it.isNotBlank() }.joinToString("  "),
                style = MaterialTheme.typography.bodySmall,
                color = AppContentColors.secondaryText(),
            )
            if (detail.evaluate.isNotBlank()) {
                AppText(
                    stringResource(R.string.w12_pgm_intro_prefix_fmt, detail.evaluate),
                    style = MaterialTheme.typography.bodySmall,
                    color = AppContentColors.secondaryText(),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    maxLines = 4,
=======
                    maxLines = 3,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    maxLines = 3,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    maxLines = 3,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    maxLines = 3,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    maxLines = 3,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    maxLines = 3,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
internal fun BangumiSeasonPoster(
    detail: BangumiDetail,
    onPreviewCover: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier
            .aspectRatio(BANGUMI_PLAYER_POSTER_RATIO)
            .clip(AppShapes.container(ContainerLevel.Card))
            .clickable(enabled = detail.cover.isNotBlank(), onClickLabel = stringResource(R.string.w12_preview_cover), onClick = onPreviewCover),
    ) {
        PageAwareAsyncImage(
            model = FormatUtils.fixImageUrl(detail.cover),
            contentDescription = detail.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )
        detail.rating?.takeIf { it.score > 0f }?.let { rating ->
            val score = String.format("%.1f", rating.score)
            val scoreDescription = stringResource(R.string.w12_pgm_score_badge_fmt, score)
            AppStatusBadge(
                label = score,
                emphasized = true,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(4.dp)
                    .clearAndSetSemantics { contentDescription = scoreDescription },
            )
        }
    }
}

@Composable
internal fun BangumiSupplementarySections(
    detail: BangumiDetail,
    currentEpisodeId: Long,
    onEpisodeClick: (BangumiEpisode) -> Unit,
    modifier: Modifier = Modifier,
) {
    val sections = detail.section.orEmpty().filter { it.episodes.orEmpty().isNotEmpty() }
    if (sections.isEmpty()) return
    val playingSection = sections.indexOfFirst { section ->
        section.episodes.orEmpty().any { it.id == currentEpisodeId }
    }
    var selectedSection by rememberSaveable(detail.seasonId) {
        mutableIntStateOf(playingSection.coerceAtLeast(0))
    }
    LaunchedEffect(playingSection) {
        if (playingSection >= 0) selectedSection = playingSection
    }
    val selectedIndex = selectedSection.coerceIn(sections.indices)
    val selectedEpisodes = sections[selectedIndex].episodes.orEmpty()
    val sectionListState = rememberLazyListState(initialFirstVisibleItemIndex = selectedIndex)
    val episodeListState = key(detail.seasonId, selectedIndex) {
        rememberLazyListState(initialFirstVisibleItemIndex = selectedEpisodes.indexOfFirst { it.id == currentEpisodeId }.coerceAtLeast(0))
    }
    LaunchedEffect(selectedIndex) {
        sectionListState.scrollToItem(selectedIndex)
    }
    LaunchedEffect(currentEpisodeId, selectedIndex) {
        val index = selectedEpisodes.indexOfFirst { it.id == currentEpisodeId }
        episodeListState.scrollToItem(index.coerceAtLeast(0))
    }
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        LazyRow(
            state = sectionListState,
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            items(
                count = sections.size,
                key = { index -> sections[index].id.takeIf { it > 0L } ?: "section_$index" },
                contentType = { "bangumi_section_tab" },
            ) { index ->
                AppTextButton(
                    onClick = { selectedSection = index },
                    contentPadding = PaddingValues(horizontal = 0.dp, vertical = 6.dp),
                ) {
                    AppText(
                        sections[index].title.ifBlank { stringResource(R.string.w12_pgm_extra_content) },
                        color = if (index == selectedIndex) AppContentColors.accent() else AppContentColors.secondaryText(),
                        fontWeight = if (index == selectedIndex) FontWeight.Bold else FontWeight.Normal,
                    )
                }
            }
        }
        LazyRow(
            state = episodeListState,
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            items(selectedEpisodes, key = { it.id }) { episode ->
                val isPlaying = episode.id == currentEpisodeId
                Column(
                    Modifier
                        .width(144.dp)
                        .clickable(enabled = !isPlaying) { onEpisodeClick(episode) },
                ) {
                    Box(Modifier.fillMaxWidth().aspectRatio(16f / 9f)) {
                        PageAwareAsyncImage(
                            model = FormatUtils.fixImageUrl(episode.cover), contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize().clip(AppShapes.container(ContainerLevel.Card)),
                        )
                        if (episode.badge.isNotBlank()) {
                            com.android.purebilibili.feature.bangumi.ui.list.BangumiBadge(
                                text = episode.badge,
                                modifier = Modifier.align(Alignment.TopEnd).padding(4.dp),
                            )
                        }
                        if (episode.duration > 0L) {
                            AppStatusBadge(
                                label = FormatUtils.formatDuration((episode.duration / 1000L).toInt()),
                                emphasized = false,
                                modifier = Modifier.align(Alignment.BottomEnd).padding(4.dp),
                            )
                        }
                    }
                    AppText(
                        listOf(episode.title, episode.longTitle).filter { it.isNotBlank() }.joinToString(" "),
                        modifier = Modifier.padding(top = 5.dp),
                        style = MaterialTheme.typography.bodySmall,
                        color = if (isPlaying) AppContentColors.accent() else AppContentColors.primaryText(),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        maxLines = 2, overflow = TextOverflow.Ellipsis,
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
                    )
                }
            }
        }
    }
}
