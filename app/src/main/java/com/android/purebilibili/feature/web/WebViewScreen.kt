package com.android.purebilibili.feature.web

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.LocalActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import kotlinx.coroutines.flow.first
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import kotlinx.coroutines.flow.first
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import kotlinx.coroutines.flow.first
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import kotlinx.coroutines.flow.first
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import kotlinx.coroutines.flow.first
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import kotlinx.coroutines.flow.first
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import java.util.WeakHashMap
import com.android.purebilibili.R
import com.android.purebilibili.core.theme.AppUiStyle
import com.android.purebilibili.core.theme.LocalAppUiStyle
import com.android.purebilibili.core.ui.AppContentColors
import com.android.purebilibili.core.ui.AppHapticScene
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.ui.components.AppTextButton
import com.android.purebilibili.core.ui.AppStatusPillBus
import com.android.purebilibili.core.ui.AppSurfaceTokens
import com.android.purebilibili.core.ui.LocalAppPhosphorDrawableResolver
import com.android.purebilibili.core.ui.LocalAppThemeConfig
import com.android.purebilibili.core.ui.isAppInDarkTheme
import com.android.purebilibili.feature.web.IsolatedWebBrowserActivity.Companion.EXTRA_ACCENT_COLOR
import com.android.purebilibili.feature.web.IsolatedWebBrowserActivity.Companion.EXTRA_BACK_ICON
import com.android.purebilibili.feature.web.IsolatedWebBrowserActivity.Companion.EXTRA_DARK_THEME
import com.android.purebilibili.feature.web.IsolatedWebBrowserActivity.Companion.EXTRA_EXTRA_ACTION_LABEL
import com.android.purebilibili.feature.web.IsolatedWebBrowserActivity.Companion.EXTRA_GLASS
import com.android.purebilibili.feature.web.IsolatedWebBrowserActivity.Companion.EXTRA_SCROLL_HAPTIC
import com.android.purebilibili.feature.web.IsolatedWebBrowserActivity.Companion.EXTRA_HANDLER_FLAGS
import com.android.purebilibili.feature.web.IsolatedWebBrowserActivity.Companion.EXTRA_HISTORY
import com.android.purebilibili.feature.web.IsolatedWebBrowserActivity.Companion.EXTRA_KEEP_HISTORY
import com.android.purebilibili.feature.web.IsolatedWebBrowserActivity.Companion.EXTRA_MIUIX
import com.android.purebilibili.feature.web.IsolatedWebBrowserActivity.Companion.EXTRA_MOBILE_UA
import com.android.purebilibili.feature.web.IsolatedWebBrowserActivity.Companion.EXTRA_RESUME_URL
import com.android.purebilibili.feature.web.IsolatedWebBrowserActivity.Companion.EXTRA_SHEET_HEIGHT
import com.android.purebilibili.feature.web.IsolatedWebBrowserActivity.Companion.EXTRA_SURFACE_COLOR
import com.android.purebilibili.feature.web.IsolatedWebBrowserActivity.Companion.EXTRA_TEXT_COLOR
import com.android.purebilibili.feature.web.IsolatedWebBrowserActivity.Companion.EXTRA_TITLE
import com.android.purebilibili.feature.web.IsolatedWebBrowserActivity.Companion.EXTRA_URL

