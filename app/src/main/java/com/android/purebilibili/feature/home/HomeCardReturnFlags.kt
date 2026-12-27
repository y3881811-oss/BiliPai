package com.android.purebilibili.feature.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.structuralEqualityPolicy
import com.android.purebilibili.feature.home.components.cards.isVideoCardSharedReturnTarget

internal data class HomeCardReturnFlags(
    val returning: Boolean = false,
    val quickReturn: Boolean = false,
)

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
private val IdleHomeCardReturnFlags = HomeCardReturnFlags()

>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
private val IdleHomeCardReturnFlags = HomeCardReturnFlags()

>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
private val IdleHomeCardReturnFlags = HomeCardReturnFlags()

>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
private val IdleHomeCardReturnFlags = HomeCardReturnFlags()

>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
private val IdleHomeCardReturnFlags = HomeCardReturnFlags()

>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
private val IdleHomeCardReturnFlags = HomeCardReturnFlags()

>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
/** 整页返回许可不应成为每张卡片的视觉参数，只有匹配来源参与封面和文字交接。 */
@Composable
internal fun rememberHomeCardReturnFlags(
    bvid: String,
    sourceRoute: String,
    sourceKey: () -> String?,
    returning: State<Boolean>,
    quickReturn: State<Boolean>,
): State<HomeCardReturnFlags> = remember(bvid, sourceRoute, sourceKey, returning, quickReturn) {
    derivedStateOf(structuralEqualityPolicy()) {
        if (returning.value && isVideoCardSharedReturnTarget(bvid, sourceRoute, sourceKey())) {
            HomeCardReturnFlags(returning = true, quickReturn = quickReturn.value)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        } else HomeCardReturnFlags()
=======
        } else IdleHomeCardReturnFlags
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        } else IdleHomeCardReturnFlags
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        } else IdleHomeCardReturnFlags
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        } else IdleHomeCardReturnFlags
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        } else IdleHomeCardReturnFlags
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        } else IdleHomeCardReturnFlags
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }
}
