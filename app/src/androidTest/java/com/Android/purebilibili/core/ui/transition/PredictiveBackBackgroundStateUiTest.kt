package com.android.purebilibili.core.ui.transition

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.test.junit4.createComposeRule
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
import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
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
import com.android.purebilibili.core.ui.adaptive.MotionTier
import com.android.purebilibili.navigation3.BiliPaiNavKey
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import org.junit.Rule
import org.junit.Test

class PredictiveBackBackgroundStateUiTest {
    @get:Rule val rule = createComposeRule()

    @Test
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
    fun oddSizedLivePageKeepsItsEdgesAndUpdatesContentDuringBlurAndCancellation() {
        assumeTrue(Build.VERSION.SDK_INT >= Build.VERSION_CODES.S)
        val radius = mutableFloatStateOf(0f)
        val color = mutableStateOf(Color.Red)
        rule.setContent {
            val density = LocalDensity.current
            Box(
                Modifier.requiredSize(with(density) { 217.toDp() }, with(density) { 301.toDp() })
                    .background(Color.Green)
                    .testTag("covered")
                    .navigationBlurBlend {
                        NavigationBlurBlendFrame(radius.floatValue, if (radius.floatValue > 0f) 1f else 0f)
                    }
                    .drawBehind { drawRect(color.value) },
            )
        }
        for ((index, value) in listOf(0f, 6f, 24f, 24f, 6f, 0f, 24f).withIndex()) {
            val red = index % 2 == 0
            rule.runOnIdle {
                radius.floatValue = value
                color.value = if (red) Color.Red else Color.Blue
            }
            val pixels = rule.onNodeWithTag("covered").captureToImage().toPixelMap()
            for (x in listOf(0, pixels.width / 2, pixels.width - 1)) {
                for (y in listOf(0, pixels.height / 2, pixels.height - 1)) {
                    val pixel = pixels[x, y]
                    assertTrue("radius=$value at $x,$y: $pixel", (if (red) pixel.red else pixel.blue) > 0.95f)
                }
            }
        }
    }

    @Test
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
    fun retainedBackgroundUsesLatestTargetProgressAndAppearanceWithoutReplacingProviders() {
        val target = mutableStateOf<BiliPaiNavKey?>(BiliPaiNavKey.MainHost)
        val progress = mutableFloatStateOf(0.2f)
        val tier = mutableStateOf(MotionTier.Normal)
        val light = mutableStateOf(false)
        lateinit var current: PredictiveBackBackgroundState
        rule.setContent {
            val capturedProgress = progress.floatValue
            val state = rememberPredictiveBackBackgroundState(
                progressProvider = { capturedProgress },
                targetKey = target.value,
                motionTier = tier.value,
                isLightBackground = light.value,
            )
            SideEffect { current = state }
        }
        val retained = rule.runOnIdle { current }
        rule.runOnIdle {
            target.value = BiliPaiNavKey.Settings
            progress.floatValue = 0.75f
            tier.value = MotionTier.Reduced
            light.value = true
        }
        rule.runOnIdle {
            assertSame(retained, current)
            assertSame(retained.progressProvider, current.progressProvider)
            assertSame(retained.targetKeyProvider, current.targetKeyProvider)
            assertEquals(BiliPaiNavKey.Settings, retained.targetKeyProvider())
            assertEquals(0.75f, retained.progressProvider(), 0f)
            assertEquals(MotionTier.Reduced, retained.motionTierProvider())
            assertEquals(true, retained.isLightBackgroundProvider())
            target.value = null
            progress.floatValue = 0f
        }
        rule.runOnIdle {
            assertSame(retained, current)
            assertEquals(null, retained.targetKeyProvider())
            assertEquals(0f, retained.progressProvider(), 0f)
        }
    }
}
