package com.android.purebilibili.core.store

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.mutablePreferencesOf
import com.android.purebilibili.core.store.home.DynamicSettingsStore
import com.android.purebilibili.core.store.home.dynamicCommentPreviewVisiblePreferencesKey
<<<<<<< HEAD
=======
import com.android.purebilibili.core.store.home.dynamicUpUpdateRedDotVisiblePreferencesKey
>>>>>>> a6fabf8509623dae3eb2d5407bb831f4ceac55f0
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
=======

    @Test
    fun upUpdateRedDotDefaultsToVisible() {
        assertTrue(DynamicSettingsStore.resolveUpUpdateRedDotVisible(mutablePreferencesOf()))
        val unrelated = mutablePreferencesOf(
            booleanPreferencesKey("dynamic_up_list_visible") to false,
        )
        assertTrue(DynamicSettingsStore.resolveUpUpdateRedDotVisible(unrelated))
    }

    @Test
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
>>>>>>> a6fabf8509623dae3eb2d5407bb831f4ceac55f0
}
