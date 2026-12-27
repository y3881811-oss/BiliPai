package com.android.purebilibili.core.store

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.mutablePreferencesOf
import com.android.purebilibili.core.store.home.DynamicSettingsStore
import com.android.purebilibili.core.store.home.dynamicCommentPreviewVisiblePreferencesKey
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.store.home.dynamicUpUpdateRedDotVisiblePreferencesKey
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.store.home.dynamicUpUpdateRedDotVisiblePreferencesKey
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.store.home.dynamicUpUpdateRedDotVisiblePreferencesKey
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.store.home.dynamicUpUpdateRedDotVisiblePreferencesKey
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.store.home.dynamicUpListRedDotSinkPreferencesKey
import com.android.purebilibili.core.store.home.dynamicUpUpdateRedDotVisiblePreferencesKey
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.store.home.dynamicUpListRedDotSinkPreferencesKey
import com.android.purebilibili.core.store.home.dynamicUpUpdateRedDotVisiblePreferencesKey
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class DynamicSettingsStoreTest {
    @Test
    fun commentPreviewDefaultsToHidden() {
        assertFalse(DynamicSettingsStore.resolveCommentPreviewVisible(mutablePreferencesOf()))
    }

    @Test
    fun unrelatedExistingPreferencesKeepCommentPreviewHidden() {
        val preferences = mutablePreferencesOf(
            booleanPreferencesKey("dynamic_image_preview_text_visible") to true,
        )

        assertFalse(DynamicSettingsStore.resolveCommentPreviewVisible(preferences))
    }

    @Test
    fun savedCommentPreviewChoiceIsRespected() {
        assertTrue(
            DynamicSettingsStore.resolveCommentPreviewVisible(
                mutablePreferencesOf(dynamicCommentPreviewVisiblePreferencesKey to true),
            ),
        )
        assertFalse(
            DynamicSettingsStore.resolveCommentPreviewVisible(
                mutablePreferencesOf(dynamicCommentPreviewVisiblePreferencesKey to false),
            ),
        )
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

    @Test
    fun upUpdateRedDotDefaultsToVisible() {
        assertTrue(DynamicSettingsStore.resolveUpUpdateRedDotVisible(mutablePreferencesOf()))
        val unrelated = mutablePreferencesOf(
            booleanPreferencesKey("dynamic_up_list_visible") to false,
        )
        assertTrue(DynamicSettingsStore.resolveUpUpdateRedDotVisible(unrelated))
    }

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    fun upListRedDotSinkDefaultsToDisabled() {
        assertFalse(DynamicSettingsStore.resolveUpListRedDotSink(mutablePreferencesOf()))
    }

    @Test
    fun savedUpListRedDotSinkChoiceIsRespected() {
        assertTrue(
            DynamicSettingsStore.resolveUpListRedDotSink(
                mutablePreferencesOf(dynamicUpListRedDotSinkPreferencesKey to true),
            ),
        )
        assertFalse(
            DynamicSettingsStore.resolveUpListRedDotSink(
                mutablePreferencesOf(dynamicUpListRedDotSinkPreferencesKey to false),
            ),
        )
    }

    @Test
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    fun savedUpUpdateRedDotChoiceIsRespected() {
        assertFalse(
            DynamicSettingsStore.resolveUpUpdateRedDotVisible(
                mutablePreferencesOf(dynamicUpUpdateRedDotVisiblePreferencesKey to false),
            ),
        )
        assertTrue(
            DynamicSettingsStore.resolveUpUpdateRedDotVisible(
                mutablePreferencesOf(dynamicUpUpdateRedDotVisiblePreferencesKey to true),
            ),
        )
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
}
