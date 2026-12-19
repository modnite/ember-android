package org.hearth.ember.ui.hearth.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
    val places: List<PlaceItem> = emptyList(), val serverAdded: Boolean = false,
    val backUpNowValue: String? = null, val activity: String? = null, val progress: Float? = null, val canCancel: Boolean = false,
    val encryption: String? = null,
)

/** A place backups already go to, with how the last backup there went. */
@Immutable
data class PlaceItem(val label: String, val status: String, val failed: Boolean = false)

@Composable
fun BackupSettingsView(
    state: BackupState, onBack: () -> Unit,
    onThisServer: () -> Unit, onFolder: () -> Unit, onWebDav: () -> Unit, onS3: () -> Unit, onFtp: () -> Unit, onSftp: () -> Unit,
    onSchedule: (Boolean) -> Unit, onScheduleEdit: () -> Unit, onChatHistory: (Boolean) -> Unit, onMedia: (Boolean) -> Unit,
    onKeepLast: () -> Unit, onKey: () -> Unit, onRestore: () -> Unit,
    onPlace: (Int) -> Unit = {}, onBackUpNow: (() -> Unit)? = null, onCancelBackup: () -> Unit = {}, onEncryption: () -> Unit = {},
) {
    SettingsPage("Backup and encryption", onBack) {
        if (state.quotaMb > 0) Column(
            Modifier.padding(start = 14.dp, end = 14.dp, top = 12.dp).fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color(0xFFE6F2F9))
                .border(1.dp, H.CardLine, RoundedCornerShape(10.dp)).padding(horizontal = 13.dp, vertical = 11.dp),
            verticalArrangement = Arrangement.spacedBy(7.dp),
        ) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                Text("Hearth server", style = H.bold, modifier = Modifier.weight(1f))
                Text("${state.quotaMb} MB", style = H.small)
            }
            Box(Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)).background(Color(0xFFCFE3EF))) {
                Box(Modifier.fillMaxHeight().fillMaxWidth(state.usedMb.toFloat() / state.quotaMb).clip(RoundedCornerShape(4.dp)).background(H.Accent))
            }
            Text("${state.usedMb} MB used · files up to ${state.fileMaxMb} MB", style = H.small)
        }
        CapsTitle("Places")
        state.places.forEachIndexed { i, p -> SettingRow(p.label, p.status, onClick = { onPlace(i) }) }
        if (!state.serverAdded) SettingRow("This server", onClick = onThisServer)
        SettingRow("Folder or cloud drive", "Drive, OneDrive, Proton, Dropbox through their apps", onClick = onFolder)
        SettingRow("WebDAV or Nextcloud", onClick = onWebDav)
        SettingRow("S3-compatible storage", "Bucket, key, secret", onClick = onS3)
        SettingRow("FTP or FTPS", "Host, user, password", onClick = onFtp)
        SettingRow("SFTP", "Host, user, key", onClick = onSftp)
        CapsTitle("Schedule and contents")
        SettingRow(
            "Schedule", state.scheduleValue,
            onClick = if (state.scheduleOn) onScheduleEdit else ({ onSchedule(true) }),
            trailing = { org.hearth.ember.ui.hearth.HearthSwitch(state.scheduleOn, onSchedule) },
        )
        SwitchRow("Chat history", state.chatHistory, onChatHistory)
        SwitchRow("Pictures, videos and files", state.media, onMedia)
        if (onBackUpNow != null) SettingRow("Back up now", state.backUpNowValue, onClick = onBackUpNow)
        if (state.activity != null) Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(state.activity, style = H.small)
            if (state.progress != null) Box(Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)).background(Color(0xFFCFE3EF))) {
                Box(Modifier.fillMaxHeight().fillMaxWidth(state.progress.coerceIn(0f, 1f)).clip(RoundedCornerShape(4.dp)).background(H.Accent))
            } else androidx.compose.material3.LinearProgressIndicator(Modifier.fillMaxWidth(), color = H.Accent, trackColor = Color(0xFFCFE3EF))
            if (state.canCancel) Text("Cancel backup", style = H.bold.copy(color = H.Accent), modifier = Modifier.clickable(onClick = onCancelBackup))
        }
        SettingRow("Keep the last ${state.keepLast}", onClick = onKeepLast)
        SettingRow("Backup key", state.keyCipher, onClick = onKey)
        if (state.encryption != null) SettingRow("End-to-end encryption", state.encryption, onClick = onEncryption)
        SettingRow("Restore", onClick = onRestore)
    }
}
