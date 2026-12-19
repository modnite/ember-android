package org.hearth.ember.ui.hearth.call

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CallEnd
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material.icons.filled.PictureInPictureAlt
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material.icons.filled.VideocamOff
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.hearth.ember.ui.hearth.ButtonKind
import org.hearth.ember.ui.hearth.FramedTile
import org.hearth.ember.ui.hearth.H
import org.hearth.ember.ui.hearth.NoticeStrip
import org.hearth.ember.ui.hearth.PillButton
import org.hearth.ember.ui.hearth.home.PictureFill

/* MobileC panel 4 (incoming call) and MobileB panels 7 and 8 (pre-call, in-call). Stateless. */

private val GreenAnswer = Color(0xFF2E9E4F)
private val RedDecline = Color(0xFFC0392B)
private val SpeakRing = Color(0xFF4CC04C)
private val MicGreen = Color(0xFF3FB53F)
private val PanelDark = Color(0xFF1A2736)
private val PanelEdge = Color(0xFF2A3A48)
private val TileDark = Color(0xFF243240)

/** The ringing screen. */
@Composable
fun IncomingCallView(state: IncomingCallState, onDecline: () -> Unit, onAnswer: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF1F6F98), H.Dark))).statusBarsPadding().navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.height(120.dp))
        Text(state.kindLabel, style = H.body.copy(fontSize = 13.sp, color = Color.White.copy(alpha = 0.8f)))
        FramedTile(130.dp, online = true) { PictureFill(state.picture) }
        Text(state.title, style = H.body.copy(fontSize = 24.sp, lineHeight = 32.sp, color = Color.White), modifier = Modifier.padding(top = 16.dp))
        val who = buildString {
            append(state.caller).append(" is calling")
            if (state.others.isNotEmpty()) append(" · ").append(state.others.joinToString(", ")).append(" in the call")
        }
        Text(who, style = H.body.copy(color = Color.White.copy(alpha = 0.85f)), modifier = Modifier.padding(top = 4.dp))
        Spacer(Modifier.weight(1f))
        Row(Modifier.padding(bottom = 90.dp), horizontalArrangement = Arrangement.spacedBy(70.dp)) {
            RoundCallButton("Decline", Icons.Filled.CallEnd, RedDecline, 70.dp, onDecline)
            RoundCallButton("Answer", Icons.Filled.Call, GreenAnswer, 70.dp, onAnswer)
        }
    }
}

/** A round call button: Material icon with its word under it, inside the circle. */
@Composable
fun RoundCallButton(label: String, icon: ImageVector, fill: Color, size: androidx.compose.ui.unit.Dp, onClick: () -> Unit, modifier: Modifier = Modifier, ink: Color = H.DarkText) {
    Column(
        modifier.size(size).clip(CircleShape).background(fill).clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center,
    ) {
        Icon(icon, null, tint = ink, modifier = Modifier.size(if (size >= 66.dp) 26.dp else 20.dp))
        Text(label, style = H.body.copy(fontSize = 11.sp, lineHeight = 14.sp, color = ink), maxLines = 1)
    }
}

