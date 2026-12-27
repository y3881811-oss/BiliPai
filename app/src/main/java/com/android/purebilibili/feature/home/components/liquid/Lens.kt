// Copyright 2026, compose-miuix-ui contributors
// SPDX-License-Identifier: Apache-2.0
package com.android.purebilibili.feature.home.components.liquid

import com.android.purebilibili.core.ui.effect.lens as sharedLens
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.ui.liquidglass.policy.GlassQualityTier
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.ui.liquidglass.policy.GlassQualityTier
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.ui.liquidglass.policy.GlassQualityTier
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.ui.liquidglass.policy.GlassQualityTier
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.ui.liquidglass.policy.GlassQualityTier
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.liquidglass.policy.GlassQualityTier
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import top.yukonga.miuix.kmp.blur.BackdropEffectScope

/** Keep app callers on the same shared Kyant lens as design-system value controls. */
fun BackdropEffectScope.lens(
    refractionHeight: Float,
    refractionAmount: Float,
    depthEffect: Boolean = false,
    chromaticAberration: Float = 0f,
    chromaticEdgeBand: Float? = null,
    chromaticBandHorizontal: Boolean = false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
) = sharedLens(
    refractionHeight, refractionAmount, depthEffect, chromaticAberration, chromaticEdgeBand,
    chromaticBandHorizontal = chromaticBandHorizontal,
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
    qualityTier: GlassQualityTier? = null,
    preferFastDispersion: Boolean = false,
) = sharedLens(
    refractionHeight, refractionAmount, depthEffect, chromaticAberration, chromaticEdgeBand,
    chromaticBandHorizontal = chromaticBandHorizontal,
    qualityTier = qualityTier,
    preferFastDispersion = preferFastDispersion,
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
)
