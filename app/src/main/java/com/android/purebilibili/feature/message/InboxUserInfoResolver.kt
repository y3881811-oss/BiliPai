package com.android.purebilibili.feature.message

import com.android.purebilibili.data.model.response.SessionItem
import com.android.purebilibili.R
import com.android.purebilibili.core.util.localizedString

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
data class UserBasicInfo(val mid: Long, val name: String, val face: String)

internal object InboxUserInfoResolver {

    fun sessionUserInfo(session: SessionItem): UserBasicInfo? {
        if (session.session_type != 1 || session.talker_id <= 0L) return null
        return mergeFetchedUserInfo(
            existing = null,
            fetched = UserBasicInfo(
                session.talker_id,
                session.account_info?.name.orEmpty(),
                session.account_info?.avatarUrl.orEmpty(),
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
data class UserBasicInfo(
    val mid: Long,
    val name: String,
    val face: String,
    val hasSpaceProfile: Boolean? = null,
)

internal fun canOpenChatPeerSpace(
    sessionType: Int,
    talkerId: Long,
    hasSpaceProfile: Boolean?,
): Boolean = sessionType == 1 && talkerId > 0L && hasSpaceProfile != false

internal object InboxUserInfoResolver {

    fun sessionUserInfo(session: SessionItem, profileMid: Long? = null): UserBasicInfo? {
        if (session.session_type != 1 || session.talker_id <= 0L) return null
        val spaceAvailability = when {
            profileMid == null -> null
            profileMid <= 0L -> false
            else -> null
        }
        return mergeFetchedUserInfo(
            existing = null,
            fetched = UserBasicInfo(
                mid = session.talker_id,
                name = session.account_info?.name.orEmpty(),
                face = session.account_info?.avatarUrl.orEmpty(),
                hasSpaceProfile = spaceAvailability,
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
            ),
        )
    }

    fun resolveDisplayName(cached: UserBasicInfo?, session: SessionItem): String {
        val cachedName = cached?.name.cleanValue()
        if (cachedName.isNotEmpty()) return cachedName

        val sessionName = session.account_info?.name.cleanValue()
        if (sessionName.isNotEmpty()) return sessionName

        return localizedString(R.string.w14_msg_user_id_fmt, "用户${session.talker_id}", session.talker_id)
    }

    fun resolveDisplayAvatar(cached: UserBasicInfo?, session: SessionItem): String {
        val cachedAvatar = normalizeAvatarUrl(cached?.face)
        if (cachedAvatar.isNotEmpty()) return cachedAvatar

        return normalizeAvatarUrl(session.account_info?.avatarUrl)
    }

    fun shouldFetchUserInfo(mid: Long, cache: Map<Long, UserBasicInfo>): Boolean {
        val cached = cache[mid] ?: return true
        return !hasCompleteUserInfo(cached)
    }

    fun selectMissingUserInfoMids(
        mids: List<Long>,
        cache: Map<Long, UserBasicInfo>
    ): List<Long> {
        return mids
            .distinct()
            .filter { shouldFetchUserInfo(it, cache) }
    }

    fun shouldFetchSessionUserInfo(session: SessionItem, cache: Map<Long, UserBasicInfo>): Boolean {
        if (session.session_type != 1 || session.talker_id <= 0L) return false
        if (hasCompleteSessionAccountInfo(session)) return false
        return shouldFetchUserInfo(session.talker_id, cache)
    }

    fun hasCompleteUserInfo(info: UserBasicInfo?): Boolean {
        if (info == null) return false
        return info.name.cleanValue().isNotEmpty() && normalizeAvatarUrl(info.face).isNotEmpty()
    }

    fun mergeFetchedUserInfo(existing: UserBasicInfo?, fetched: UserBasicInfo?): UserBasicInfo? {
        if (fetched == null) return existing

        val mergedMid = if (fetched.mid > 0) fetched.mid else existing?.mid ?: 0L
        if (mergedMid <= 0L) return existing

        val mergedName = fetched.name.cleanValue().ifEmpty { existing?.name.cleanValue() }
        val mergedFace = normalizeAvatarUrl(fetched.face).ifEmpty { normalizeAvatarUrl(existing?.face) }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD

        if (mergedName.isEmpty() && mergedFace.isEmpty()) {
=======
        val mergedHasSpaceProfile = fetched.hasSpaceProfile ?: existing?.hasSpaceProfile

        if (mergedName.isEmpty() && mergedFace.isEmpty() && mergedHasSpaceProfile == null) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        val mergedHasSpaceProfile = fetched.hasSpaceProfile ?: existing?.hasSpaceProfile

        if (mergedName.isEmpty() && mergedFace.isEmpty() && mergedHasSpaceProfile == null) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        val mergedHasSpaceProfile = fetched.hasSpaceProfile ?: existing?.hasSpaceProfile

        if (mergedName.isEmpty() && mergedFace.isEmpty() && mergedHasSpaceProfile == null) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        val mergedHasSpaceProfile = fetched.hasSpaceProfile ?: existing?.hasSpaceProfile

        if (mergedName.isEmpty() && mergedFace.isEmpty() && mergedHasSpaceProfile == null) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        val mergedHasSpaceProfile = fetched.hasSpaceProfile ?: existing?.hasSpaceProfile

        if (mergedName.isEmpty() && mergedFace.isEmpty() && mergedHasSpaceProfile == null) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        val mergedHasSpaceProfile = fetched.hasSpaceProfile ?: existing?.hasSpaceProfile

        if (mergedName.isEmpty() && mergedFace.isEmpty() && mergedHasSpaceProfile == null) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            return existing
        }

        return UserBasicInfo(
            mid = mergedMid,
            name = mergedName,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            face = mergedFace
=======
            face = mergedFace,
            hasSpaceProfile = mergedHasSpaceProfile,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            face = mergedFace,
            hasSpaceProfile = mergedHasSpaceProfile,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            face = mergedFace,
            hasSpaceProfile = mergedHasSpaceProfile,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            face = mergedFace,
            hasSpaceProfile = mergedHasSpaceProfile,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            face = mergedFace,
            hasSpaceProfile = mergedHasSpaceProfile,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            face = mergedFace,
            hasSpaceProfile = mergedHasSpaceProfile,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        )
    }

    private fun hasCompleteSessionAccountInfo(session: SessionItem): Boolean {
        val accountInfo = session.account_info ?: return false
        return accountInfo.name.cleanValue().isNotEmpty() &&
            normalizeAvatarUrl(accountInfo.avatarUrl).isNotEmpty()
    }

    private fun String?.cleanValue(): String = this?.trim().orEmpty()

    private fun normalizeAvatarUrl(raw: String?): String {
        val value = raw.cleanValue()
        if (value.isEmpty()) return ""
        return when {
            value.startsWith("//") -> "https:$value"
            value.startsWith("http://") -> value.replaceFirst("http://", "https://")
            else -> value
        }
    }
}
