package com.android.purebilibili.feature.web

import android.content.Context
import android.webkit.CookieManager
import kotlinx.coroutines.Dispatchers
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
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
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import kotlin.coroutines.resume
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

private val cookieSyncLock = Mutex()

/** Resolve the current main account at page creation, including after an Activity is restored. */
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
internal suspend fun syncBilibiliLoginCookies(context: Context) = withContext(Dispatchers.IO) {
    cookieSyncLock.withLock {
        val cookies = requireNotNull(context.contentResolver.call(
            WebHostBridgeProvider.uri(context),
            WebHostBridgeProvider.READ_COOKIES,
            null,
            null,
        ))
        val manager = CookieManager.getInstance()
        manager.setAcceptCookie(true)
        val target = "https://www.bilibili.com"
        for (name in cookies.keySet()) {
            val value = cookies.getString(name) ?: continue
            manager.setCookie(target, "$name=$value; Domain=.bilibili.com; Path=/")
        }
        for (name in WEB_LOGIN_COOKIE_NAMES) {
            if (!cookies.containsKey(name)) {
                manager.setCookie(target, "$name=; Domain=.bilibili.com; Path=/; Max-Age=0")
            }
        }
        manager.flush()
    }
}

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
internal suspend fun syncBilibiliLoginCookies(context: Context) {
    cookieSyncLock.withLock {
        val cookies = withContext(Dispatchers.IO) {
            requireNotNull(context.contentResolver.call(
                WebHostBridgeProvider.uri(context),
                WebHostBridgeProvider.READ_COOKIES,
                null,
                null,
            ))
        }
        withContext(Dispatchers.Main) {
            val manager = CookieManager.getInstance()
            manager.setAcceptCookie(true)
            val headers = buildList {
                for (name in cookies.keySet()) {
                    val value = cookies.getString(name) ?: continue
                    buildBilibiliWebCookie(name, value)?.let { add(it) }
                }
                for (name in WEB_LOGIN_COOKIE_NAMES) {
                    if (cookies.getString(name).isNullOrBlank()) {
                        buildExpiredBilibiliWebCookie(name)?.let { add(it) }
                    }
                }
            }
            writeCookiesAndAwait(manager, headers)
        }
        withContext(Dispatchers.IO) {
            CookieManager.getInstance().flush()
        }
    }
}

internal suspend fun writeCookiesAndAwait(manager: CookieManager, headers: List<String>): Boolean {
    if (headers.isEmpty()) return false
    return withTimeoutOrNull(2_000L) {
        coroutineScope {
            headers.map { header ->
                async {
                    suspendCancellableCoroutine<Boolean> { continuation ->
                        manager.setCookie(BILIBILI_WEB_COOKIE_TARGET, header) { accepted ->
                            if (continuation.isActive) continuation.resume(accepted)
                        }
                    }
                }
            }.awaitAll().all { it }
        }
    } ?: false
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
private val WEB_LOGIN_COOKIE_NAMES = setOf(
    "SESSDATA", "bili_jct", "DedeUserID", "DedeUserID__ckMd5", "sid",
    "ac_time_value", "buvid3", "buvid4",
)
