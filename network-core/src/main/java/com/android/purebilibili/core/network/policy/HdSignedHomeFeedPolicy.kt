package com.android.purebilibili.core.network.policy

private const val APP_FEED_HOST = "app.bilibili.com"
private const val APP_FEED_PATH = "/x/v2/feed/index"

/** 使用 HD 签名的手机推荐请求标识。 */
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
const val HD_SIGNED_HOME_FEED_MOBI_APP = "android_i"
=======
const val HD_SIGNED_HOME_FEED_MOBI_APP = "android_hd"
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
const val HD_SIGNED_HOME_FEED_MOBI_APP = "android_hd"
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
const val HD_SIGNED_HOME_FEED_MOBI_APP = "android_hd"
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
const val HD_SIGNED_HOME_FEED_MOBI_APP = "android_hd"
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
const val HD_SIGNED_HOME_FEED_MOBI_APP = "android_hd"
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
const val HD_SIGNED_HOME_FEED_MOBI_APP = "android_hd"
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

/** 仅给对应的首页推荐请求注入这套客户端与账号请求头。 */
fun isHdSignedHomeFeedRequest(
    host: String,
    encodedPath: String,
    mobiApp: String?
): Boolean {
    return host == APP_FEED_HOST &&
        encodedPath == APP_FEED_PATH &&
        mobiApp == HD_SIGNED_HOME_FEED_MOBI_APP
}
