package com.android.purebilibili.feature.video.ui.feedback

<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.ui.Alignment
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.ui.text.style.TextOverflow
import com.android.purebilibili.core.ui.motion.AppMotionEasing
import com.android.purebilibili.core.ui.LocalSystemReduceMotion
import com.android.purebilibili.core.ui.components.AppText
=======
import com.android.purebilibili.core.ui.LocalSystemReduceMotion
import com.android.purebilibili.core.ui.components.AppAnimatedCounterText
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.LocalSystemReduceMotion
import com.android.purebilibili.core.ui.components.AppAnimatedCounterText
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

/** Arm only the count belonging to an explicit local action; hydration never arms it. */
@Stable
internal class VideoActionCountRequests {
    var like by mutableIntStateOf(0)
        private set
    var coin by mutableIntStateOf(0)
        private set
    var favorite by mutableIntStateOf(0)
        private set

    fun requestLike() { like++ }
    fun requestCoin() { coin++ }
    fun requestFavorite() { favorite++ }
    fun requestTriple() {
        requestLike()
        requestCoin()
        requestFavorite()
    }
}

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
internal fun shouldAnimateVideoActionActivation(
    wasActive: Boolean,
    isActive: Boolean,
    request: Int,
    consumedRequest: Int,
    reducedMotion: Boolean,
): Boolean = !wasActive && isActive && !reducedMotion && request != 0 && request != consumedRequest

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
internal fun shouldAnimateVideoActionCountChange(
    before: String,
    after: String,
    request: Int,
    consumedRequest: Int,
    reducedMotion: Boolean,
): Boolean = !reducedMotion && before != after && request != 0 && request != consumedRequest &&
    (before.any(Char::isDigit) || after.any(Char::isDigit))

<<<<<<< HEAD
<<<<<<< HEAD
private data class CountFrame(val text: String, val animate: Boolean = false)
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
private data class CountFrame(
    val text: String,
    val animate: Boolean = false,
    val countDelta: Int? = null,
)
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

@Composable
internal fun VideoActionCountText(
    text: String,
    request: Int,
    color: Color,
    fontWeight: FontWeight,
    modifier: Modifier = Modifier,
    identity: Any? = Unit,
    style: TextStyle = MaterialTheme.typography.labelSmall,
    countValue: Int? = null,
) {
    val reducedMotion = LocalSystemReduceMotion.current
    var frame by remember(identity) { mutableStateOf(CountFrame(text)) }
    var consumedRequest by remember(identity) { mutableIntStateOf(request) }
    var previousCount by remember(identity) { mutableStateOf(countValue) }
    LaunchedEffect(identity, text, request, countValue) {
<<<<<<< HEAD
<<<<<<< HEAD
        if (frame.text != text || previousCount != countValue) {
            frame = CountFrame(
                text,
                shouldAnimateVideoActionCountChange(frame.text, text, request, consumedRequest, reducedMotion),
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val priorCount = previousCount
        if (frame.text != text || priorCount != countValue) {
            val delta = if (countValue != null && priorCount != null) countValue - priorCount else null
            frame = CountFrame(
                text = text,
                animate = shouldAnimateVideoActionCountChange(frame.text, text, request, consumedRequest, reducedMotion),
                countDelta = delta,
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            )
            // Consume even if rounding keeps the formatted value at e.g. "1.2万".
            consumedRequest = request
            previousCount = countValue
        }
    }
<<<<<<< HEAD
<<<<<<< HEAD
    AnimatedContent(
        targetState = frame,
        contentKey = { it.text },
        modifier = modifier,
        contentAlignment = Alignment.Center,
        transitionSpec = {
            if (targetState.animate && !reducedMotion) {
                ((fadeIn(tween(160)) + slideInVertically(tween(180, easing = AppMotionEasing.M1Standard)) { it / 4 })
                    togetherWith (fadeOut(tween(100)) + slideOutVertically(tween(120)) { -it / 4 }))
                    .using(null)
            } else {
                (EnterTransition.None togetherWith ExitTransition.None).using(null)
            }
        },
        label = "videoActionCount",
    ) { target ->
        AppText(
            text = target.text,
            style = style,
            color = color,
            fontWeight = fontWeight,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            softWrap = false,
        )
    }
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    AppAnimatedCounterText(
        text = frame.text,
        modifier = modifier,
        color = color,
        fontWeight = fontWeight,
        style = style,
        animate = frame.animate && !reducedMotion,
        countDelta = frame.countDelta,
        identity = identity,
        tabularFigures = true,
    )
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
}
