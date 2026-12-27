package com.android.purebilibili.core.ui.blur

import java.io.File
<<<<<<< HEAD
<<<<<<< HEAD
import org.junit.Assert.assertFalse
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import org.junit.Assert.assertTrue
import org.junit.Test

class ChromeBackdropReadinessStructureTest {
    @Test
<<<<<<< HEAD
<<<<<<< HEAD
    fun scaffoldWarmsDuringSkeletonsWithoutExposingAnUnrecordedSource() {
        val source = source("core/ui/ImmersiveAppScaffold.kt")
        assertTrue(source.contains("if (progressive) rememberChromeBackdropSource()"))
        assertTrue(source.contains("source?.takeIf { blurContentReady && it.isReady }?.backdrop"))
        assertTrue(source.contains("if (blurActive) Color.Transparent else globalWallpaperAwareChromeColor(containerColor)"))
        assertTrue(source.indexOf(".then(source?.modifier ?: Modifier)") <
            source.indexOf(".globalWallpaperAwareBackground(containerColor)"))
    }

    @Test
    fun readinessComesFromRecordingRatherThanAnAssumedFrameDelay() {
        val source = source("core/ui/blur/ChromeBackdropSource.kt")
        assertTrue(source.contains("firstRecording.await()"))
<<<<<<< HEAD
<<<<<<< HEAD
        val drawCallback = source.substringAfter("rememberLayerBackdrop(onDraw = {").substringBefore("})")
=======
        val drawCallback = source.substringAfter("rememberLayerBackdrop(onDrawUnderlay = {").substringBefore("})")
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        val drawCallback = source.substringAfter("rememberLayerBackdrop(onDrawUnderlay = {").substringBefore("})")
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
        assertTrue(drawCallback.contains("drawLayer(contentLayer)"))
        assertTrue(drawCallback.contains("firstRecording.complete(Unit)"))
        assertFalse(drawCallback.contains("recorded.value ="))
        assertFalse(source.contains("withFrameNanos"))
    }

    @Test
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    fun inboxAndEveryMessageFeedSuspendCaptureDuringSkeletonLoading() {
        listOf("InboxScreen", "feed/AtMeScreen", "feed/LikeMeScreen", "feed/ReplyMeScreen", "feed/SystemNoticeScreen")
            .forEach { screen ->
                assertTrue(screen, source("feature/message/$screen.kt").contains("blurContentReady = !uiState.isLoading"))
            }
    }

    private fun source(path: String): String = listOf(
        File("app/src/main/java/com/android/purebilibili/$path"),
        File("src/main/java/com/android/purebilibili/$path"),
    ).first { it.exists() }.readText()
}
