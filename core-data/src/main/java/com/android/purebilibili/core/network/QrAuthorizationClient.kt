package com.android.purebilibili.core.network

import java.io.IOException
import java.security.KeyStore
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import javax.net.ssl.HostnameVerifier
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import javax.net.ssl.HostnameVerifier
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import javax.net.ssl.HostnameVerifier
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import javax.net.ssl.HostnameVerifier
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import javax.net.ssl.HostnameVerifier
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import javax.net.ssl.HostnameVerifier
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManagerFactory
import javax.net.ssl.X509TrustManager
import okhttp3.OkHttpClient
import com.android.purebilibili.data.core.R
import com.android.purebilibili.core.util.coreDataLocalizedString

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
private val defaultStrictHostnameVerifier: HostnameVerifier by lazy {
    OkHttpClient.Builder().build().hostnameVerifier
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
/** Authorization must not inherit the general client's Debug trust-all configuration. */
fun createQrAuthorizationClient(base: OkHttpClient): OkHttpClient {
    val factory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm())
    factory.init(null as KeyStore?)
    val trustManager = factory.trustManagers.filterIsInstance<X509TrustManager>().single()
    val context = SSLContext.getInstance("TLS").apply { init(null, arrayOf(trustManager), null) }
    return base.newBuilder()
        .sslSocketFactory(context.socketFactory, trustManager)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        .hostnameVerifier(OkHttpClient().hostnameVerifier)
=======
        .hostnameVerifier(defaultStrictHostnameVerifier)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        .hostnameVerifier(defaultStrictHostnameVerifier)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        .hostnameVerifier(defaultStrictHostnameVerifier)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        .hostnameVerifier(defaultStrictHostnameVerifier)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        .hostnameVerifier(defaultStrictHostnameVerifier)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        .hostnameVerifier(defaultStrictHostnameVerifier)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        .retryOnConnectionFailure(false)
        .followRedirects(false)
        .followSslRedirects(false)
        .addInterceptor { chain ->
            val url = chain.request().url
            val allowed = url.isHttps && url.port == 443 && when (url.host) {
                "api.bilibili.com" -> url.encodedPath == "/x/web-interface/nav"
                "passport.bilibili.com" -> url.encodedPath in setOf(
                    "/x/passport-login/web/qrcode/check",
                    "/x/passport-login/web/qrcode/scene",
                    "/x/passport-login/web/qrcode/confirm",
                    "/x/passport-tv-login/h5/qrcode/confirm",
                )
                else -> false
            }
            if (!allowed) throw IOException(coreDataLocalizedString(R.string.cd_qr_auth_unsupported, "扫码授权请求地址不受支持"))
            chain.proceed(chain.request())
        }
        .build()
}
