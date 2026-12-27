package com.android.purebilibili.feature.search

import com.android.purebilibili.data.model.response.SearchType
import kotlin.test.Test
import kotlin.test.assertEquals

class SearchEmptyStatePolicyTest {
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
    fun externalSearchRequiresEmptyVideoResultsAndEncodesTheWholeQuery() {
        val reason = SearchEmptyStateReason.NO_RESULTS
        assertEquals(null, externalVideoSearchUrl(SearchEmptyStateReason.FILTERED_OUT, SearchType.ALL, "词"))
        assertEquals(null, externalVideoSearchUrl(reason, SearchType.UP, "词"))
        assertEquals(null, externalVideoSearchUrl(reason, SearchType.VIDEO, " "))
        val url = requireNotNull(externalVideoSearchUrl(reason, SearchType.VIDEO, "猫 &狗+#"))
        val uri = java.net.URI(url)
        assertEquals("www.bing.com", uri.host)
        assertEquals(null, uri.fragment)
        assertEquals(1, uri.rawQuery.split('&').size)
        assertEquals("site:www.bilibili.com/video/ 猫 &狗+#",
            java.net.URLDecoder.decode(uri.rawQuery.removePrefix("q="), "UTF-8"))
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

    @Test
    fun `resolveSearchEmptyStateReason returns no results when server list is empty`() {
        assertEquals(
            SearchEmptyStateReason.NO_RESULTS,
            resolveSearchEmptyStateReason(
                rawResultCount = 0,
                visibleResultCount = 0
            )
        )
    }

    @Test
    fun `resolveSearchEmptyStateReason returns filtered out when local filters hide all results`() {
        assertEquals(
            SearchEmptyStateReason.FILTERED_OUT,
            resolveSearchEmptyStateReason(
                rawResultCount = 8,
                visibleResultCount = 0
            )
        )
    }

    @Test
    fun `resolveSearchEmptyStateCopy returns search guidance for no results`() {
        assertEquals(
            SearchEmptyStateCopy(
                title = "未找到相关视频",
                subtitle = "试试其他关键词或调整筛选条件"
            ),
            resolveSearchEmptyStateCopy(
                reason = SearchEmptyStateReason.NO_RESULTS,
                searchType = SearchType.VIDEO
            )
        )
    }

    @Test
    fun `resolveSearchEmptyStateCopy returns filtered guidance when hidden by rules`() {
        assertEquals(
            SearchEmptyStateCopy(
                title = "结果已被过滤",
                subtitle = "当前结果被屏蔽规则隐藏，请调整过滤设置后重试"
            ),
            resolveSearchEmptyStateCopy(
                reason = SearchEmptyStateReason.FILTERED_OUT,
                searchType = SearchType.VIDEO
            )
        )
    }

    @Test
    fun `resolveSearchEmptyStateCopy supports live room type`() {
        assertEquals(
            SearchEmptyStateCopy(
                title = "未找到相关直播间",
                subtitle = "试试其他关键词或调整筛选条件"
            ),
            resolveSearchEmptyStateCopy(
                reason = SearchEmptyStateReason.NO_RESULTS,
                searchType = SearchType.LIVE
            )
        )
    }

    @Test
    fun `resolveSearchEmptyStateCopy supports article type`() {
        assertEquals(
            SearchEmptyStateCopy(
                title = "未找到相关专栏",
                subtitle = "试试其他关键词或调整筛选条件"
            ),
            resolveSearchEmptyStateCopy(
                reason = SearchEmptyStateReason.NO_RESULTS,
                searchType = SearchType.ARTICLE
            )
        )
    }
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    @Test
    fun `resolveSearchEmptyPrimaryAction prefers resetting filters when video filters are active`() {
        assertEquals(
            SearchEmptyPrimaryAction.RESET_FILTERS,
            resolveSearchEmptyPrimaryAction(
                reason = SearchEmptyStateReason.NO_RESULTS,
                searchType = SearchType.VIDEO,
                hasActiveVideoFilters = true,
            )
        )
        assertEquals(
            SearchEmptyPrimaryAction.RESET_FILTERS,
            resolveSearchEmptyPrimaryAction(
                reason = SearchEmptyStateReason.FILTERED_OUT,
                searchType = SearchType.ALL,
                hasActiveVideoFilters = true,
            )
        )
        assertEquals(
            SearchEmptyPrimaryAction.RETRY_SEARCH,
            resolveSearchEmptyPrimaryAction(
                reason = SearchEmptyStateReason.NO_RESULTS,
                searchType = SearchType.VIDEO,
                hasActiveVideoFilters = false,
            )
        )
        assertEquals(
            SearchEmptyPrimaryAction.RETRY_SEARCH,
            resolveSearchEmptyPrimaryAction(
                reason = SearchEmptyStateReason.NO_RESULTS,
                searchType = SearchType.UP,
                hasActiveVideoFilters = true,
            )
        )
    }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
}
