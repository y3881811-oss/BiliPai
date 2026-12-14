// Copyright 2026, compose-miuix-ui contributors
// SPDX-License-Identifier: Apache-2.0
package com.android.purebilibili.feature.home.components.liquid

import com.android.purebilibili.core.ui.effect.lens as sharedLens
<<<<<<< HEAD
=======
import com.android.purebilibili.core.ui.liquidglass.policy.GlassQualityTier
>>>>>>> 5accaa04c995f4793b83f28375225fc3a7d4dc94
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
) = sharedLens(
    refractionHeight, refractionAmount, depthEffect, chromaticAberration, chromaticEdgeBand,
    chromaticBandHorizontal = chromaticBandHorizontal,
=======
    qualityTier: GlassQualityTier? = null,
) = sharedLens(
    refractionHeight, refractionAmount, depthEffect, chromaticAberration, chromaticEdgeBand,
    chromaticBandHorizontal = chromaticBandHorizontal,
    qualityTier = qualityTier,
>>>>>>> 5accaa04c995f4793b83f28375225fc3a7d4dc94
)
