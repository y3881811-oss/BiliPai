package com.android.purebilibili.core.ui.components

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

class AppBulletinControllerTest {
    @Test
    fun showReplacesPreviousActiveBulletinAndIgnoresStaleDismiss() {
        val controller = AppBulletinController()
        var firstDismissed = 0
        var secondDismissed = 0

        val firstId = controller.show(
            message = "已隐藏视频",
            actionLabel = "精细屏蔽",
            onDismiss = { firstDismissed++ },
        )
        val secondId = controller.show(
            message = "已添加到稍后再看",
            actionLabel = "去查看",
            onDismiss = { secondDismissed++ },
        )

        assertEquals(1, firstDismissed)
        assertEquals(0, secondDismissed)
        assertEquals(secondId, controller.current?.id)

        // 旧卡片退出清理时传入的旧 ID 不得误关已被顶替的新胶囊。
        controller.dismiss(id = firstId)
        assertNotNull(controller.current)
        assertEquals(secondId, controller.current?.id)

        controller.dismiss(id = secondId)
        assertNull(controller.current)
        assertEquals(1, secondDismissed)
    }

    @Test
    fun performActionClearsActiveSlotWithoutTriggeringOnDismiss() {
        val controller = AppBulletinController()
        var actionCount = 0
        var dismissCount = 0

        val id = controller.show(
            message = "已过滤视频",
            actionLabel = "精细屏蔽",
            onAction = { actionCount++ },
            onDismiss = { dismissCount++ },
        )

        controller.performAction(id)

        assertNull(controller.current)
        assertEquals(1, actionCount)
        assertEquals(0, dismissCount)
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
    fun compactBulletinKeepsCustomDurationForTapToDismiss() {
        val controller = AppBulletinController()

        val id = controller.show(
            message = "点赞成功",
            durationMs = 1_200L,
            compact = true,
        )

        assertEquals(1_200L, controller.current?.durationMs)
        assertEquals(true, controller.current?.compact)

        controller.dismiss(id)
        assertNull(controller.current)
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
