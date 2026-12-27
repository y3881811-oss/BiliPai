package com.Android.purebilibili.feature.web

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.android.purebilibili.core.plugin.web.WebSandboxClient
import kotlinx.coroutines.runBlocking
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File

@RunWith(AndroidJUnit4::class)
class WebSandboxIpcTest {
    @Test
    fun largeAndInlineEmissionsArriveBeforeTheFinalDocument() = runBlocking {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val storage = File(context.cacheDir, "bpx-ipc-test")
        storage.deleteRecursively()
        try {
            val padding = " ".repeat(70 * 1024)
            val script = """
                globalThis.BPX = { handlers: { open(video, settings, emit) {
                    emit({text: 'a'.repeat(70 * 1024)});
                    emit({text: 'second'});
                    return {text: 'final'};
                }}};
                /* $padding */
            """.trimIndent()
            val emissions = mutableListOf<String>()
            val final = WebSandboxClient.runBpx(
                context = context,
                extensionId = "bpx-ipc-test",
                allowedDomains = emptySet(),
                storageDirPath = storage.absolutePath,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                allowStorage = false,
                slot = "detail.companion",
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                allowStorage = false,
                slot = "detail.companion",
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                allowStorage = false,
                slot = "detail.companion",
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                allowStorage = false,
                slot = "detail.companion",
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                allowStorage = false,
                slot = "detail.companion",
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                script = script,
                entryFunction = "open",
                arg1Json = "{}",
                arg2Json = "{}",
                timeoutMs = 15_000,
                onEmit = { emissions += JSONObject(it).getString("text") },
            )
            assertEquals(listOf("a".repeat(70 * 1024), "second"), emissions)
            assertEquals("final", JSONObject(final).getString("text"))
        } finally {
            storage.deleteRecursively()
            WebSandboxClient.release()
        }
    }
}
