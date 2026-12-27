package com.android.purebilibili.core.plugin.skin

import com.android.purebilibili.core.ui.components.PageAwareAsyncImage
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.layout.size
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.android.purebilibili.data.model.response.EmoteItem
import com.android.purebilibili.data.model.response.EmotePackage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

val LocalUiSkinState = compositionLocalOf { UiSkinState() }

private const val LOCAL_SKIN_EMOTE_PACKAGE_ID = -990_001L

fun UiSkinState.toSkinEmotePackage(): EmotePackage? {
    val skin = activeSkin?.takeIf { enabled } ?: return null
    val emotes = skin.manifest.assets.emojiImages.entries.mapIndexedNotNull { index, (name, assetPath) ->
        val filePath = skin.assetFilePath(assetPath) ?: return@mapIndexedNotNull null
        val code = if (name.startsWith("[") && name.endsWith("]")) name else "[$name]"
        EmoteItem(
            id = LOCAL_SKIN_EMOTE_PACKAGE_ID - index - 1,
            text = code,
            url = File(filePath).toURI().toString(),
        )
    }
    if (emotes.isEmpty()) return null
    val coverIconUrl = skin.assetFilePath(skin.manifest.assets.coverImage)
        ?.let { File(it).toURI().toString() }
        ?: emotes.first().url
    return EmotePackage(
        id = LOCAL_SKIN_EMOTE_PACKAGE_ID,
        text = skin.displayName,
        url = coverIconUrl,
        emote = emotes,
    )
}

fun parseUiSkinColor(value: String?, fallback: Color): Color {
    val normalized = value?.trim()?.takeIf { it.isNotBlank() } ?: return fallback
    return runCatching {
        Color(android.graphics.Color.parseColor(if (normalized.startsWith('#')) normalized else "#$normalized"))
    }.getOrDefault(fallback)
}

fun UiSkinState.assetPath(
    surface: UiSkinSurface,
    selector: (UiSkinAssets) -> String?
): String? {
    val skin = activeSkin?.takeIf { enabled && surface in it.manifest.surfaces } ?: return null
    return skin.assetFilePath(selector(skin.manifest.assets))
}

@Composable
fun UiSkinAnimatedAsset(
    path: String,
    modifier: Modifier = Modifier,
    size: Dp = 80.dp,
    iterations: Int = LottieConstants.IterateForever,
    contentDescription: String? = null,
) {
    if (path.endsWith(".json", ignoreCase = true)) {
        val jsonText by produceState<String?>(initialValue = null, key1 = path) {
            value = withContext(Dispatchers.IO) {
                runCatching { File(path).readText() }.getOrNull()
            }
        }
        val text = jsonText ?: return
        val animationGate = com.android.purebilibili.core.ui.rememberDecorativeAnimationGate()
        val composition by rememberLottieComposition(LottieCompositionSpec.JsonString(text))
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val progress by animateLottieCompositionAsState(
=======
        val progressState = animateLottieCompositionAsState(
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        val progressState = animateLottieCompositionAsState(
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        val progressState = animateLottieCompositionAsState(
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        val progressState = animateLottieCompositionAsState(
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        val progressState = animateLottieCompositionAsState(
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        val progressState = animateLottieCompositionAsState(
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        val progressState = animateLottieCompositionAsState(
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            composition = composition,
            iterations = iterations,
            isPlaying = animationGate.active,
            restartOnPlay = false,
        )
        LottieAnimation(
            composition = composition,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            progress = { progress },
=======
            progress = { progressState.value },
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
            progress = { progressState.value },
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            progress = { progressState.value },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            progress = { progressState.value },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            progress = { progressState.value },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            progress = { progressState.value },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            progress = { progressState.value },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            modifier = modifier.size(size).then(animationGate.modifier),
        )
    } else {
        PageAwareAsyncImage(
            model = File(path),
            contentDescription = contentDescription,
            contentScale = ContentScale.Fit,
            modifier = modifier.size(size),
        )
    }
}
