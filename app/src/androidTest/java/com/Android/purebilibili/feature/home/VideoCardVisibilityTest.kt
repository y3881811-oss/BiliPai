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
import androidx.compose.runtime.remember
=======
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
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
import com.android.purebilibili.feature.home.components.cards.LocalHomeCardVisibility
import com.android.purebilibili.feature.home.components.cards.VideoCardVisibilityState
=======
import com.android.purebilibili.core.ui.components.LocalPageImageLoadingAllowed
import com.android.purebilibili.feature.home.components.cards.LocalHomeCardAuxiliaryWorkAllowed
import com.android.purebilibili.feature.home.components.cards.rememberCardImageWorkAllowed
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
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
        rule.setContent {
            CompositionLocalProvider(LocalDensity provides Density(1f)) {
                val visibility = remember { VideoCardVisibilityState() }
                Column {
                    BasicText("home:${visibility.visible && pageActive}")
                    Box(Modifier.size(200.dp).clipToBounds()) {
                        CompositionLocalProvider(LocalHomeCardVisibility provides visibility) {
                            VisibilityCard(Modifier.offset { IntOffset(0, offset) }, pageActive)
=======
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
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
                        }
                    }
                }
            }
        }
        assertPermission(false)
<<<<<<< HEAD
        rule.runOnIdle { offset = 0 }
        assertPermission(true)
=======
        rule.onNodeWithText("cover:true").assertExists()
        rule.runOnIdle { offset = 0 }
        assertPermission(true)
        rule.runOnIdle { auxiliary.value = false }
        assertPermission(true, auxiliary = false)
        rule.runOnIdle { auxiliary.value = true }
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
        // Less than 1% visible remains in the layout but must not enable card work.
        rule.runOnIdle { offset = 199 }
        assertPermission(false)
        rule.runOnIdle { offset = 196 }
        assertPermission(true)
        rule.runOnIdle { pageActive = false }
        assertPermission(false)
<<<<<<< HEAD
=======
        rule.onNodeWithText("cover:false").assertExists()
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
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
    private fun assertPermission(allowed: Boolean) {
=======
    private fun assertPermission(allowed: Boolean, auxiliary: Boolean = allowed) {
        rule.onNodeWithText("aux:$auxiliary").assertExists()
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
        rule.onNodeWithText("home:$allowed").assertExists()
        rule.onNodeWithText("card:$allowed", useUnmergedTree = true).assertExists()
    }

    @Composable
    private fun VisibilityCard(
        modifier: Modifier = Modifier,
<<<<<<< HEAD
        pageActive: Boolean = true,
        label: String = "card",
    ) {
        val visibility = rememberVideoCardVisibility("BV_same", 1L)
        Box(modifier.size(200.dp).then(visibility.observerModifier)) {
            BasicText("$label:${visibility.visible && pageActive}")
=======
        label: String = "card",
    ) {
        val visibility = rememberVideoCardVisibility("BV_same", 1L)
        val allowed = rememberCardImageWorkAllowed(visibility)
        Box(modifier.size(200.dp).then(visibility.observerModifier)) {
            BasicText("$label:${allowed.value}")
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
        }
    }
}
