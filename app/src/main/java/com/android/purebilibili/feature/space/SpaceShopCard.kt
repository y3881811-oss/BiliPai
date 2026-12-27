package com.android.purebilibili.feature.space

import com.android.purebilibili.core.ui.components.PageAwareAsyncImage
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.data.repository.SpaceShopProduct
import com.android.purebilibili.data.repository.shopWebUrl
import com.android.purebilibili.R
import androidx.compose.ui.res.stringResource

internal val LocalShopContainerMotionEnabled = androidx.compose.runtime.staticCompositionLocalOf { false }

@Composable
internal fun SpaceShopCard(product: SpaceShopProduct, onWebClick: (String, String) -> Unit, modifier: Modifier = Modifier) {
    val target = shopWebUrl(product.url)
    val key = target?.let { com.android.purebilibili.navigation3.BiliPaiNavKey.Web(it, product.title) }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val sources = com.android.purebilibili.feature.live.LocalLiveCardContainerSources.current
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
    val container = com.android.purebilibili.feature.live.rememberLiveCardContainerTransition(
        roomId = 0L,
        title = product.title,
        hostName = "",
        color = MaterialTheme.colorScheme.surface,
        cornerRadius = 6.dp,
        enabled = LocalShopContainerMotionEnabled.current && target != null && !com.android.purebilibili.feature.web.shouldOpenWebUrlExternally(target),
        containerTarget = key,
        onClick = {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            key?.let { sources?.sources?.get(it)?.previewImageUrl = product.cover }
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
            target?.let { onWebClick(it, product.title) }
        },
    )
    Column(
        modifier.then(container.modifier).clip(RoundedCornerShape(6.dp))
            .clickable(enabled = target != null, onClick = container.onClick),
    ) {
        PageAwareAsyncImage(model = product.cover, contentDescription = product.title,
            contentScale = ContentScale.Crop, modifier = Modifier.fillMaxWidth().aspectRatio(1f))
        Column(Modifier.padding(8.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
            AppText(product.title, maxLines = 2, overflow = TextOverflow.Ellipsis)
            if (product.labels.isNotBlank()) AppText(product.labels, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
            if (product.price.isNotBlank()) AppText(product.price, color = MaterialTheme.colorScheme.error)
            if (product.benefits.isNotBlank()) AppText(product.benefits, style = MaterialTheme.typography.labelSmall)
            if (product.source.isNotBlank()) AppText(stringResource(R.string.w14_spc_from_source_fmt, product.source), style = MaterialTheme.typography.labelSmall)
        }
    }
}
