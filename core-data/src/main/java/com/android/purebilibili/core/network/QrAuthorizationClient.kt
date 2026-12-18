package com.android.purebilibili.core.network

import java.io.IOException
import java.security.KeyStore
<<<<<<< HEAD
=======
import javax.net.ssl.HostnameVerifier
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManagerFactory
import javax.net.ssl.X509TrustManager
import okhttp3.OkHttpClient
import com.android.purebilibili.data.core.R
import com.android.purebilibili.core.util.coreDataLocalizedString

<<<<<<< HEAD
=======
private val defaultStrictHostnameVerifier: HostnameVerifier by lazy {
    OkHttpClient.Builder().build().hostnameVerifier
}

>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
/** Authorization must not inherit the general client's Debug trust-all configuration. */
fun createQrAuthorizationClient(base: OkHttpClient): OkHttpClient {
    val factory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm())
    factory.init(null as KeyStore?)
    val trustManager = factory.trustManagers.filterIsInstance<X509TrustManager>().single()
    val context = SSLContext.getInstance("TLS").apply { init(null, arrayOf(trustManager), null) }
    return base.newBuilder()
        .sslSocketFactory(context.socketFactory, trustManager)
<<<<<<< HEAD
        .hostnameVerifier(OkHttpClient().hostnameVerifier)
=======
        .hostnameVerifier(defaultStrictHostnameVerifier)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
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
