@file:androidx.annotation.OptIn(androidx.media3.common.util.UnstableApi::class)

package com.android.purebilibili.core.player

import android.content.Context
import androidx.media3.exoplayer.DefaultRenderersFactory
import com.android.purebilibili.core.store.PlayerSettingsCache

<<<<<<< HEAD
<<<<<<< HEAD
/** 新建视频播放器读取当前偏好；复用中的播放器不重建，下次创建时生效。 */
internal fun DefaultRenderersFactory.withAppVideoDecoderPreference(context: Context): DefaultRenderersFactory =
    withVideoDecoderPreference(PlayerSettingsCache.isHwDecodeEnabled(context))

/** 在播放器创建时记住偏好；以后设置变更不改写当前实例的诊断。 */
internal fun androidx.media3.exoplayer.ExoPlayer.withAppVideoDecoderDiagnostics(context: Context): androidx.media3.exoplayer.ExoPlayer =
    VideoDecoderDiagnostics.attach(this, PlayerSettingsCache.isHwDecodeEnabled(context), context)
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
/** 每次选择解码器时读取当前偏好，设置变更后下次初始化解码器即生效。 */
internal fun DefaultRenderersFactory.withAppVideoDecoderPreference(context: Context): DefaultRenderersFactory {
    val appContext = context.applicationContext
    return withVideoDecoderPreference { PlayerSettingsCache.isHwDecodeEnabled(appContext) }
}

/** 诊断在解码器初始化时读取当前偏好，与实际选择保持一致。 */
internal fun androidx.media3.exoplayer.ExoPlayer.withAppVideoDecoderDiagnostics(context: Context): androidx.media3.exoplayer.ExoPlayer {
    val appContext = context.applicationContext
    return VideoDecoderDiagnostics.attach(this, { PlayerSettingsCache.isHwDecodeEnabled(appContext) }, appContext)
}
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