/** Pre-call screen: camera preview, lens pills, microphone meter, audio output, then Join with camera off / Join call. One kind of call: a video call where anyone can keep the camera off. */
@Composable
fun PreCallView(
    state: PreCallState,
    onBack: () -> Unit,
    onLens: (String) -> Unit,
    onAudioOutput: () -> Unit,
    onJoinCameraOff: () -> Unit,
    onJoin: () -> Unit,
    modifier: Modifier = Modifier,
    preview: @Composable BoxScope.() -> Unit = {},
) {
    Column(
        modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF27303F), H.Dark))).statusBarsPadding().navigationBarsPadding(),
    ) {
        Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.AutoMirrored.Filled.ArrowBackIos, "Back", tint = H.DarkText, modifier = Modifier.size(12.dp).clickable(onClick = onBack))
            Text(state.title, style = H.bold.copy(color = H.DarkText), maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        val lens = state.lenses.firstOrNull { it.id == state.selectedLensId }
        Box(
            Modifier.padding(horizontal = 20.dp, vertical = 6.dp).fillMaxWidth().height(330.dp).clip(RoundedCornerShape(20.dp))
                .background(PanelDark).border(2.dp, H.Accent, RoundedCornerShape(20.dp)),
        ) {
            preview()
            if (lens != null) Text(
                "Camera preview · ${if (lens.front) "front" else "rear"} lens",
                style = H.body.copy(fontSize = 12.sp, lineHeight = 16.sp, color = H.DarkText), modifier = Modifier.align(Alignment.BottomStart).padding(12.dp),
            )
        }
        if (state.lenses.isNotEmpty()) Row(
            Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
        ) {
            state.lenses.forEach { l -> PillButton(l.label, if (l.id == state.selectedLensId) ButtonKind.Primary else ButtonKind.Plain, onClick = { onLens(l.id) }) }
        }
        Column(
            Modifier.padding(horizontal = 20.dp).fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(PanelDark)
                .border(1.dp, PanelEdge, RoundedCornerShape(10.dp)).padding(horizontal = 13.dp, vertical = 11.dp),
            verticalArrangement = Arrangement.spacedBy(7.dp),
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("Microphone", style = H.body.copy(color = H.DarkText))
                Box(Modifier.weight(1f).height(8.dp).clip(RoundedCornerShape(4.dp)).background(PanelEdge)) {
                    Box(Modifier.fillMaxHeight().fillMaxWidth(state.micLevel.coerceIn(0f, 1f)).clip(RoundedCornerShape(4.dp)).background(MicGreen))
                }
            }
            Row(Modifier.fillMaxWidth().clickable(onClick = onAudioOutput), verticalAlignment = Alignment.CenterVertically) {
                Text("Audio output", style = H.body.copy(color = H.DarkText))
                Spacer(Modifier.weight(1f))
                Text("${state.audioRoute} ▾", style = H.bold.copy(color = H.DarkText))
            }
        }
        Spacer(Modifier.weight(1f))
        Row(Modifier.fillMaxWidth().padding(18.dp), horizontalArrangement = Arrangement.spacedBy(22.dp, Alignment.CenterHorizontally), verticalAlignment = Alignment.CenterVertically) {
            PillButton("Join with camera off", ButtonKind.Plain, Modifier.height(44.dp), onClick = onJoinCameraOff)
            PillButton("Join call", ButtonKind.Primary, Modifier.height(44.dp), onClick = onJoin)
        }
    }
}


