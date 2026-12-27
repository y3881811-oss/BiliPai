package com.android.purebilibili.data.repository

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.data.model.response.DashVideo
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.data.model.response.DashVideo
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.data.model.response.DashVideo
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.data.model.response.DashVideo
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.data.model.response.DashVideo
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.data.model.response.DashVideo
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.data.model.response.PlayUrlData
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.withTimeoutOrNull

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
private val HDR_OR_DV_QUALITY_IDS = setOf(125, 126, 129)

>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
private val HDR_OR_DV_QUALITY_IDS = setOf(125, 126, 129)

>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
private val HDR_OR_DV_QUALITY_IDS = setOf(125, 126, 129)

>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
private val HDR_OR_DV_QUALITY_IDS = setOf(125, 126, 129)

>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
private val HDR_OR_DV_QUALITY_IDS = setOf(125, 126, 129)

>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
private val HDR_OR_DV_QUALITY_IDS = setOf(125, 126, 129)

>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
/** Actual URLs, rather than advertised tiers or cached account flags, define availability. */
fun PlayUrlData.playableVideoQualityIds(): List<Int> = dash?.video.orEmpty()
    .filter { it.id > 0 && it.getValidUrl().isNotBlank() }
    .map { it.id }
    .distinct()
    .sortedDescending()

fun PlayUrlData.advertisedVideoQualityIds(): List<Int> =
    (supportFormats.orEmpty().map { it.quality } + acceptQuality)
        .filter { it > 0 }
        .distinct()
        .sortedDescending()

fun PlayUrlData.vipVideoQualityIds(): Set<Int> = supportFormats.orEmpty()
    .filter { it.needVip == true }
    .mapTo(mutableSetOf()) { it.quality }

fun missingPlaybackQualityBelowHighest(data: PlayUrlData): Int? {
    val available = data.playableVideoQualityIds().toSet()
    val highest = available.maxOrNull() ?: return null
    return data.supportFormats.orEmpty()
        .map { it.quality }
        .filter { it > 0 && it < highest && it !in available }
        .maxOrNull()
}

/**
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
 * 仅在起播目标画质本身可能依赖补查档位时才阻塞首帧：
 * 1. 首次响应只含 HDR/杜比视界轨（无任意 SDR 轨）时需同步补查，避免不支持 HDR 或 SDR 快起路径缺轨；
 * 2. 用户显式偏好某个较低画质，且该档位未在首次响应中返回、同时不高于缺失档位时需同步补查；
 * 其余情况（首选画质已可直接播放）立即放行起播，后台异步补全画质目录。
 */
fun shouldBlockForQualitySupplement(
    initial: PlayUrlData,
    targetQuality: Int?,
): Boolean {
    val missing = missingPlaybackQualityBelowHighest(initial) ?: return false
    val available = initial.playableVideoQualityIds()
    if (available.isEmpty()) return false
    if (available.all { it in HDR_OR_DV_QUALITY_IDS }) return true
    if (targetQuality == null || targetQuality <= 0) return false
    if (targetQuality in available) return false
    return targetQuality <= missing
}

fun mergeSupplementedDashVideos(
    existing: List<DashVideo>,
    supplemented: List<DashVideo>,
): List<DashVideo> = (existing + supplemented)
    .filter { it.id > 0 && it.getValidUrl().isNotBlank() }
    .distinctBy { Triple(it.id, it.codecid, it.codecs) }
    .sortedByDescending { it.id }

/**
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
 * 补查最高可用画质之下缺失的一档，限时完成；超时保留首次可播放结果。
 * 保留首次响应的音频、语言、进度与目录信息。
 * Deduplicate by quality AND codec so AVC/HEVC/AV1 variants remain selectable.
 */
suspend fun supplementPlaybackQualities(
    initial: PlayUrlData,
    timeoutMs: Long = 1_500L,
    fetch: suspend (quality: Int) -> PlayUrlData?
): PlayUrlData {
    val quality = missingPlaybackQualityBelowHighest(initial) ?: return initial
    val supplement = try {
        withTimeoutOrNull(timeoutMs) { fetch(quality) }
    } catch (cancelled: CancellationException) {
        throw cancelled
    } catch (_: Exception) {
        return initial
    } ?: return initial
    val dash = initial.dash ?: return initial
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val videos = (dash.video + supplement.dash?.video.orEmpty())
        .filter { it.id > 0 && it.getValidUrl().isNotBlank() }
        .distinctBy { Triple(it.id, it.codecid, it.codecs) }
        .sortedByDescending { it.id }
=======
    val videos = mergeSupplementedDashVideos(dash.video, supplement.dash?.video.orEmpty())
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val videos = mergeSupplementedDashVideos(dash.video, supplement.dash?.video.orEmpty())
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val videos = mergeSupplementedDashVideos(dash.video, supplement.dash?.video.orEmpty())
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val videos = mergeSupplementedDashVideos(dash.video, supplement.dash?.video.orEmpty())
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val videos = mergeSupplementedDashVideos(dash.video, supplement.dash?.video.orEmpty())
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val videos = mergeSupplementedDashVideos(dash.video, supplement.dash?.video.orEmpty())
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    return initial.copy(dash = dash.copy(video = videos))
}
