package com.android.purebilibili.feature.video

import android.content.Context
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.android.purebilibili.core.store.SettingsManager
import com.android.purebilibili.data.model.response.Owner
import com.android.purebilibili.data.model.response.ViewInfo
import com.android.purebilibili.feature.video.ui.section.UpInfoSection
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
import com.android.purebilibili.core.store.VideoDetailSettingsCache
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withTimeout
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
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class FollowButtonVisibilityUiRegressionTest {

    private val context = ApplicationProvider.getApplicationContext<Context>()

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun hidingFollowButton_keepsOwnerIdentityAndHomeEntry() {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        runBlocking { SettingsManager.setShowVideoFollowButton(context, false) }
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
        val settings = runBlocking {
            SettingsManager.setShowVideoFollowButton(context, false)
            withTimeout(5_000) {
                VideoDetailSettingsCache.get(context).header.filterNotNull().first { !it.showFollowButton }
            }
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

        composeTestRule.setContent {
            MaterialTheme {
                UpInfoSection(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                    showFollowButton = settings.showFollowButton,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    showFollowButton = settings.showFollowButton,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    showFollowButton = settings.showFollowButton,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    showFollowButton = settings.showFollowButton,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    showFollowButton = settings.showFollowButton,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    showFollowButton = settings.showFollowButton,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    info = ViewInfo(
                        bvid = "BV_TEST",
                        owner = Owner(mid = 1L, name = "测试UP主")
                    ),
                    followStatusKnown = true
                )
            }
        }

        composeTestRule.waitUntil {
            composeTestRule.onAllNodesWithText("关注").fetchSemanticsNodes().isEmpty()
        }
        composeTestRule.onNodeWithText("测试UP主").assertIsDisplayed()
        composeTestRule.onNodeWithText("关注").assertDoesNotExist()
    }

    @After
    fun restoreDefaultVisibility() {
        runBlocking { SettingsManager.setShowVideoFollowButton(context, true) }
    }
}