/** In-call screen: title with count and time, a dismissable notice, the tiles, the pill row and the round buttons. */
@Composable
fun InCallView(
    state: InCallState,
    onBack: () -> Unit,
    onDismissNotice: () -> Unit,
    onFit: () -> Unit,
    onShareScreen: () -> Unit,
    onQuality: () -> Unit,
    onMute: () -> Unit,
    onCamera: () -> Unit,
    onAudio: () -> Unit,
    onPip: () -> Unit,
    onLeave: () -> Unit,
    modifier: Modifier = Modifier,
    /** Draws a participant's video over the tile; leave empty for the plain tile. */
    video: @Composable BoxScope.(CallParticipant) -> Unit = {},
) {
    Column(modifier.fillMaxSize().background(H.Dark).statusBarsPadding().navigationBarsPadding()) {
        Row(Modifier.padding(horizontal = 16.dp, vertical = 14.dp), horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.AutoMirrored.Filled.ArrowBackIos, "Back", tint = H.DarkText, modifier = Modifier.size(12.dp).clickable(onClick = onBack))
            Column(Modifier.weight(1f)) {
                Text(state.title, style = H.bold.copy(color = H.DarkText), maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text("${state.connected} connected · ${state.elapsedText}", style = H.body.copy(fontSize = 12.sp, lineHeight = 16.sp, color = H.DarkText.copy(alpha = 0.8f)))
            }
            if (state.securityTag != null) Text(
                state.securityTag, style = H.body.copy(fontSize = 11.sp, lineHeight = 15.sp, color = H.DarkText),
                modifier = Modifier.clip(RoundedCornerShape(9.dp)).background(PanelEdge).padding(horizontal = 8.dp, vertical = 2.dp),
            )
        }
        if (state.notice != null) NoticeStrip(state.notice, onClose = onDismissNotice)
        Tiles(state.participants, video, Modifier.weight(1f).padding(horizontal = 12.dp, vertical = 10.dp))
        Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 4.dp), horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)) {
            PillButton(if (state.fitVideo) "Fit" else "Fill", ButtonKind.Plain, onClick = onFit)
            PillButton("Share screen", if (state.sharingScreen) ButtonKind.Primary else ButtonKind.Plain, onClick = onShareScreen)
            PillButton("Quality: ${state.qualityLabel}", ButtonKind.Plain, onClick = onQuality)
        }
        Row(Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp, top = 14.dp, bottom = 26.dp), horizontalArrangement = Arrangement.SpaceAround) {
            val off = Color(0xFFE8F1F7)
            if (state.micMuted) RoundCallButton("Unmute", Icons.Filled.MicOff, off, 56.dp, onMute, ink = H.Dark)
            else RoundCallButton("Mute", Icons.Filled.Mic, PanelEdge, 56.dp, onMute)
            if (state.cameraOn) RoundCallButton("Camera", Icons.Filled.Videocam, PanelEdge, 56.dp, onCamera)
            else RoundCallButton("Camera", Icons.Filled.VideocamOff, PanelEdge, 56.dp, onCamera)
            RoundCallButton("Audio", Icons.AutoMirrored.Filled.VolumeUp, PanelEdge, 56.dp, onAudio)
            if (state.pipAvailable) RoundCallButton("PiP", Icons.Filled.PictureInPictureAlt, PanelEdge, 56.dp, onPip)
            RoundCallButton("Leave", Icons.Filled.CallEnd, RedDecline, 56.dp, onLeave)
        }
    }
}

/** The featured tile (whoever speaks, else the first remote person) across the top, the rest two to a row below. */
@Composable
private fun Tiles(people: List<CallParticipant>, video: @Composable BoxScope.(CallParticipant) -> Unit, modifier: Modifier) {
    if (people.isEmpty()) { Box(modifier); return }
    val featured = people.firstOrNull { it.speaking && !it.isLocal } ?: people.firstOrNull { !it.isLocal } ?: people.first()
    val rest = people.filter { it !== featured }
    val many = rest.size > 4
    Column(modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Tile(featured, video, if (rest.isEmpty()) Modifier.weight(1f) else if (many) Modifier.height(260.dp) else Modifier.weight(1.4f), featuredTile = true)
        if (rest.isNotEmpty()) {
            val grid = Modifier.then(if (many) Modifier.height(150.dp * ((rest.size + 1) / 2)) else Modifier.weight(1f))
            Column(
                (if (many) Modifier.weight(1f).verticalScroll(rememberScrollState()) else grid),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                rest.chunked(2).forEach { pair ->
                    Row(if (many) Modifier.height(150.dp) else Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        pair.forEach { Tile(it, video, Modifier.weight(1f).fillMaxHeight()) }
                        if (pair.size == 1) Spacer(Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun Tile(p: CallParticipant, video: @Composable BoxScope.(CallParticipant) -> Unit, modifier: Modifier, featuredTile: Boolean = false) {
    val shape = RoundedCornerShape(16.dp)
    val fill = if (featuredTile) Brush.linearGradient(listOf(Color(0xFF3B4A63), Color(0xFF27303F))) else Brush.linearGradient(listOf(TileDark, TileDark))
    Box(modifier.fillMaxWidth().clip(shape).background(fill).then(if (p.speaking) Modifier.border(BorderStroke(3.dp, SpeakRing), shape) else Modifier)) {
        video(p)
        val status = buildList {
            if (p.speaking) add("speaking")
            if (p.muted) add("muted")
            if (p.cameraOff) add("camera off")
        }
        val label = (listOf(p.name) + status).joinToString(" · ")
        Text(label, style = H.body.copy(color = H.DarkText), maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.align(Alignment.BottomStart).padding(10.dp))
    }
}
