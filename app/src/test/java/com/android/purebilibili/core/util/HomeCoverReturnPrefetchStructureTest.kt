package com.android.purebilibili.core.util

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
>>>>>>> a6fabf8509623dae3eb2d5407bb831f4ceac55f0
}
