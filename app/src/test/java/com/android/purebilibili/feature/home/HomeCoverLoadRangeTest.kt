package com.android.purebilibili.feature.home

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.runtime.mutableStateOf
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.runtime.mutableStateOf
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.runtime.mutableStateOf
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.runtime.mutableStateOf
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.runtime.mutableStateOf
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.runtime.mutableStateOf
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.data.model.response.VideoItem
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class HomeCoverLoadRangeTest {
    @Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun composedNeighboursDoNotStartOrdinaryCoverRequests() {
        assertEquals(8..13, resolveHomeCoverLoadRange(8, 13, 100))
        assertEquals(8..15, resolveHomeCoverLoadRange(8, 15, 100))
        assertEquals(0..3, resolveHomeCoverLoadRange(0, 3, 100))
        assertEquals(96..99, resolveHomeCoverLoadRange(96, 99, 100))
    }

    @Test
    fun headersAndUnknownLayoutDoNotInventAVideoWindow() {
        assertNull(resolveHomeCoverLoadRange(null, null, 100))
        assertNull(resolveHomeCoverLoadRange(0, 0, 0))
        assertNull(resolveHomeCoverLoadRange(10, 8, 100))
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
    fun onlyVisibleKeysLoadWhenWaterfallHasGapsOrTheFeedIsReordered() {
        val keys = resolveHomeCategoryVideoGridKeys(listOf("A", "B", "A", "C").map { VideoItem(bvid = "BV$it") })
        val visible = mutableStateOf<Set<Any>>(emptySet())
        val allowed = keys.map { homeCoverInViewport(visible, it) }

        for (mask in 0 until (1 shl keys.size)) {
            val indices = keys.indices.filter { mask and (1 shl it) != 0 }
            visible.value = indices.map { keys[it] }.reversed().toSet() + "home_hero_carousel"
            assertEquals(indices, keys.indices.filter { allowed[it].value }, "visible mask=$mask")
        }
        visible.value = setOf("home_hero_carousel")
        assertEquals(emptyList(), keys.indices.filter { allowed[it].value })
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

    @Test
    fun individualCardsPreloadAfterTheLastVisibleVideo() {
        val keys = resolveHomeCategoryVideoGridKeys(List(30) { VideoItem(bvid = "BV$it") })
        val ranges = resolveHomeFeedVideoRangesByLazyKey(keys)
        val visible = resolveHomeVisibleVideoRange(setOf(keys[8], keys[9], "home_hero_carousel"), ranges)!!
        assertEquals(8..9, visible)
        assertEquals(10..11, resolveHomeCoverPreloadRange(false, false, visible.last, keys.size, 2))
    }

    @Test
    fun waterfallUsesDisplayedOrderAfterCarouselItemsAreExcluded() {
        val displayed = listOf(8, 2, 12, 4, 9).map { VideoItem(bvid = "BV$it") }
        val keys = resolveHomeCategoryVideoGridKeys(displayed)
        val ranges = resolveHomeFeedVideoRangesByLazyKey(keys)
        val visible = resolveHomeVisibleVideoRange(setOf(keys[2], keys[0]), ranges)!!

        assertEquals(0..2, visible)
        val preload = resolveHomeCoverPreloadRange(false, false, visible.last, displayed.size, 2)!!
        assertEquals(listOf("BV4", "BV9"), preload.map { displayed[it].bvid })
        assertNull(resolveHomeVisibleVideoRange(setOf("home_hero_carousel", "feed_chrome_top_inset"), ranges))
    }
}
