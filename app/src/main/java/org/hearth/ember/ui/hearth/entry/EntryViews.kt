package org.hearth.ember.ui.hearth.entry

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Contrast
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Wallpaper
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.text.KeyboardOptions
import org.hearth.ember.ui.hearth.ButtonKind
import org.hearth.ember.ui.hearth.FramedTile
import org.hearth.ember.ui.hearth.H
import org.hearth.ember.ui.hearth.HearthCard
import org.hearth.ember.ui.hearth.HearthCheck
import org.hearth.ember.ui.hearth.HearthField
import org.hearth.ember.ui.hearth.PillButton
import org.hearth.ember.ui.hearth.SettingRow
import org.hearth.ember.ui.hearth.TitleBar
import org.hearth.ember.ui.hearth.home.Picture
import org.hearth.ember.ui.hearth.home.PictureFill
import org.hearth.ember.ui.hearth.sky

/* MobileC panels 1 to 3: sign in and create an account, first look, restore on a new phone. Stateless: plain data in, lambdas out. */

/** Everything the sign-in screen shows. [askTwoStep] is true once the server has said it wants a code. */
@Immutable
data class SignInState(
    val server: String = "",
    val username: String = "",
    val password: String = "",
    val twoStepCode: String = "",
    val remember: Boolean = false,
    /** Green line under the server field once it answered, e.g. "Hearth 1.2.4 · calls, backups, two-step on". */
    val serverInfo: String? = null,
    val askTwoStep: Boolean = false,
    /** True when this server wants an invite code or the house key to register. */
    val inviteRequired: Boolean = false,
    val invite: String = "",
    /** One real message ("The username or password is incorrect.", "Try again in 30 s.", "This account is switched off."). */
    val error: String? = null,
    val busy: Boolean = false,
    val logo: Picture = Picture(fallback = Color(0xFF9FB2C0)),
)

@Composable
fun SignInView(
    state: SignInState,
    onServer: (String) -> Unit,
    onUsername: (String) -> Unit,
    onPassword: (String) -> Unit,
    onTwoStepCode: (String) -> Unit,
    onRemember: (Boolean) -> Unit,
    onSignIn: () -> Unit,
    onInvite: (String) -> Unit,
    onCreateAccount: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(modifier.fillMaxSize().sky().statusBarsPadding().imePadding()) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 22.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.height(34.dp))
        FramedTile(104.dp, online = false) { PictureFill(state.logo) }
        Text("Sign in", style = H.body.copy(fontSize = 26.sp, lineHeight = 35.sp, color = H.Section), modifier = Modifier.padding(top = 12.dp))
        HearthCard(Modifier.padding(top = 14.dp), ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                HearthField(state.server, onServer, "Server", keyboard = KeyboardOptions(keyboardType = KeyboardType.Uri))
                if (state.serverInfo != null) Text(state.serverInfo, style = H.body.copy(fontSize = 12.sp, lineHeight = 16.sp, color = Color(0xFF2E7D32)))
                HearthField(state.username, onUsername, "Username")
                HearthField(
                    state.password, onPassword, "Password", visual = PasswordVisualTransformation(),
                    keyboard = KeyboardOptions(keyboardType = KeyboardType.Password),
                )
                if (state.askTwoStep) HearthField(state.twoStepCode, onTwoStepCode, "Two-step code", keyboard = KeyboardOptions(keyboardType = KeyboardType.NumberPassword))
                Row(Modifier.clickable { onRemember(!state.remember) }, verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    HearthCheck(state.remember)
                    Text("Remember this device", style = H.body)
                }
            }
        }
        PillButton("Sign in", ButtonKind.Primary, Modifier.padding(top = 14.dp).widthIn(min = 140.dp).heightIn(min = 39.dp), enabled = !state.busy, onClick = onSignIn)
        HearthCard(Modifier.padding(top = 14.dp)) {
            Text("New here?", style = H.bold.copy(color = H.Section))
            if (state.inviteRequired) HearthField(state.invite, onInvite, "Invite code or house key")
            PillButton("Create an account", ButtonKind.Plain, Modifier.align(Alignment.Start), enabled = !state.busy, onClick = onCreateAccount)
        }
        Spacer(Modifier.height(64.dp))
    }
        if (state.error != null) {
            Text(
                state.error, style = H.small.copy(color = Color(0xFFC0392B)), textAlign = TextAlign.Center,
                modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth().padding(12.dp),
            )
        }
    }
}

/** One starting skin on the first-look screen. The two colours are the preview's top and bottom. */
@Immutable
data class SkinChoice(val id: String, val name: String, val top: Color, val bottom: Color)

