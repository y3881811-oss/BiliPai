package com.android.purebilibili.feature.privacy
import com.android.purebilibili.R
import com.android.purebilibili.core.util.localizedString

data class PrivacyNavigationTarget(
    val routeBase: String,
    val seasonSeriesType: String? = null
)

enum class PrivacyAuthenticationReason(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val title: String,
    val subtitle: String
) {
    OPEN_PRIVACY_CONTENT(
        title = localizedString(R.string.w15_priv_title, "解锁隐私内容"),
        subtitle = localizedString(R.string.w15_priv_sub, "使用指纹、人脸或锁屏密码继续")
    )
=======
=======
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
    private val titleRes: Int,
    private val defaultTitle: String,
    private val subtitleRes: Int,
    private val defaultSubtitle: String,
) {
    OPEN_PRIVACY_CONTENT(
        titleRes = R.string.w15_priv_title,
        defaultTitle = "解锁隐私内容",
        subtitleRes = R.string.w15_priv_sub,
        defaultSubtitle = "使用指纹、人脸或锁屏密码继续",
    ),
    CHANGE_PRIVACY_LOCK(
        titleRes = R.string.privacy_lock_change_title,
        defaultTitle = "更改隐私验证设置",
        subtitleRes = R.string.w15_priv_sub,
        defaultSubtitle = "使用指纹、人脸或锁屏密码继续",
    );

    val title: String get() = localizedString(titleRes, defaultTitle)
    val subtitle: String get() = localizedString(subtitleRes, defaultSubtitle)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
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
}

data class PrivacyAuthenticationRequest(
    val reason: PrivacyAuthenticationReason
)

sealed interface PrivacyAuthenticationResult {
    data object Success : PrivacyAuthenticationResult
    data class Failure(val message: String) : PrivacyAuthenticationResult
}

internal fun shouldRequirePrivacyAuthentication(
    privacyAuthenticationEnabled: Boolean,
    privacySessionUnlocked: Boolean,
    target: PrivacyNavigationTarget
): Boolean {
    return privacyAuthenticationEnabled &&
        !privacySessionUnlocked &&
        isPrivacyProtectedNavigationTarget(target)
}

internal fun isPrivacyProtectedNavigationTarget(target: PrivacyNavigationTarget): Boolean {
    return when (target.routeBase) {
        "search",
        "search_trending",
        "history",
        "favorite",
        "watch_later",
        "download_list",
        "offline_video",
        "inbox",
        "message/reply_me",
        "message/at_me",
        "message/like_me",
        "message/system_notice",
        "chat" -> true
        "season_series_detail" -> target.seasonSeriesType == "favorite" ||
            target.seasonSeriesType == "favorite_season"
        else -> false
    }
}
