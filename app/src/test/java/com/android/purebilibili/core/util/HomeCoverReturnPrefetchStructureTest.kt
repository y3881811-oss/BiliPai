package com.android.purebilibili.core.util

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import java.io.File
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class HomeCoverReturnPrefetchStructureTest {

    @Test
    fun appNavigationTriggersPrefetchOnGestureAndCommit() {
        val source = appNavigationSource()

        assertTrue(source.contains("onNativeVideoBackProgress = { _, _, progress ->"))
        assertTrue(source.contains("if (progress > 0f) {"))
        assertTrue(source.contains("maybePrefetchHomeCoversForVideoReturn()"))
        // 返回提交兜底：普通返回(顶部按钮)也预热
        assertTrue(source.contains("onPrepareVideoCardSharedReturn = {"))
        assertFalse(source.contains("shouldUseClassicBackForVideoSharedElementReturn("))
    }

    private fun appNavigationSource(): String = listOf(
        File("app/src/main/java/com/android/purebilibili/navigation/AppNavigation.kt"),
        File("src/main/java/com/android/purebilibili/navigation/AppNavigation.kt")
    ).first { it.exists() }.readText()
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
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class HomeCoverReturnPrefetchStructureTest {
    @Test
    fun gestureAndCommitShareOneBatchAndCancellationAllowsTheNextReturn() = runTest {
        val work = HomeCoverReturnPrefetch()
        val events = mutableListOf<String>()
        work.start(this) {
            events += "preview"
            try {
                awaitCancellation()
            } finally {
                events += "cancel"
            }
        }
        runCurrent()
        work.start(this) { events += "duplicate" }
        runCurrent()
        assertEquals(listOf("preview"), events)
        work.cancel()
        runCurrent()
        work.start(this) { events += "next preview" }
        runCurrent()
        work.start(this) { events += "commit" }
        runCurrent()
        assertEquals(listOf("preview", "cancel", "next preview"), events)
        work.cancel()
        work.start(this) { events += "back button" }
        runCurrent()
        assertEquals("back button", events.last())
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
}