@Immutable
data class FirstLookState(
    val skins: List<SkinChoice>,
    val selectedSkinId: String,
    /** Current values shown under each row. */
    val themeValue: String = "Same as the phone",
    val accentValue: String = "Skin default",
    val wallpaperValue: String = "Sky wash",
)

@Composable
fun FirstLookView(
    state: FirstLookState,
    onSkin: (String) -> Unit,
    onTheme: () -> Unit,
    onAccent: () -> Unit,
    onWallpaper: () -> Unit,
    onContinue: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier.fillMaxSize().background(Color.White)) {
        TitleBar("Make it yours", onBack = null)
        Column(Modifier.verticalScroll(rememberScrollState()).padding(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                state.skins.chunked(2).forEach { pair ->
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        pair.forEach { s -> SkinCard(s, s.id == state.selectedSkinId, { onSkin(s.id) }, Modifier.weight(1f)) }
                        if (pair.size == 1) Spacer(Modifier.weight(1f))
                    }
                }
            }
            SettingRow(Icons.Filled.Contrast, "Theme", state.themeValue, onClick = onTheme)
            SettingRow(Icons.Filled.Palette, "Accent colour", state.accentValue, onClick = onAccent)
            SettingRow(Icons.Filled.Wallpaper, "Chat wallpaper", state.wallpaperValue, onClick = onWallpaper)
            PillButton("Continue", ButtonKind.Primary, Modifier.fillMaxWidth().padding(top = 8.dp).heightIn(min = 41.dp), onClick = onContinue)
        }
    }
}

@Composable
private fun SkinCard(skin: SkinChoice, selected: Boolean, onClick: () -> Unit, modifier: Modifier) {
    val shape = RoundedCornerShape(10.dp)
    // The board draws a 2 px accent border on the chosen skin and a 1 px pale one on the others.
    val edge = if (selected) 2.dp else 1.dp
    Column(
        modifier.clip(shape).background(Color.White).border(edge, if (selected) H.Accent else H.CardLine, shape)
            .clickable(onClick = onClick).padding(horizontal = 13.dp - (edge - 1.dp), vertical = 11.dp - (edge - 1.dp)),
        verticalArrangement = Arrangement.spacedBy(7.dp),
    ) {
        Box(Modifier.fillMaxWidth().height(90.dp).clip(RoundedCornerShape(8.dp)).background(Brush.verticalGradient(listOf(skin.top, skin.bottom))))
        Text(skin.name, style = H.bold)
    }
}

/** What the restore screen found. [summary] is one line such as "Newest: today 03:00 on your Hearth server · 128 MB". */
@Immutable
data class RestoreState(
    val summary: String,
    val usePassphrase: Boolean = false,
    val secret: String = "",
    val busy: Boolean = false,
    val error: String? = null,
)

@Composable
fun RestoreView(
    state: RestoreState,
    onUseAccountPassword: () -> Unit,
    onUsePassphrase: () -> Unit,
    onSecret: (String) -> Unit,
    onRestore: () -> Unit,
    onSkip: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier.fillMaxSize().background(Color.White)) {
        TitleBar("Restore a backup", onBack = null)
        Column(Modifier.verticalScroll(rememberScrollState()).padding(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Column(
                Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color(0xFFE6F2F9)).border(1.dp, H.CardLine, RoundedCornerShape(10.dp))
                    .padding(horizontal = 13.dp, vertical = 11.dp),
                verticalArrangement = Arrangement.spacedBy(7.dp),
            ) {
                Text("A backup was found", style = H.bold.copy(color = H.Section))
                Text(state.summary, style = H.small.copy(color = Color(0xFF3B4A57), lineHeight = 19.sp))
            }
            HearthCard {
                Text("Unlock with", style = H.bold.copy(color = H.Section))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    PillButton("Your account password", if (!state.usePassphrase) ButtonKind.Primary else ButtonKind.Plain, onClick = onUseAccountPassword)
                    PillButton("A passphrase", if (state.usePassphrase) ButtonKind.Primary else ButtonKind.Plain, onClick = onUsePassphrase)
                }
                HearthField(
                    state.secret, onSecret, if (state.usePassphrase) "Passphrase" else "Password",
                    visual = PasswordVisualTransformation(), keyboard = KeyboardOptions(keyboardType = KeyboardType.Password),
                )
            }
            if (state.error != null) Text(state.error, style = H.small.copy(color = Color(0xFFC0392B)))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                PillButton("Restore", ButtonKind.Primary, Modifier.widthIn(min = 106.dp).heightIn(min = 39.dp), enabled = !state.busy, onClick = onRestore)
                PillButton("Skip for now", ButtonKind.Plain, Modifier.widthIn(min = 137.dp).heightIn(min = 39.dp), onClick = onSkip)
            }
        }
    }
}
