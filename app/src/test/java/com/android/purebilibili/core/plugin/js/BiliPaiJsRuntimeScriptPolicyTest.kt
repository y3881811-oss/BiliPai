package com.android.purebilibili.core.plugin.js

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertFalse

class BiliPaiJsRuntimeScriptPolicyTest {

    @Test
    fun previewExpressionRequiresNativeBiliPaiPluginManifest() {
        val expression = buildBiliPaiJsPreviewExpression()

        assertContains(expression, "BiliPaiPlugin")
        assertContains(expression, "未找到 BiliPaiPlugin")
    }

    @Test
    fun executionScriptExposesNativeBiliPaiApiOnly() {
        val script = buildBiliPaiJsExecutionScript(
            callId = "call",
            pluginScript = "globalThis.BiliPaiPlugin = {};",
            expression = "return globalThis.BiliPaiPlugin;"
        )

        assertContains(script, "window.BiliPai")
        assertContains(script, "BiliPaiHttpNative.get")
        assertContains(script, "BiliPaiStorageNative.set")
        assertFalse(script.contains("window.Widget"))
    }

    @Test
    fun executionScriptExposesDomParsingThroughBiliPaiDom() {
        val script = buildBiliPaiJsExecutionScript(
            callId = "call",
            pluginScript = "globalThis.BiliPaiPlugin = {};",
            expression = "return globalThis.BiliPaiPlugin;"
        )

        assertContains(script, "dom: {")
        assertContains(script, "DOMParser")
        assertContains(script, "selectOne")
    }

    @Test
    fun moduleExpressionCanCallNativePluginFunction() {
        val expression = buildBiliPaiJsModuleExpression(
            functionName = "loadChannels",
            paramsJson = "{}"
        )

        assertContains(expression, "plugin[functionName]")
        assertContains(expression, "loadChannels")
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.dokar.quickjs.QuickJs
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFails

class BiliPaiJsRuntimeScriptPolicyTest {
    @Test
    fun previewAndAsyncModuleUseActualPluginObject() = runBlocking {
        val js = QuickJs.create(jobDispatcher = Dispatchers.Default)
        try {
            val plugin = """
                window.BiliPaiPlugin = {
                    id: "demo.tv",
                    async list(p) { return [{ title: p.tag, page: p.page }]; }
                };
            """.trimIndent()
            suspend fun evaluate(expression: String) = js.evaluate<String>(
                buildBiliPaiJsQuickJsHarness(plugin, expression), asModule = false,
            )
            assertEquals("""{"id":"demo.tv"}""", evaluate(buildBiliPaiJsPreviewExpression()))
            val args = """{"tag":"直播","page":2}"""
            assertEquals("""[{"title":"直播","page":2}]""", evaluate(buildBiliPaiJsModuleExpression("list", args)))
            assertFails { evaluate(buildBiliPaiJsModuleExpression("missing", args)) }
            Unit
        } finally {
            js.close()
        }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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
}
