package com.android.purebilibili.feature.live

import com.android.purebilibili.data.model.response.parseLiveMessageEmote
import com.android.purebilibili.data.model.response.parseLiveMessageMedal
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class LiveDanmakuInfoPolicyTest {
    @Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun `copied message retains emote medal reply and unknown source fields`() {
        val source = Json.parseToJsonElement("""{"text":"文字[表情]","new_field":{"value":42}}""").jsonObject
=======
    fun `copied message retains emote medal reply and report fields`() {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    fun `copied message retains emote medal reply and report fields`() {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    fun `copied message retains emote medal reply and report fields`() {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    fun `copied message retains emote medal reply and report fields`() {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    fun `copied message retains emote medal reply and report fields`() {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    fun `copied message retains emote medal reply and report fields`() {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val emote = parseLiveMessageEmote(Json.parseToJsonElement("""{
            "url":"https://emote","width":90,"height":45,"emoticon_unique":"official_1","future_flag":1
        }""").jsonObject)!!
        val medal = parseLiveMessageMedal(Json.parseToJsonElement("""{
            "is_light":1,"name":"勋章","level":3,"v2_medal_color_start":"#112233FF"
        }""").jsonObject)!!
        val info = Json.parseToJsonElement(encodeLiveDanmakuInfo(LiveDanmakuItem(
            text = "文字[表情]", uid = 42L, uname = "用户", emoticon = emote,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            inlineEmotes = mapOf("[表情]" to emote), medal = medal, rawMessage = source,
=======
            inlineEmotes = mapOf("[表情]" to emote), medal = medal,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            inlineEmotes = mapOf("[表情]" to emote), medal = medal,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            inlineEmotes = mapOf("[表情]" to emote), medal = medal,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            inlineEmotes = mapOf("[表情]" to emote), medal = medal,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            inlineEmotes = mapOf("[表情]" to emote), medal = medal,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            inlineEmotes = mapOf("[表情]" to emote), medal = medal,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            replyToUid = 7L, replyToName = "回复对象", idStr = "message-id", reportTs = 1L, reportSign = "ct",
        ))).jsonObject
        assertEquals("official_1", info["emoticon"]?.jsonObject?.get("unique")?.jsonPrimitive?.content)
        assertEquals("1", info["inlineEmotes"]?.jsonObject?.get("[表情]")?.jsonObject?.get("rawInfo")?.jsonObject?.get("future_flag")?.jsonPrimitive?.content)
        assertEquals("勋章", info["medal"]?.jsonObject?.get("name")?.jsonPrimitive?.content)
        assertEquals("7", info["replyToUid"]?.jsonPrimitive?.content)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        assertEquals(source, info["rawMessage"])
=======
        assertEquals("message-id", info["idStr"]?.jsonPrimitive?.content)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        assertEquals("message-id", info["idStr"]?.jsonPrimitive?.content)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        assertEquals("message-id", info["idStr"]?.jsonPrimitive?.content)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        assertEquals("message-id", info["idStr"]?.jsonPrimitive?.content)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        assertEquals("message-id", info["idStr"]?.jsonPrimitive?.content)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        assertEquals("message-id", info["idStr"]?.jsonPrimitive?.content)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        assertNotNull(info["reportSign"])
    }
}
