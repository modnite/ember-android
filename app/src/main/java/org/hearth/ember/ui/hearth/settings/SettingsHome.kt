package org.hearth.ember.ui.hearth.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Backup
import androidx.compose.material.icons.filled.Gif
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Pin
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.hearth.ember.ui.hearth.CapsTitle
import org.hearth.ember.ui.hearth.FramedTile
import org.hearth.ember.ui.hearth.H
import org.hearth.ember.ui.hearth.ButtonKind
import org.hearth.ember.ui.hearth.PillButton
import org.hearth.ember.ui.hearth.PillTabs
import org.hearth.ember.ui.hearth.SettingRow
import org.hearth.ember.ui.hearth.Tag
import org.hearth.ember.ui.hearth.home.Picture
import org.hearth.ember.ui.hearth.home.PictureFill
import org.hearth.ember.ui.hearth.sky

@Immutable
data class SettingsProfile(val name: String, val handle: String, val statusWord: String, val online: Boolean, val picture: Picture)

/** The Settings tab: profile on the sky, then the grouped rows. */
@Composable
fun SettingsHomeView(
    profile: SettingsProfile, sendCrashReports: Boolean, version: String,
    onEditProfile: () -> Unit, onStatus: () -> Unit,
    onNotifications: () -> Unit, onAppearance: () -> Unit, onChatsAndCalls: () -> Unit, onGifs: () -> Unit,
    onAccount: () -> Unit, onTwoStep: () -> Unit, onBackup: () -> Unit,
    onAbout: () -> Unit, onSendCrashReports: (Boolean) -> Unit, onSignOut: () -> Unit,
    onTab: (Int) -> Unit, tabs: List<String> = listOf("Chats", "Contacts", "Settings"),
) {
    Column(Modifier.fillMaxSize().background(Color.White)) {
        Column(Modifier.fillMaxWidth().sky().statusBarsPadding().padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                FramedTile(60.dp, profile.online) { PictureFill(profile.picture) }
                Column(Modifier.weight(1f)) {
                    Text(profile.name, style = H.body.copy(fontSize = 20.sp, lineHeight = 26.sp), maxLines = 1)
                    Text("${profile.handle} · ${profile.statusWord} ▾", style = H.body.copy(fontSize = 12.5.sp, lineHeight = 17.sp), modifier = Modifier.clickable(onClick = onStatus), maxLines = 1)
                }
                PillButton("Edit profile", ButtonKind.Plain, onClick = onEditProfile)
            }
        }
        Column(Modifier.fillMaxWidth().weight(1f).verticalScroll(rememberScrollState())) {
            CapsTitle("Preferences")
            SettingRow(Icons.Filled.Notifications, "Notifications and sounds", "Alerts, message sound, ringtone", onClick = onNotifications)
            SettingRow(Icons.Filled.Palette, "Appearance", "Skin, theme, accent colour, chat wallpaper", onClick = onAppearance)
            SettingRow(Icons.Filled.Chat, "Chats and calls", "Typing, photos, nudges, camera, echo", onClick = onChatsAndCalls)
            SettingRow(Icons.Filled.Gif, "GIFs and stickers", "Where to search, optional keys", onClick = onGifs)
            CapsTitle("Account and security")
            SettingRow(Icons.Filled.Person, "Username and password", "Change either one", onClick = onAccount)
            SettingRow(Icons.Filled.Pin, "Two-step sign-in", "A code from an authenticator app", tag = { Tag("server feature") }, onClick = onTwoStep)
            SettingRow(Icons.Filled.Backup, "Backup and encryption", "Automatic backups, restore, your key", tag = { Tag("server feature") }, onClick = onBackup)
            CapsTitle("About")
            SettingRow(Icons.Filled.Info, "About Hearth Live Messenger", "Version $version, the server, updates, source code", onClick = onAbout)
            SwitchRow(Icons.Filled.BugReport, "Send crash reports", sendCrashReports, onSendCrashReports)
            SettingRow(Icons.Filled.Logout, "Sign out", danger = true, onClick = onSignOut)
        }
        PillTabs(tabs, 2, onTab)
    }
}
