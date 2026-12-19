package org.hearth.ember.ui.hearth.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.hearth.ember.ui.hearth.*

@Immutable
data class MessageAction(val label: String, val danger: Boolean = false)

/**
 * Multi-select title bar plus the reaction bar and action menu over the chosen message. [behind] is the transcript
 * (the chosen bubble drawn with selected = true). Tapping outside the menus calls [onDismiss].
 */
@Composable
fun MessageActionsView(
    selectedCount: Int, reactions: List<String>, actions: List<MessageAction>,
    onClose: () -> Unit, onBarWord: (String) -> Unit, onReact: (String) -> Unit, onMore: () -> Unit, onAction: (MessageAction) -> Unit,
    modifier: Modifier = Modifier, menuTop: androidx.compose.ui.unit.Dp = 210.dp,
    barWords: List<String> = listOf("Reply", "Forward", "Delete"), behind: @Composable () -> Unit,
) {
    Column(modifier.fillMaxSize()) {
        Row(
            Modifier.fillMaxWidth().background(H.bar).statusBarsPadding().padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text("✕", style = H.body.copy(color = Color.White), modifier = Modifier.clickable(onClick = onClose))
            Text("$selectedCount selected", style = H.title.copy(fontSize = 17.sp), modifier = Modifier.weight(1f))
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                barWords.forEachIndexed { i, w ->
                    if (i > 0) Text("·", style = H.body.copy(fontSize = 13.sp, color = Color.White))
                    BarWord(w) { onBarWord(w) }
                }
            }
        }
        Box(Modifier.weight(1f).fillMaxWidth().background(H.Wall)) {
            behind()
            // The gap above the menus is a plain box, so a tap there still reaches the transcript behind.
            if (reactions.isNotEmpty() || actions.isNotEmpty()) Box(Modifier.padding(top = (menuTop - 51.dp).coerceAtLeast(0.dp), start = 28.dp, end = 28.dp)) { Column(
                Modifier.verticalScroll(androidx.compose.foundation.rememberScrollState()).padding(bottom = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                if (reactions.isNotEmpty()) Row(
                    Modifier.fillMaxWidth().menuBox(26.dp).padding(horizontal = 6.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceAround, verticalAlignment = Alignment.CenterVertically,
                ) {
                    reactions.forEach { e -> Text(e, style = H.body.copy(fontSize = 17.sp), modifier = Modifier.clickable { onReact(e) }) }
                    Text("＋ more", style = H.body.copy(fontSize = 15.sp), modifier = Modifier.clickable(onClick = onMore))
                }
                if (actions.isNotEmpty()) Column(Modifier.fillMaxWidth().menuBox(10.dp)) {
                    actions.forEachIndexed { i, a ->
                        Text(
                            a.label, style = H.body.copy(fontSize = 15.sp, lineHeight = 20.sp, color = if (a.danger) Color(0xFFC0392B) else H.Text),
                            modifier = Modifier.fillMaxWidth().clickable { onAction(a) }
                                .then(if (i < actions.lastIndex) Modifier.drawBehind { drawLine(H.LineMenu, Offset(0f, size.height - 0.5f), Offset(size.width, size.height - 0.5f), 1.dp.toPx()) } else Modifier)
                                .padding(horizontal = 16.dp, vertical = 11.dp),
                        )
                    }
                }
            } }
        }
    }
}

/** .menu: white, 1 px #9bb7c7 edge, soft drop shadow. */
private fun Modifier.menuBox(radius: androidx.compose.ui.unit.Dp): Modifier {
    val s = RoundedCornerShape(radius)
    return shadow(8.dp, s).clip(s).background(Color.White).border(1.dp, Color(0xFF9BB7C7), s)
}
