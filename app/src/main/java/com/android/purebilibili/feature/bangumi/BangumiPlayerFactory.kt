@file:androidx.annotation.OptIn(androidx.media3.common.util.UnstableApi::class)

package com.android.purebilibili.feature.bangumi

import android.content.Context
import android.os.Looper
import androidx.media3.exoplayer.ExoPlayer
import com.android.purebilibili.core.player.createAppAudioRenderersFactory
import com.android.purebilibili.core.player.withAppVideoDecoderDiagnostics
import com.android.purebilibili.core.player.withAppVideoDecoderPreference
import com.android.purebilibili.core.player.withDynamicScheduling
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.feature.video.state.applyAppPlaybackDefaults
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
import com.android.purebilibili.feature.video.state.applyAppPlaybackDefaults
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.feature.video.state.applyAppPlaybackDefaults
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.feature.video.state.applyAppPlaybackDefaults
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.feature.video.state.applyAppPlaybackDefaults
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.feature.video.state.applyAppPlaybackDefaults
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.feature.video.state.applyAppPlaybackDefaults
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.feature.video.state.createVideoLoadControl

/** 播放器构造与页面绑定分离；构造可放到后台，绑定和起播仍在主线程。 */
internal fun buildBangumiPlayer(context: Context): ExoPlayer =
    ExoPlayer.Builder(context)
        .setLooper(Looper.getMainLooper())
        .setLoadControl(createVideoLoadControl(context))
        .setRenderersFactory(
            createAppAudioRenderersFactory(context)
                .setExtensionRendererMode(
                    androidx.media3.exoplayer.DefaultRenderersFactory.EXTENSION_RENDERER_MODE_ON
                )
                .withAppVideoDecoderPreference(context)
        )
        .withDynamicScheduling()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        .applyAppPlaybackDefaults(context)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        .applyAppPlaybackDefaults(context)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        .applyAppPlaybackDefaults(context)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        .applyAppPlaybackDefaults(context)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        .applyAppPlaybackDefaults(context)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        .applyAppPlaybackDefaults(context)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        .applyAppPlaybackDefaults(context)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        .build()

/** 播放器实例创建完成后回到主线程再挂诊断。 */
internal fun ExoPlayer.applyBangumiPlayerDefaults(context: Context): ExoPlayer =
    withAppVideoDecoderDiagnostics(context)
