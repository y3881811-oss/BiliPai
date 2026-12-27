package com.android.purebilibili.feature.web

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class AnnualReportPolicyTest {
    @Test fun onlyOfficialActivityCanOpenTheAccountReport() {
        assertTrue(isAnnualReportUrl(ANNUAL_REPORT_URL))
        assertTrue(isAnnualReportUrl("https://www.bilibili.com/blackboard/era/tm2026.html?from=share#start"))
        for (origin in listOf("http://www.bilibili.com", "https://www.bilibili.com.example.org",
            "https://example.org@www.bilibili.com", "https://www.bilibili.com:8443")) {
            assertFalse(isAnnualReportUrl("$origin/blackboard/era/tm2026.html"))
        }
        assertFalse(isAnnualReportUrl("https://www.bilibili.com/blackboard/era/tm2025.html"))
        assertFalse(isAnnualReportUrl("https://www.bilibili.com/blackboard/era/tm2026.html/other"))
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    @Test fun reportDestinationsCanOpenWithoutBecomingReportEntryPoints() {
        for (destination in listOf(
            "https://www.bilibili.com/blackboard/era/replies.html?navhide=1&uid=42&closeEntry=1",
            "https://www.bilibili.com/blackboard/era/friends.html?msource=nianbao",
            "https://www.bilibili.com:443/blackboard/era/gift.html",
            "https://m.bilibili.com/video/BV1234567890",
        )) {
            assertTrue(isAnnualReportChildUrl(destination))
            assertFalse(isAnnualReportUrl(destination))
        }
    }

    @Test fun childWindowRejectsUntrustedOriginsAndNonWebSchemes() {
        for (destination in listOf(
            "https://bilibili.com.example.org/", "https://notbilibili.com/",
            "https://www.bilibili.com@other.example/", "https://user@www.bilibili.com/",
            "http://www.bilibili.com/", "https://www.bilibili.com:8443/",
            "file:///data/local/index.html", "javascript:alert(1)", "intent://www.bilibili.com/",
        )) assertFalse(isAnnualReportChildUrl(destination), destination)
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
    @Test fun replayRejectsLogoutSwitchAndReturnToSameAccount() {
        assertTrue(reportSessionMatches(42L, 7L, 42L, 7L))
        assertFalse(reportSessionMatches(42L, 7L, null, 8L))
        assertFalse(reportSessionMatches(42L, 7L, 43L, 7L))
        assertFalse(reportSessionMatches(42L, 7L, 42L, 9L))
        assertFalse(reportSessionMatches(0L, 0L, 0L, 0L))
    }
}
