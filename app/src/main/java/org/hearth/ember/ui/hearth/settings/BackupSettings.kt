package org.hearth.ember.ui.hearth.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Dns
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.PermMedia
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.SyncAlt
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.hearth.ember.ui.hearth.CapsTitle
import org.hearth.ember.ui.hearth.H
import org.hearth.ember.ui.hearth.HearthCard
import org.hearth.ember.ui.hearth.SettingRow
import org.hearth.ember.ui.hearth.Tag

@Immutable
data class BackupState(
    val quotaMb: Int, val fileMaxMb: Int, val usedMb: Int,
    val scheduleOn: Boolean, val scheduleValue: String, val chatHistory: Boolean, val media: Boolean, val keepLast: Int, val keyCipher: String,
)

@Composable
fun BackupSettingsView(
    state: BackupState, onBack: () -> Unit,
    onThisServer: () -> Unit, onFolder: () -> Unit, onWebDav: () -> Unit, onS3: () -> Unit, onFtp: () -> Unit, onSftp: () -> Unit,
    onSchedule: (Boolean) -> Unit, onScheduleEdit: () -> Unit, onChatHistory: (Boolean) -> Unit, onMedia: (Boolean) -> Unit,
    onKeepLast: () -> Unit, onKey: () -> Unit, onRestore: () -> Unit,
) {
    SettingsPage("Backup and encryption", onBack) {
        Column(
            Modifier.padding(start = 14.dp, end = 14.dp, top = 12.dp).fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color(0xFFE6F2F9))
                .border(1.dp, H.CardLine, RoundedCornerShape(10.dp)).padding(horizontal = 13.dp, vertical = 11.dp),
            verticalArrangement = Arrangement.spacedBy(7.dp),
        ) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                Text("Hearth server", style = H.bold, modifier = Modifier.weight(1f))
                Tag("quota ${state.quotaMb} MB \u00B7 file max ${state.fileMaxMb} MB", device = false)
            }
            Box(Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)).background(Color(0xFFCFE3EF))) {
                Box(Modifier.fillMaxHeight().fillMaxWidth(state.usedMb.toFloat() / state.quotaMb).clip(RoundedCornerShape(4.dp)).background(H.Accent))
            }
            Text("${state.usedMb} MB used", style = H.small)
        }
        CapsTitle("Places")
        SettingRow(Icons.Filled.Dns, "This server", onClick = onThisServer)
        SettingRow(Icons.Filled.Folder, "Folder or cloud drive", "Drive, OneDrive, Proton, Dropbox through their apps", onClick = onFolder)
        SettingRow(Icons.Filled.Cloud, "WebDAV or Nextcloud", onClick = onWebDav)
        SettingRow(Icons.Filled.Storage, "S3-compatible storage", "Bucket, key, secret", onClick = onS3)
        SettingRow(Icons.Filled.SyncAlt, "FTP or FTPS", "Host, user, password", onClick = onFtp)
        SettingRow(Icons.Filled.Terminal, "SFTP", "Host, user, key", onClick = onSftp)
        CapsTitle("Schedule and contents")
        SwitchRow(Icons.Filled.Schedule, "Schedule", state.scheduleOn, onSchedule, value = state.scheduleValue)
        SwitchRow(Icons.Filled.History, "Chat history", state.chatHistory, onChatHistory)
        SwitchRow(Icons.Filled.PermMedia, "Pictures, videos and files", state.media, onMedia)
        SettingRow(Icons.Filled.Inventory2, "Keep the last ${state.keepLast}", onClick = onKeepLast)
        SettingRow(Icons.Filled.Key, "Backup key", state.keyCipher, onClick = onKey)
        SettingRow(Icons.Filled.Restore, "Restore", onClick = onRestore)
    }
}
