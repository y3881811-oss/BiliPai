package com.android.purebilibili.feature.video.screen

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import java.io.File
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
import com.android.purebilibili.feature.video.ui.overlay.shouldDockTabletopDetailControls

import java.io.File
import com.android.purebilibili.core.util.AppFoldPosture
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
import com.android.purebilibili.core.store.TabletSecondaryDefaultTab
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class TabletVideoLayoutPolicyTest {

    @Test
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
    fun tabletopControlsLeaveRoomForTheDetailTabsAndComments() {
        assertTrue(shouldDockTabletopDetailControls(AppFoldPosture.Tabletop, 360, false))
        assertFalse(shouldDockTabletopDetailControls(AppFoldPosture.Tabletop, 200, false))
        assertFalse(shouldDockTabletopDetailControls(AppFoldPosture.Tabletop, 360, true))
        assertFalse(shouldDockTabletopDetailControls(AppFoldPosture.Book, 600, false))
        assertFalse(shouldDockTabletopDetailControls(AppFoldPosture.Flat, 600, false))
    }

    @Test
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
    fun secondaryPaneDefaultFindsTheRequestedTabInEitherOrder() {
        assertEquals(
            0,
            resolveTabletSecondaryDefaultTabIndex(
                tabs = listOf(TabletSecondaryTab.RELATED, TabletSecondaryTab.COMMENTS),
                preferRelated = true,
            ),
        )
        assertEquals(
            1,
            resolveTabletSecondaryDefaultTabIndex(
                tabs = listOf(TabletSecondaryTab.COMMENTS, TabletSecondaryTab.RELATED),
                preferRelated = true,
            ),
        )
        assertEquals(
            1,
            resolveTabletSecondaryDefaultTabIndex(
                tabs = listOf(TabletSecondaryTab.RELATED, TabletSecondaryTab.COMMENTS),
                preferRelated = false,
            ),
        )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        assertEquals(1, resolveTabletCinemaDefaultTab(TabletSecondaryDefaultTab.RELATED))
        assertEquals(0, resolveTabletCinemaDefaultTab(TabletSecondaryDefaultTab.COMMENTS))
=======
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
        assertEquals(
            1,
            resolveTabletCommentTabIndex(
                listOf(TabletSecondaryTab.RELATED, TabletSecondaryTab.COMMENTS),
            ),
        )
        assertEquals(TabletSecondaryDefaultTab.RELATED, TabletSecondaryDefaultTab.fromValue(99))
        assertTrue(shouldShowTabletSecondaryDanmakuActions())
        assertTrue(shouldShowTabletSecondaryDanmakuActions(enabled = true))
        assertFalse(shouldShowTabletSecondaryDanmakuActions(enabled = false))
    }

    @Test
    fun tabletSecondaryTabsOptIntoMiuixNonGlassEqualLabelWidths() {
        val source = File(
            "src/main/java/com/android/purebilibili/feature/video/screen/TabletVideoLayout.kt"
        ).readText()
        val tabRow = source
            .substringAfter("internal fun TabletSecondaryLiquidTabRow(")
            .substringBefore("/**\n * 🖥️ 平板端视频详情页布局")

        assertTrue(tabRow.contains("AppThemeAdaptiveTabRow("))
        assertTrue(tabRow.contains("scrollable = true"))
        assertFalse(tabRow.contains("108.dp"))
    }

    @Test
    fun secondaryPaneHostsDanmakuSendAndToggle() {
        val source = File(
            "src/main/java/com/android/purebilibili/feature/video/screen/TabletVideoLayout.kt"
        ).readText()

        assertTrue(source.contains("TabletSecondaryDanmakuActions("))
        assertTrue(source.contains("onDanmakuInputClick = playbackActions.showDanmakuSendDialog"))
        assertTrue(source.contains("fun TabletSecondaryDanmakuActions("))
        assertTrue(source.contains("showPaneModeControls: Boolean = true"))
        assertTrue(source.contains("applyStatusBarPadding: Boolean = true"))
        assertTrue(source.contains("includeRelatedTab: Boolean = true"))
        assertTrue(source.contains("relatedTabFirst: Boolean = false"))
        assertTrue(source.contains("showRelatedVideos: Boolean = true"))
        assertTrue(source.contains("fixedTab == null && tabs.size > 1"))
        assertTrue(source.contains("text = if (isExpanded) \"收起\" else \"展开\""))
        assertTrue(source.contains("padding(horizontal = 16.dp, vertical = 12.dp)"))
        assertTrue(source.contains("NativeDanmakuToggleButton("))
        assertTrue(source.contains("shouldShowTabletSecondaryDanmakuActions(showDanmakuActions)"))
        assertTrue(source.contains("trailingContent = ownerTrailingContent"))
    }

    @Test
    fun expandedTablet_prioritizesPrimaryPaneWidth() {
        val policy = resolveTabletVideoLayoutPolicy(widthDp = 1280)

        assertEquals(0.72f, policy.primaryRatio)
        assertEquals(1080, policy.playerMaxWidthDp)
        assertEquals(1000, policy.infoMaxWidthDp)
    }

    @Test
    fun ultraWideTablet_balancesPaneRatioAndPlayerCap() {
        val policy = resolveTabletVideoLayoutPolicy(widthDp = 1920)

        assertEquals(0.66f, policy.primaryRatio)
        assertTrue(policy.playerMaxWidthDp >= 1240)
        assertTrue(policy.infoMaxWidthDp >= 1160)
    }

    @Test
    fun ultraWidePolicy_keepsLargePrimaryPane() {
        val policy = resolveTabletVideoLayoutPolicy(widthDp = 1920)

        assertEquals(0.66f, policy.primaryRatio)
        assertEquals(1240, policy.playerMaxWidthDp)
        assertEquals(1160, policy.infoMaxWidthDp)
    }

    @Test
    fun compactLandscapePhone_balancesSplitRatioAndCapsPlayerHeight() {
        val policy = resolveTabletVideoLayoutPolicy(widthDp = 844, heightDp = 390)
        assertEquals(0.56f, policy.primaryRatio)
        assertFalse(policy.useTabletopLayout)

        val (_, playerHeightDp) = resolveTabletTheaterPlayerSizeDp(
            availableWidthDp = 844f * policy.primaryRatio,
            screenHeightDp = 390,
            isTheaterMode = false,
            useTabletopLayout = false,
            policyMaxWidthDp = policy.playerMaxWidthDp,
        )
        assertTrue(playerHeightDp <= 390f * 0.68f + 0.5f)
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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

    @Test
    fun secondaryCommentTabHonorsCommentCountSettingAndSeparatesMeasurementWidth() {
        val tabs = listOf(TabletSecondaryTab.RELATED, TabletSecondaryTab.COMMENTS, TabletSecondaryTab.QUEUE)
        val shown = resolveTabletSecondaryTabLabels(
            tabs = tabs,
            externalQueueTitle = "播放列表",
            showCommentCount = true,
            formattedCommentCount = "128",
            commentCountPattern = "评论 8888",
            resolveBaseLabel = { it.label },
            formatCommentLabelWithCount = { "评论 $it" },
        )
        assertEquals(listOf("相关推荐", "评论 128", "播放列表"), shown.displayLabels)
        assertEquals(listOf("相关推荐", "评论 8888", "播放列表"), shown.measurementLabels)

        val unknownCount = resolveTabletSecondaryTabLabels(
            tabs = tabs,
            externalQueueTitle = "播放列表",
            showCommentCount = true,
            formattedCommentCount = null,
            commentCountPattern = "评论 8888",
            resolveBaseLabel = { it.label },
            formatCommentLabelWithCount = { "评论 $it" },
        )
        assertEquals(listOf("相关推荐", "评论", "播放列表"), unknownCount.displayLabels)
        assertEquals(listOf("相关推荐", "评论 8888", "播放列表"), unknownCount.measurementLabels)

        val zeroCount = resolveTabletSecondaryTabLabels(
            tabs = tabs,
            externalQueueTitle = "播放列表",
            showCommentCount = true,
            formattedCommentCount = "0",
            commentCountPattern = "评论 8888",
            resolveBaseLabel = { it.label },
            formatCommentLabelWithCount = { "评论 $it" },
        )
        assertEquals(listOf("相关推荐", "评论 0", "播放列表"), zeroCount.displayLabels)
        assertEquals(listOf("相关推荐", "评论 8888", "播放列表"), zeroCount.measurementLabels)

        val hidden = resolveTabletSecondaryTabLabels(
            tabs = tabs,
            externalQueueTitle = "播放列表",
            showCommentCount = false,
            formattedCommentCount = "128",
            commentCountPattern = "评论 8888",
            resolveBaseLabel = { it.label },
            formatCommentLabelWithCount = { "评论 $it" },
        )
        assertEquals(listOf("相关推荐", "评论", "播放列表"), hidden.displayLabels)
        assertEquals(listOf("相关推荐", "评论", "播放列表"), hidden.measurementLabels)
    }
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
