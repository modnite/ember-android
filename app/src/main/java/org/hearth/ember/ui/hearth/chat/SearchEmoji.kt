package org.hearth.ember.ui.hearth.chat

import org.hearth.ember.ui.hearth.sideEdges

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.hearth.ember.ui.hearth.*
import org.hearth.ember.ui.hearth.home.Picture

@Immutable
data class ChatHit(val id: String, val title: String, val line: String, val picture: Picture, val online: Boolean)

@Immutable
data class MessageHit(val id: String, val title: String, val text: String, val day: String)

/** Search results: the query sits in the title bar; CHATS then MESSAGES with the matched word highlighted. */
@Composable
fun SearchResultsView(
    query: String, onQuery: (String) -> Unit, chats: List<ChatHit>, messages: List<MessageHit>,
    onBack: () -> Unit, onChat: (ChatHit) -> Unit, onMessage: (MessageHit) -> Unit, modifier: Modifier = Modifier,
) {
    Column(modifier.background(Color.White)) {
        Row(
            Modifier.fillMaxWidth().background(H.bar).statusBarsPadding().padding(start = 16.dp + sideEdges().first, end = 16.dp + sideEdges().second, top = 14.dp, bottom = 14.dp),
            verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text("‹", style = H.body.copy(fontSize = 22.sp, color = Color.White), modifier = Modifier.clickable(onClick = onBack))
            BasicTextField(
                query, onQuery, singleLine = true, textStyle = H.body.copy(fontSize = 13.sp, color = Color(0xFF6D6D6D)), cursorBrush = SolidColor(H.Accent),
                modifier = Modifier.weight(1f).clip(RoundedCornerShape(16.dp)).background(Color.White).padding(horizontal = 12.dp, vertical = 6.dp),
            )
        }
        Column(Modifier.padding(start = sideEdges().first, end = sideEdges().second)) {
        if (chats.isNotEmpty()) {
            CapsTitle("Chats")
            chats.forEach { c -> PersonRow(c.title, c.line, c.picture, c.online, tileSize = 48.dp, onClick = { onChat(c) }) }
        }
        if (messages.isNotEmpty()) {
            CapsTitle("Messages")
            messages.forEach { m ->
                Row(
                    Modifier.fillMaxWidth().clickable { onMessage(m) }.padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(11.dp),
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(m.title, style = H.bold, maxLines = 1)
                        Text(highlight(m.text, query), style = H.small.copy(color = H.TextSoft), maxLines = 1)
                    }
                    Text(m.day, style = H.body.copy(fontSize = 11.sp, color = H.TextFaint))
                }
            }
        }
        }
    }
}

private fun highlight(text: String, q: String) = buildAnnotatedString {
    val i = if (q.isEmpty()) -1 else text.indexOf(q, ignoreCase = true)
    if (i < 0) append(text) else {
        append(text.substring(0, i))
        withStyle(SpanStyle(background = Color(0xFFFFE27A), fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold)) { append(text.substring(i, i + q.length)) }
        append(text.substring(i + q.length))
    }
}

/** The emoji / stickers / GIFs panel at the bottom: tabs with an underline on the active one, a search field, a grid of [items]. */
@Composable
fun EmojiPanel(
    tabs: List<String>, selectedTab: Int, onTab: (Int) -> Unit, search: String, onSearch: (String) -> Unit,
    items: List<String>, onPick: (String) -> Unit, modifier: Modifier = Modifier, searchHint: String = "Search emoji",
    body: (@Composable () -> Unit)? = null,
) {
    val shape = RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp)
    Column(
        modifier.fillMaxWidth().clip(shape).background(Color(0xFFF4F9FC)).border(1.dp, H.Line, shape)
            .padding(start = 16.dp + sideEdges().first, end = 16.dp + sideEdges().second, top = 14.dp, bottom = 12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
            tabs.forEachIndexed { i, t ->
                Text(
                    t, style = H.bold.copy(color = H.Section),
                    modifier = Modifier.clickable { onTab(i) }.then(
                        if (i == selectedTab) Modifier.drawBehind { drawLine(H.Accent, Offset(0f, size.height), Offset(size.width, size.height), 2.dp.toPx()) } else Modifier,
                    ),
                )
            }
        }
        if (body != null) { Box(Modifier.weight(1f).fillMaxWidth()) { body() }; return@Column }
        HearthField(search, onSearch, searchHint)
        LazyVerticalGrid(GridCells.Fixed(8), Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(items) { e ->
                Box(Modifier.aspectRatio(1f).clickable { onPick(e) }, contentAlignment = Alignment.Center) {
                    Text(e, style = H.body.copy(fontSize = 24.sp, lineHeight = 28.sp), textAlign = TextAlign.Center)
                }
            }
        }
    }
}
