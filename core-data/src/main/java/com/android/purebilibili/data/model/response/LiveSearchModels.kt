package com.android.purebilibili.data.model.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LiveAppSearchResponse(
    val code: Int,
    val message: String = "",
    val data: LiveAppSearchData? = null,
)

@Serializable
data class LiveAppSearchData(
    val room: LiveAppSearchRooms? = null,
    val user: LiveAppSearchUsers? = null,
)

@Serializable
data class LiveAppSearchRooms(
    @SerialName("total_room") val total: Int? = null,
    val list: List<LiveAppSearchRoom>? = null,
)

@Serializable
data class LiveAppSearchUsers(
    @SerialName("total_user") val total: Int? = null,
    val list: List<LiveAppSearchUser>? = null,
)

@Serializable
data class LiveAppSearchRoom(
    val roomid: Long,
    val title: String = "",
    val name: String = "",
    val cover: String = "",
    val face: String = "",
    @SerialName("watched_show") val watchedShow: WatchedShow? = null,
)

@Serializable
data class LiveAppSearchUser(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val roomid: Long,
=======
    val roomid: Long = 0,
    val uid: Long = 0,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val roomid: Long = 0,
    val uid: Long = 0,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val roomid: Long = 0,
    val uid: Long = 0,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val roomid: Long = 0,
    val uid: Long = 0,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val roomid: Long = 0,
    val uid: Long = 0,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val roomid: Long = 0,
    val uid: Long = 0,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val name: String = "",
    val face: String = "",
    @SerialName("live_status") val liveStatus: Int = 0,
    val areaName: String = "",
    val fansNum: Int? = null,
)
