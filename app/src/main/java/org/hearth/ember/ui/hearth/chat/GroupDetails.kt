package org.hearth.ember.ui.hearth.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.hearth.ember.ui.hearth.*
import org.hearth.ember.ui.hearth.home.Picture
import org.hearth.ember.ui.hearth.home.PictureFill

@Immutable
data class GroupMember(
    val id: String, val name: String, val status: String, val picture: Picture, val online: Boolean,
    val maker: Boolean = false, val canMakeMaker: Boolean = false, val canRemove: Boolean = false,
)

@Immutable
data class GroupInfo(
    val name: String, val topic: String?, val picture: Picture, val members: List<GroupMember>,
    val mediaCount: String, val muteValue: String, val notifyValue: String, val encrypted: Boolean,
)

@Composable
fun GroupDetailsView(
    g: GroupInfo, onBack: () -> Unit, onEdit: () -> Unit, onChangePicture: () -> Unit, onMakeMaker: (GroupMember) -> Unit,
    onRemove: (GroupMember) -> Unit, onAddPeople: () -> Unit, onMedia: () -> Unit, onMute: () -> Unit, onNotify: () -> Unit,
    onInvite: () -> Unit, onEncryption: () -> Unit, onArchive: () -> Unit, onLeave: () -> Unit, modifier: Modifier = Modifier,
) {
    Column(modifier.fillMaxSize().background(Color.White)) {
        TitleBar(g.name, onBack) { BarWord("Edit", onEdit) }
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
            Row(
                Modifier.fillMaxWidth().background(Color(0xFFE6F2F9)).padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                FramedTile(72.dp, true) { PictureFill(g.picture) }
                Column {
                    Text(g.name, style = H.bold.copy(fontSize = 17.sp, lineHeight = 22.sp))
                    if (g.topic != null) Text("Topic: ${g.topic}", style = H.small.copy(color = H.ReplyText))
                    Box(Modifier.padding(top = 4.dp)) { SmallPill("Change picture", onChangePicture) }
                }
            }
            CapsTitle("${g.members.size} members", Modifier.padding(top = 0.dp))
            g.members.forEach { m ->
                PersonRow(if (m.maker) "${m.name} · maker" else m.name, m.status, m.picture, m.online) {
                    if (m.canMakeMaker) Text("Make maker", style = H.body.copy(fontSize = 12.sp, color = H.Typing), modifier = Modifier.clickable { onMakeMaker(m) })
                    if (m.canRemove) Text("Remove", style = H.body.copy(fontSize = 12.sp, color = Color(0xFFAA3333)), modifier = Modifier.padding(start = 0.dp).clickable { onRemove(m) })
                }
            }
            Text(
                "＋ Add people (your contacts)", style = H.bold.copy(color = H.Accent),
                modifier = Modifier.fillMaxWidth().clickable(onClick = onAddPeople).padding(horizontal = 16.dp, vertical = 8.dp),
            )
            SettingRow(Icons.Filled.PermMedia, "Shared media, files, voice", g.mediaCount, onClick = onMedia)
            SettingRow(Icons.Filled.NotificationsOff, "Mute this chat", g.muteValue, tag = { Tag("server, all devices") }, onClick = onMute)
            SettingRow(Icons.Filled.Notifications, "Notify me", g.notifyValue, tag = { Tag("server, all devices") }, onClick = onNotify)
            SettingRow(Icons.Filled.Link, "Invite someone by link", tag = { Tag("server") }, onClick = onInvite)
            if (g.encrypted) SettingRow(Icons.Filled.Lock, "End-to-end encrypted", onClick = onEncryption)
            SettingRow(Icons.Filled.Archive, "Archive this chat", onClick = onArchive)
            SettingRow(Icons.AutoMirrored.Filled.ExitToApp, "Leave group", danger = true, onClick = onLeave)
        }
    }
}
