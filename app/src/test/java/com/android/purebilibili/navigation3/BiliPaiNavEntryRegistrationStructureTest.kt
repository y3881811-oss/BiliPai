package com.android.purebilibili.navigation3

import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * 守护 BiliPaiNavKey 每个具体类型都必须在 BiliPaiNavEntryProvider 注册 entry。
 *
 * Miuix NavDisplay.build() 按 key 的精确运行时类查找 factory，缺注册会在重组时抛
 * "No entry { } registered for ..."。HistorySearch / WatchLaterSearch / FavoriteSearch
 * 曾漏注册导致该崩溃。
 */
class BiliPaiNavEntryRegistrationStructureTest {

    @Test
    fun everyConcreteNavKeyHasARegisteredEntry() {
        val keySource = sourceFile("BiliPaiNavKey.kt").readText()
        val providerSource = sourceFile("BiliPaiNavEntryProvider.kt").readText()

        val declaredKeys = Regex("""(?:data class|data object) ([A-Za-z]+)""")
            .findAll(keySource)
            .map { it.groupValues[1] }
            .toSet()

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val registeredKeys = Regex("""entry<BiliPaiNavKey\.([A-Za-z]+)>""")
=======
        val registeredKeys = Regex("""(?:entry|settingsEntry|sharedControlEntry)<BiliPaiNavKey\.([A-Za-z]+)>""")
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        val registeredKeys = Regex("""(?:entry|settingsEntry|sharedControlEntry)<BiliPaiNavKey\.([A-Za-z]+)>""")
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        val registeredKeys = Regex("""(?:entry|settingsEntry|sharedControlEntry)<BiliPaiNavKey\.([A-Za-z]+)>""")
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        val registeredKeys = Regex("""(?:entry|settingsEntry|sharedControlEntry)<BiliPaiNavKey\.([A-Za-z]+)>""")
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        val registeredKeys = Regex("""(?:entry|settingsEntry|sharedControlEntry)<BiliPaiNavKey\.([A-Za-z]+)>""")
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        val registeredKeys = Regex("""(?:entry|settingsEntry|sharedControlEntry)<BiliPaiNavKey\.([A-Za-z]+)>""")
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            .findAll(providerSource)
            .map { it.groupValues[1] }
            .toSet()

        assertEquals(declaredKeys, registeredKeys)
    }

    private fun sourceFile(name: String): File {
        return listOf(
            File("app/src/main/java/com/android/purebilibili/navigation3/$name"),
            File("src/main/java/com/android/purebilibili/navigation3/$name"),
        ).first { it.exists() }
    }
}
