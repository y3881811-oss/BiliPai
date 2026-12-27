package com.android.purebilibili.feature.dynamic.components

import com.android.purebilibili.data.model.response.ArchiveMajor

internal fun resolveDynamicArchiveBadgeLabel(archive: ArchiveMajor): String? {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    archive.badge?.text?.trim()
        ?.takeIf { it.isNotBlank() && it != "投稿视频" }
        ?.let { return it }
    return if (archive.isChargingArc ||
        archive.isUpowerExclusive ||
        archive.isUpowerExclusiveWithQa ||
        archive.elecArcType == 1 ||
        archive.isUgcpay ||
        archive.ugcPay > 0 ||
        archive.ugcPayPreview > 0
    ) {
        com.android.purebilibili.feature.dynamic.w11DynStr(com.android.purebilibili.R.string.w11_badge_charge_exclusive, "充电专属")
    } else {
        null
    }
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
    if (archive.isChargingExclusive) {
        return com.android.purebilibili.feature.dynamic.w11DynStr(com.android.purebilibili.R.string.w11_badge_charge_exclusive, "充电专属")
    }
    return archive.badge?.text?.trim()?.takeIf { it.isNotBlank() && it != "投稿视频" }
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
