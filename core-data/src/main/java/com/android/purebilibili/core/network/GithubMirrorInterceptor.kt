package com.android.purebilibili.core.network

import com.android.purebilibili.core.network.policy.GithubMirrorSettings
import com.android.purebilibili.core.network.policy.resolveGithubMirrorUrl
import com.android.purebilibili.core.store.GithubMirrorStore
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import okhttp3.Interceptor
import okhttp3.Response
import java.io.IOException

/**
 * Rewrites eligible public GitHub resource GET/HEAD requests to the configured mirror
 * when global GitHub mirroring is enabled, falling back directly to the original URL
 * on network errors or unsuccessful HTTP responses.
 */
class GithubMirrorInterceptor(
    private val settingsProvider: () -> GithubMirrorSettings = GithubMirrorStore::getSync,
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val original = chain.request()
        if (original.method != "GET" && original.method != "HEAD") {
            return chain.proceed(original)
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
        val host = original.url.host
        if (!host.equals("raw.githubusercontent.com", ignoreCase = true) &&
            !host.equals("gist.githubusercontent.com", ignoreCase = true) &&
            !host.equals("github.com", ignoreCase = true)
        ) {
            return chain.proceed(original)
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
        if (original.header("Authorization") != null || original.header("Cookie") != null) {
            return chain.proceed(original)
        }
        val mirrorUrl = resolveGithubMirrorUrl(settingsProvider(), original.url.toString())
            ?: return chain.proceed(original)
        val mirrorHttpUrl = mirrorUrl.toHttpUrlOrNull() ?: return chain.proceed(original)
        val mirroredRequest = original.newBuilder()
            .url(mirrorHttpUrl)
            .removeHeader("Authorization")
            .removeHeader("Cookie")
            .build()

        val mirrorResponse = try {
            chain.proceed(mirroredRequest)
        } catch (error: IOException) {
            if (chain.call().isCanceled()) throw error
            CoreDataLog.w("GithubMirror", "Mirror request failed (${mirrorHttpUrl.host}), falling back to GitHub: ${error.message}")
            return chain.proceed(original)
        }

        if (mirrorResponse.isSuccessful || mirrorResponse.code == 304) {
            return mirrorResponse
        }

        val failedCode = mirrorResponse.code
        mirrorResponse.close()
        CoreDataLog.w("GithubMirror", "Mirror returned HTTP $failedCode (${mirrorHttpUrl.host}), falling back to GitHub")
        return chain.proceed(original)
    }
}