/** Launches official H5 pages in :web and returns native link actions to their source entry. */
@Composable
fun WebViewScreen(
    url: String,
    title: String? = null,
    onBack: () -> Unit,
    mobileUserAgent: Boolean = false,
    onVideoClick: ((bvid: String) -> Unit)? = null,
    onSpaceClick: ((mid: Long) -> Unit)? = null,
    onLiveClick: ((roomId: Long) -> Unit)? = null,
    onDynamicClick: ((dynamicId: String) -> Unit)? = null,
    onBangumiClick: ((seasonId: Long, epId: Long, mediaId: Long) -> Unit)? = null,
    onMusicClick: ((musicId: String) -> Unit)? = null,
    onMatchClick: ((contestId: Long) -> Unit)? = null,
    onArticleCollectionClick: ((collectionId: Long) -> Unit)? = null,
    onNativeLink: ((url: String) -> Unit)? = null,
    extraActionLabel: String? = null,
    onExtraAction: (() -> Unit)? = null,
    active: Boolean = true,
    keepHistoryOnNativeLink: Boolean = false,
    sheetHeightFraction: Float? = null,
) {
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    val currentOnBack by rememberUpdatedState(onBack)
    if (remember(url) { shouldOpenWebUrlExternally(url) }) {
        val externalOpenGate = remember(url) { LinkOpenGate() }
        LaunchedEffect(url, active) {
            if (!active || !externalOpenGate.tryAcquire(android.os.SystemClock.elapsedRealtime())) {
                return@LaunchedEffect
            }
            try {
                uriHandler.openUri(url.trim())
            } catch (_: IllegalArgumentException) {
                externalOpenGate.release()
                AppStatusPillBus.showOrToast(context, context.getString(R.string.w15_web_no_app))
            }
            currentOnBack()
        }
        return
    }

    key(url) {
        val sheetHost = LocalActivity.current.takeIf { sheetHeightFraction != null }
        val sheetToken = remember { Any() }
        var launched by rememberSaveable { mutableStateOf(false) }
        var history by rememberSaveable { mutableStateOf<Bundle?>(null) }
        var resumeUrl by rememberSaveable { mutableStateOf<String?>(null) }
        var launchRequest by remember { mutableIntStateOf(0) }
        val lifecycle = LocalLifecycleOwner.current.lifecycle
        DisposableEffect(lifecycle, active, resumeUrl) {
            var observer: LifecycleEventObserver? = null
            if (active && resumeUrl != null) {
                // A native link can open playback in a separate Activity without changing this stack.
                var stopped = false
                val activeObserver = LifecycleEventObserver { _, event ->
                    if (event == Lifecycle.Event.ON_STOP && !launched) stopped = true
                    if (event == Lifecycle.Event.ON_START && stopped) {
                        stopped = false
                        launchRequest++
                    }
                }
                observer = activeObserver
                lifecycle.addObserver(activeObserver)
            }
            onDispose { observer?.let(lifecycle::removeObserver) }
        }
        DisposableEffect(sheetHost) {
            if (sheetHost != null && launched) WebSheetWindows.add(sheetHost, sheetToken)
            onDispose { if (sheetHost != null) WebSheetWindows.remove(sheetHost, sheetToken) }
        }
        val launcher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (sheetHost != null) WebSheetWindows.remove(sheetHost, sheetToken)
            launched = false
            if (!active) return@rememberLauncherForActivityResult
            val data = result.data
            if (result.resultCode != Activity.RESULT_OK || data == null) {
                currentOnBack()
                return@rememberLauncherForActivityResult
            }
            history = data.getBundleExtra(EXTRA_HISTORY)
            resumeUrl = data.getStringExtra(EXTRA_RESUME_URL)
            val value = data.getStringExtra(IsolatedWebBrowserActivity.KEY_STRING_1).orEmpty()
            val id = data.getLongExtra(IsolatedWebBrowserActivity.KEY_LONG_1, 0L)
            when (data.getIntExtra(IsolatedWebBrowserActivity.KEY_ACTION, 0)) {
                IsolatedWebBrowserActivity.ACTION_EXTRA -> onExtraAction?.invoke()
                IsolatedWebBrowserActivity.ACTION_VIDEO -> onVideoClick?.invoke(value)
                IsolatedWebBrowserActivity.ACTION_SPACE -> onSpaceClick?.invoke(id)
                IsolatedWebBrowserActivity.ACTION_LIVE -> onLiveClick?.invoke(id)
                IsolatedWebBrowserActivity.ACTION_DYNAMIC -> onDynamicClick?.invoke(value)
                IsolatedWebBrowserActivity.ACTION_BANGUMI -> onBangumiClick?.invoke(
                    id,
                    data.getLongExtra(IsolatedWebBrowserActivity.KEY_LONG_2, 0L),
                    data.getLongExtra(IsolatedWebBrowserActivity.KEY_LONG_3, 0L),
                )
                IsolatedWebBrowserActivity.ACTION_MUSIC -> onMusicClick?.invoke(value)
                IsolatedWebBrowserActivity.ACTION_MATCH -> onMatchClick?.invoke(id)
                IsolatedWebBrowserActivity.ACTION_ARTICLE_COLLECTION -> onArticleCollectionClick?.invoke(id)
                IsolatedWebBrowserActivity.ACTION_NATIVE_LINK -> onNativeLink?.invoke(value)
                else -> currentOnBack()
            }
        }

        val darkTheme = isAppInDarkTheme()
        val miuix = LocalAppUiStyle.current == AppUiStyle.MIUIX
        val theme = LocalAppThemeConfig.current
        val glass = if (sheetHeightFraction == null) theme.liquidGlassEnabled else theme.popupGlassEnabled
        val surface = AppSurfaceTokens.surface()
        val text = AppContentColors.primaryText()
        val accent = AppContentColors.link()
        val backIcon = LocalAppPhosphorDrawableResolver.current?.invoke("ArrowBack", false)
            ?: R.drawable.ms_arrow_back_24

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        LaunchedEffect(active, launchRequest) {
            if (!active || launched) return@LaunchedEffect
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
        val annualReport = isAnnualReportUrl(url)
        val transition = com.android.purebilibili.core.ui.LocalVideoDetailNavigationTransitionScope.current
        LaunchedEffect(active, launchRequest) {
            if (!active || launched) return@LaunchedEffect
            if (annualReport && transition != null) {
                androidx.compose.runtime.snapshotFlow { transition.isRunning }.first { !it }
                if (transition.isRemoving) return@LaunchedEffect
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
            val component = if (sheetHeightFraction == null) {
                IsolatedWebBrowserActivity::class.java
            } else IsolatedWebSheetActivity::class.java
            val handlerFlags = IsolatedWebBrowserActivity.handlerFlags(
                video = onVideoClick != null,
                space = onSpaceClick != null,
                live = onLiveClick != null,
                dynamicVideo = onDynamicClick != null,
                bangumi = onBangumiClick != null,
                music = onMusicClick != null,
                match = onMatchClick != null,
                collection = onArticleCollectionClick != null,
                nativeLink = onNativeLink != null,
                extra = onExtraAction != null && !extraActionLabel.isNullOrBlank()
            )
            val intent = Intent(context, component).apply {
                putExtra(EXTRA_URL, url)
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
                if (annualReport) {
                    val session = com.android.purebilibili.core.store.TokenManager.accountIdentity.value
                    putExtra(WebHostBridgeProvider.REPORT_MID, session.mid ?: 0L)
                    putExtra(WebHostBridgeProvider.REPORT_GENERATION, session.generation)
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
                putExtra(EXTRA_TITLE, title)
                putExtra(EXTRA_MOBILE_UA, mobileUserAgent)
                putExtra(EXTRA_DARK_THEME, darkTheme)
                putExtra(EXTRA_MIUIX, miuix)
                putExtra(EXTRA_SURFACE_COLOR, surface.toArgb())
                putExtra(EXTRA_TEXT_COLOR, text.toArgb())
                putExtra(EXTRA_ACCENT_COLOR, accent.toArgb())
                putExtra(EXTRA_BACK_ICON, backIcon)
                putExtra(EXTRA_GLASS, glass)
                putExtra(EXTRA_SCROLL_HAPTIC, theme.hapticFeedbackEnabled && theme.hapticSettings.isEnabled(AppHapticScene.REFRESH))
                putExtra(EXTRA_SHEET_HEIGHT, sheetHeightFraction ?: 1f)
                putExtra(EXTRA_EXTRA_ACTION_LABEL, extraActionLabel)
                putExtra(EXTRA_KEEP_HISTORY, keepHistoryOnNativeLink)
                putExtra(EXTRA_HISTORY, history)
                putExtra(EXTRA_RESUME_URL, resumeUrl)
                putExtra(EXTRA_HANDLER_FLAGS, handlerFlags)
                addFlags(Intent.FLAG_ACTIVITY_NO_USER_ACTION)
            }
            launched = true
            if (sheetHost != null) WebSheetWindows.add(sheetHost, sheetToken)
            try {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                launcher.launch(intent)
=======
                if (annualReport) {
                    launcher.launch(intent, androidx.core.app.ActivityOptionsCompat.makeCustomAnimation(context, 0, 0))
                } else launcher.launch(intent)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                if (annualReport) {
                    launcher.launch(intent, androidx.core.app.ActivityOptionsCompat.makeCustomAnimation(context, 0, 0))
                } else launcher.launch(intent)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                if (annualReport) {
                    launcher.launch(intent, androidx.core.app.ActivityOptionsCompat.makeCustomAnimation(context, 0, 0))
                } else launcher.launch(intent)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                if (annualReport) {
                    launcher.launch(intent, androidx.core.app.ActivityOptionsCompat.makeCustomAnimation(context, 0, 0))
                } else launcher.launch(intent)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                if (annualReport) {
                    launcher.launch(intent, androidx.core.app.ActivityOptionsCompat.makeCustomAnimation(context, 0, 0))
                } else launcher.launch(intent)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                if (annualReport) {
                    launcher.launch(intent, androidx.core.app.ActivityOptionsCompat.makeCustomAnimation(context, 0, 0))
                } else launcher.launch(intent)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            } catch (_: android.content.ActivityNotFoundException) {
                if (sheetHost != null) WebSheetWindows.remove(sheetHost, sheetToken)
                launched = false
                AppStatusPillBus.showOrToast(context, context.getString(R.string.w15_web_no_app))
                currentOnBack()
            }
        }

        if (sheetHeightFraction == null) {
            Box(Modifier.fillMaxSize().background(surface), contentAlignment = Alignment.Center) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                if (annualReport) AppText(stringResource(R.string.annual_report_title), color = text)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                if (annualReport) AppText(stringResource(R.string.annual_report_title), color = text)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                if (annualReport) AppText(stringResource(R.string.annual_report_title), color = text)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                if (annualReport) AppText(stringResource(R.string.annual_report_title), color = text)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                if (annualReport) AppText(stringResource(R.string.annual_report_title), color = text)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                if (annualReport) AppText(stringResource(R.string.annual_report_title), color = text)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                if (active && !launched && resumeUrl != null) {
                    AppTextButton(onClick = { launchRequest++ }) {
                        AppText(stringResource(R.string.w15_web_open_orig))
                    }
                }
            }
        }
    }
}

// A translucent web sheet leaves its source player visible until the source Activity stops.
internal object WebSheetWindows {
    private val windows = WeakHashMap<Activity, MutableSet<Any>>()

    fun add(activity: Activity, token: Any) {
        windows.getOrPut(activity) { mutableSetOf() }.add(token)
    }

    fun remove(activity: Activity, token: Any) {
        val tokens = windows[activity] ?: return
        tokens.remove(token)
        if (tokens.isEmpty()) windows.remove(activity)
    }

    fun contains(activity: Activity?): Boolean = activity != null && activity in windows
}
