package com.android.purebilibili.feature.article

import androidx.compose.ui.unit.dp
<<<<<<< HEAD
<<<<<<< HEAD
import kotlin.test.Test
import kotlin.test.assertEquals
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.util.WindowHeightSizeClass
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

class ArticleDetailLayoutPolicyTest {

    @Test
    fun `resolveArticleDetailBottomPadding adds navigation bar and extra spacing`() {
        assertEquals(40.dp, resolveArticleDetailBottomPadding(navigationBarsBottom = 16.dp))
    }

    @Test
    fun `resolveArticleDetailBottomPadding clamps negative inputs to zero`() {
        assertEquals(0.dp, resolveArticleDetailBottomPadding(navigationBarsBottom = (-10).dp, extraBottomPadding = (-6).dp))
    }

    @Test
    fun `resolveArticleImageAspectRatio keeps full tall image ratio`() {
        assertEquals(0.25f, resolveArticleImageAspectRatio(width = 900, height = 3600))
    }

    @Test
    fun `resolveArticleImageAspectRatio returns null for missing dimensions`() {
        assertEquals(null, resolveArticleImageAspectRatio(width = 0, height = 3600))
    }
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    @Test
    fun `resolveArticleDetailSplitComments enables on expanded width with adequate height`() {
        assertTrue(
            resolveArticleDetailSplitComments(
                availableWidthDp = 840,
                heightSizeClass = WindowHeightSizeClass.Medium,
                isTabletop = false,
            )
        )
        assertTrue(
            resolveArticleDetailSplitComments(
                availableWidthDp = 1280,
                heightSizeClass = WindowHeightSizeClass.Expanded,
                isTabletop = false,
            )
        )
    }

    @Test
    fun `resolveArticleDetailSplitComments disables on narrow compact height or tabletop`() {
        assertFalse(
            resolveArticleDetailSplitComments(
                availableWidthDp = 839,
                heightSizeClass = WindowHeightSizeClass.Medium,
                isTabletop = false,
            )
        )
        assertFalse(
            resolveArticleDetailSplitComments(
                availableWidthDp = 960,
                heightSizeClass = WindowHeightSizeClass.Compact,
                isTabletop = false,
            )
        )
        assertFalse(
            resolveArticleDetailSplitComments(
                availableWidthDp = 1024,
                heightSizeClass = WindowHeightSizeClass.Medium,
                isTabletop = true,
            )
        )
    }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
}
