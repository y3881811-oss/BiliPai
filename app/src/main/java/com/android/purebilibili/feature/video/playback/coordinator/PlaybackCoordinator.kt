package com.android.purebilibili.feature.video.playback.coordinator

import com.android.purebilibili.core.store.PlaybackCompletionBehavior
import com.android.purebilibili.data.model.response.ViewInfo
import com.android.purebilibili.feature.video.playback.session.PlaybackSessionStore
import com.android.purebilibili.feature.video.policy.ResumePlaybackSuggestion
import com.android.purebilibili.feature.video.policy.resolveResumePlaybackPromptKey
import com.android.purebilibili.feature.video.policy.resolveResumePlaybackSuggestion
import com.android.purebilibili.feature.video.policy.shouldShowResumePlaybackPrompt
import com.android.purebilibili.feature.video.viewmodel.PlaybackEndAction
import com.android.purebilibili.feature.video.viewmodel.resolvePlaybackEndAction

internal class PlaybackCoordinator(
    private val sessionStore: PlaybackSessionStore
) {

    fun resolvePlaybackEnded(
        behavior: PlaybackCompletionBehavior,
        autoPlayEnabled: Boolean,
        isExternalPlaylist: Boolean,
        externalPlaylistAutoContinueEnabled: Boolean,
        hasNextPage: Boolean,
        hasNextSeasonEpisode: Boolean
    ): PlaybackEndAction {
        val action = resolvePlaybackEndAction(
            behavior = behavior,
            autoPlayEnabled = autoPlayEnabled,
            isExternalPlaylist = isExternalPlaylist,
            externalPlaylistAutoContinueEnabled = externalPlaylistAutoContinueEnabled,
            hasNextPage = hasNextPage,
            hasNextSeasonEpisode = hasNextSeasonEpisode
        )
        sessionStore.recordCompletionAction(action)
        return action
    }

    /** 执行播完策略动作，返回是否触发了继续播放或重播。 */
    fun executePlaybackEndAction(
        action: PlaybackEndAction,
        repeatCurrent: () -> Unit,
        playNextInOrder: (ignoreSavedProgress: Boolean, autoPlay: Boolean) -> Boolean,
        playNextFromPlaylistLoop: (ignoreSavedProgress: Boolean, autoPlay: Boolean) -> Boolean,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        autoContinue: (ignoreSavedProgress: Boolean, autoPlay: Boolean) -> Unit
=======
        autoContinue: (ignoreSavedProgress: Boolean, autoPlay: Boolean) -> Boolean
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        autoContinue: (ignoreSavedProgress: Boolean, autoPlay: Boolean) -> Boolean
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        autoContinue: (ignoreSavedProgress: Boolean, autoPlay: Boolean) -> Boolean
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        autoContinue: (ignoreSavedProgress: Boolean, autoPlay: Boolean) -> Boolean
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        autoContinue: (ignoreSavedProgress: Boolean, autoPlay: Boolean) -> Boolean
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        autoContinue: (ignoreSavedProgress: Boolean, autoPlay: Boolean) -> Boolean
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        autoContinue: (ignoreSavedProgress: Boolean, autoPlay: Boolean) -> Boolean
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    ): Boolean {
        return when (action) {
            PlaybackEndAction.STOP -> false
            PlaybackEndAction.REPEAT_CURRENT -> {
                repeatCurrent()
                true
            }
            PlaybackEndAction.PLAY_NEXT_IN_PLAYLIST -> playNextInOrder(true, true)
            PlaybackEndAction.PLAY_NEXT_IN_PLAYLIST_LOOP -> playNextFromPlaylistLoop(true, true)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            PlaybackEndAction.AUTO_CONTINUE -> {
                autoContinue(true, true)
                true
            }
=======
            PlaybackEndAction.AUTO_CONTINUE -> autoContinue(true, true)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
            PlaybackEndAction.AUTO_CONTINUE -> autoContinue(true, true)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            PlaybackEndAction.AUTO_CONTINUE -> autoContinue(true, true)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            PlaybackEndAction.AUTO_CONTINUE -> autoContinue(true, true)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            PlaybackEndAction.AUTO_CONTINUE -> autoContinue(true, true)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            PlaybackEndAction.AUTO_CONTINUE -> autoContinue(true, true)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            PlaybackEndAction.AUTO_CONTINUE -> autoContinue(true, true)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        }
    }

    fun refreshResumeSuggestion(
        requestCid: Long,
        loadedInfo: ViewInfo,
        promptEnabled: Boolean,
        hasPromptedBefore: (String) -> Boolean,
        markPromptShown: (String) -> Unit,
        progressLookup: (String, Long) -> Long
    ): ResumePlaybackSuggestion? {
        val suggestion = resolveResumePlaybackSuggestion(
            requestCid = requestCid,
            loadedInfo = loadedInfo,
            progressLookup = progressLookup
        )
        val shouldShowPrompt = shouldShowResumePlaybackPrompt(
            suggestion = suggestion,
            promptEnabled = promptEnabled,
            hasPromptedBefore = hasPromptedBefore
        )
        val sessionSuggestion = if (shouldShowPrompt) suggestion else null
        if (shouldShowPrompt && suggestion != null) {
            markPromptShown(resolveResumePlaybackPromptKey(suggestion))
        }
        sessionStore.setResumeSuggestion(sessionSuggestion)
        return sessionSuggestion
    }

    fun dismissResumeSuggestion() {
        sessionStore.clearResumeSuggestion()
    }

    fun consumeResumeSuggestion(): ResumePlaybackSuggestion? {
        return sessionStore.consumeResumeSuggestion()
    }
}
