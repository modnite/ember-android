package org.hearth.ember.ui.hearth.chat

import androidx.compose.ui.draw.drawBehind
import androidx.compose.foundation.border
import org.hearth.ember.ui.hearth.sideEdges

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.hearth.ember.ui.hearth.*

enum class AttachKind(val label: String, val icon: ImageVector) {
    Photos("Photos and videos", Icons.Filled.PhotoLibrary), Camera("Take a photo", Icons.Filled.PhotoCamera),
    Video("Record a video", Icons.Filled.Videocam), File("File", Icons.Filled.InsertDriveFile),
    Voice("Voice note", Icons.Filled.Mic), Nudge("Nudge", Icons.Filled.Vibration),
    Gifs("GIFs", Icons.Filled.Gif), Stickers("Stickers", Icons.Filled.EmojiEmotions),
}

@Immutable
data class SendPreview(val hd: Boolean, val caption: String)

/** .sheet: the bottom sheet over the dimmed conversation. [behind] is the conversation (title bar and transcript). */
@Composable
fun AttachSheet(
    preview: SendPreview, onPick: (AttachKind) -> Unit, onQuality: (hd: Boolean) -> Unit, onCaption: (String) -> Unit, onDismiss: () -> Unit,
    modifier: Modifier = Modifier, behind: @Composable () -> Unit,
) {
    // The sheet follows the finger: drag it down to close it, let go early and it springs back.
    val drag = rememberSheetDrag(onDismiss)
    Box(modifier.fillMaxSize()) {
        behind()
        Box(Modifier.fillMaxSize().graphicsLayer { alpha = drag.shown }.background(H.Scrim).clickable { drag.dismiss() })
        Column(
            Modifier.align(Alignment.BottomCenter).fillMaxWidth().sheetOffset(drag).sheetHandle(drag).clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp)).background(H.Wall).border(1.dp, H.Line, RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp))
                .navigationBarsPadding().padding(start = 16.dp + sideEdges().first, end = 16.dp + sideEdges().second, top = 14.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            // The same top as the emoji, GIF and sticker drawer: grabber, then the title underlined in the accent like a picked tab.
            Box(Modifier.align(Alignment.CenterHorizontally).size(40.dp, 4.dp).clip(RoundedCornerShape(2.dp)).background(H.SwitchOff))
            Text(
                "Attach", style = H.bold.copy(color = H.Section),
                modifier = Modifier.drawBehind { drawLine(H.Accent, androidx.compose.ui.geometry.Offset(0f, size.height), androidx.compose.ui.geometry.Offset(size.width, size.height), 2.dp.toPx()) },
            )
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                AttachKind.entries.chunked(4).forEach { rowKinds ->
                    Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        rowKinds.forEach { k ->
                            Column(Modifier.weight(1f).clickable { onPick(k) }, horizontalAlignment = Alignment.CenterHorizontally) {
                                Box(Modifier.size(52.dp).clip(RoundedCornerShape(16.dp)).background(H.ChipFill), contentAlignment = Alignment.Center) {
                                    Icon(k.icon, null, tint = H.Accent, modifier = Modifier.size(26.dp))
                                }
                                Text(k.label, style = H.body.copy(fontSize = 12.sp, lineHeight = 16.sp), textAlign = TextAlign.Center, modifier = Modifier.padding(top = 4.dp))
                            }
                        }
                    }
                }
            }
            HearthCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Preview before sending", style = H.bold.copy(color = H.Section), modifier = Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    PillButton("HD", if (preview.hd) ButtonKind.Primary else ButtonKind.Plain) { onQuality(true) }
                    PillButton("Standard", if (preview.hd) ButtonKind.Plain else ButtonKind.Primary) { onQuality(false) }
                }
                HearthField(preview.caption, onCaption, "Add a caption…")
            }
        }
    }
}
