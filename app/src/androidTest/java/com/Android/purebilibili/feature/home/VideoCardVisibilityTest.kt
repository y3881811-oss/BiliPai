package com.android.purebilibili.feature.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.runtime.remember
=======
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
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.feature.home.components.cards.LocalHomeCardVisibility
import com.android.purebilibili.feature.home.components.cards.VideoCardVisibilityState
=======
import com.android.purebilibili.core.ui.components.LocalPageImageLoadingAllowed
import com.android.purebilibili.feature.home.components.cards.LocalHomeCardAuxiliaryWorkAllowed
import com.android.purebilibili.feature.home.components.cards.rememberCardImageWorkAllowed
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.ui.components.LocalPageImageLoadingAllowed
import com.android.purebilibili.feature.home.components.cards.LocalHomeCardAuxiliaryWorkAllowed
import com.android.purebilibili.feature.home.components.cards.rememberCardImageWorkAllowed
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.ui.components.LocalPageImageLoadingAllowed
import com.android.purebilibili.feature.home.components.cards.LocalHomeCardAuxiliaryWorkAllowed
import com.android.purebilibili.feature.home.components.cards.rememberCardImageWorkAllowed
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.ui.components.LocalPageImageLoadingAllowed
import com.android.purebilibili.feature.home.components.cards.LocalHomeCardAuxiliaryWorkAllowed
import com.android.purebilibili.feature.home.components.cards.rememberCardImageWorkAllowed
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.ui.components.LocalPageImageLoadingAllowed
import com.android.purebilibili.feature.home.components.cards.LocalHomeCardAuxiliaryWorkAllowed
import com.android.purebilibili.feature.home.components.cards.rememberCardImageWorkAllowed
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.components.LocalPageImageLoadingAllowed
import com.android.purebilibili.feature.home.components.cards.LocalHomeCardAuxiliaryWorkAllowed
import com.android.purebilibili.feature.home.components.cards.rememberCardImageWorkAllowed
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.feature.home.components.cards.rememberVideoCardVisibility
import org.junit.Rule
import org.junit.Test

class VideoCardVisibilityTest {
    @get:Rule val rule = createComposeRule()

    @Test
    fun homeAndCardAgreeAcrossClippingHidingAndRestoringWithPagePermissionKeptSeparate() {
        var offset by mutableStateOf(220)
        var pageActive by mutableStateOf(true)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        rule.setContent {
            CompositionLocalProvider(LocalDensity provides Density(1f)) {
                val visibility = remember { VideoCardVisibilityState() }
                Column {
                    BasicText("home:${visibility.visible && pageActive}")
                    Box(Modifier.size(200.dp).clipToBounds()) {
                        CompositionLocalProvider(LocalHomeCardVisibility provides visibility) {
                            VisibilityCard(Modifier.offset { IntOffset(0, offset) }, pageActive)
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
        val loadWindow = mutableStateOf<Set<Any>>(setOf("card"))
        val auxiliary = mutableStateOf(true)
        rule.setContent {
            CompositionLocalProvider(
                LocalDensity provides Density(1f),
                LocalPageImageLoadingAllowed provides pageActive,
            ) {
                ProvideHomeCardWork("card", true, loadWindow, auxiliary) {
                    Column {
                        BasicText("home:${LocalPageImageLoadingAllowed.current}")
                        BasicText("cover:${LocalHomeCardCoverLoadingAllowed.current}")
                        BasicText("aux:${LocalHomeCardAuxiliaryWorkAllowed.current.value}")
                        Box(Modifier.size(200.dp).clipToBounds()) {
                            VisibilityCard(Modifier.offset { IntOffset(0, offset) })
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
                    }
                }
            }
        }
        assertPermission(false)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        rule.runOnIdle { offset = 0 }
        assertPermission(true)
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
        rule.onNodeWithText("cover:true").assertExists()
        rule.runOnIdle { offset = 0 }
        assertPermission(true)
        rule.runOnIdle { auxiliary.value = false }
        assertPermission(true, auxiliary = false)
        rule.runOnIdle { auxiliary.value = true }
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
        // Less than 1% visible remains in the layout but must not enable card work.
        rule.runOnIdle { offset = 199 }
        assertPermission(false)
        rule.runOnIdle { offset = 196 }
        assertPermission(true)
        rule.runOnIdle { pageActive = false }
        assertPermission(false)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        rule.onNodeWithText("cover:false").assertExists()
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        rule.onNodeWithText("cover:false").assertExists()
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        rule.onNodeWithText("cover:false").assertExists()
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        rule.onNodeWithText("cover:false").assertExists()
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        rule.onNodeWithText("cover:false").assertExists()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        rule.onNodeWithText("cover:false").assertExists()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        rule.runOnIdle { pageActive = true }
        assertPermission(true)
        rule.runOnIdle { offset = 220 }
        assertPermission(false)
        rule.runOnIdle { offset = 0 }
        assertPermission(true)
    }

    @Test
    fun cardsOutsideHomeKeepIndependentVisibilityEvenForTheSameVideo() {
        rule.setContent {
            CompositionLocalProvider(LocalDensity provides Density(1f)) {
                Column {
                    Box(Modifier.size(200.dp).clipToBounds()) {
                        VisibilityCard(label = "visible")
                    }
                    Box(Modifier.size(200.dp).clipToBounds()) {
                        VisibilityCard(Modifier.offset { IntOffset(0, 220) }, label = "hidden")
                    }
                }
            }
        }
        rule.onNodeWithText("visible:true").assertExists()
        rule.onNodeWithText("hidden:false").assertExists()
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    private fun assertPermission(allowed: Boolean) {
=======
    private fun assertPermission(allowed: Boolean, auxiliary: Boolean = allowed) {
        rule.onNodeWithText("aux:$auxiliary").assertExists()
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    private fun assertPermission(allowed: Boolean, auxiliary: Boolean = allowed) {
        rule.onNodeWithText("aux:$auxiliary").assertExists()
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    private fun assertPermission(allowed: Boolean, auxiliary: Boolean = allowed) {
        rule.onNodeWithText("aux:$auxiliary").assertExists()
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    private fun assertPermission(allowed: Boolean, auxiliary: Boolean = allowed) {
        rule.onNodeWithText("aux:$auxiliary").assertExists()
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    private fun assertPermission(allowed: Boolean, auxiliary: Boolean = allowed) {
        rule.onNodeWithText("aux:$auxiliary").assertExists()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    private fun assertPermission(allowed: Boolean, auxiliary: Boolean = allowed) {
        rule.onNodeWithText("aux:$auxiliary").assertExists()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        rule.onNodeWithText("home:$allowed").assertExists()
        rule.onNodeWithText("card:$allowed", useUnmergedTree = true).assertExists()
    }

    @Composable
    private fun VisibilityCard(
        modifier: Modifier = Modifier,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        pageActive: Boolean = true,
        label: String = "card",
    ) {
        val visibility = rememberVideoCardVisibility("BV_same", 1L)
        Box(modifier.size(200.dp).then(visibility.observerModifier)) {
            BasicText("$label:${visibility.visible && pageActive}")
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
        label: String = "card",
    ) {
        val visibility = rememberVideoCardVisibility("BV_same", 1L)
        val allowed = rememberCardImageWorkAllowed(visibility)
        Box(modifier.size(200.dp).then(visibility.observerModifier)) {
            BasicText("$label:${allowed.value}")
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
    }
}
