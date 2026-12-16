package org.hearth.ember.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.hearth.ember.data.User
import org.hearth.ember.ember
import org.hearth.ember.ui.theme.Skin
import org.hearth.ember.ui.theme.LocalEmberSkin

private val Sky = Color(0xFF349CCD)
private val SkyMid = Color(0xFF8FD0EE)

@Composable
private fun isDarkScheme() = MaterialTheme.colorScheme.background.luminance() < 0.3f

/** Top bar colours: the Hybrid skin lets its sky header show through; every other skin keeps the plain bar. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun skyBarColors(plain: Color = MaterialTheme.colorScheme.background): TopAppBarColors {
    val hybrid = LocalEmberSkin.current.skin == Skin.Hybrid
    return if (hybrid) TopAppBarDefaults.topAppBarColors(
        containerColor = Color.Transparent, scrolledContainerColor = Color.Transparent,
        titleContentColor = Color.White, actionIconContentColor = Color.White, navigationIconContentColor = Color.White,
    ) else TopAppBarDefaults.topAppBarColors(containerColor = plain)
}

/**
 * The sky behind a tab's top bar, with the signed-in person's tile, name, status and personal message under it. Other skins get the bar
 * on its own, so nothing changes for them.
 */
@Composable
fun SkyTop(onMeClick: (() -> Unit)? = null, content: @Composable ColumnScope.() -> Unit) {
    val hybrid = LocalEmberSkin.current.skin == Skin.Hybrid
    if (!hybrid) { Column { content() }; return }
    val dark = isDarkScheme()
    val me by LocalContext.current.ember.repo.me.collectAsState()
    val top = if (dark) listOf(Color(0xFF1B5F80), Color(0xFF123D52), Color.Transparent) else listOf(Sky, SkyMid, Color.Transparent)
    Column(Modifier.fillMaxWidth().background(Brush.verticalGradient(top))) {
        content()
        me?.let { MeRow(it, dark, onMeClick) }
    }
}

fun statusLabel(status: String) = when (status) {
    "online" -> "Available"
    "away" -> "Away"
    "busy" -> "Busy"
    else -> "Appear offline"
}

fun statusColor(status: String) = when (status) {
    "online" -> Color(0xFF3FB53F)
    "away" -> Color(0xFFE9A31A)
    "busy" -> Color(0xFFD33333)
    else -> Color(0xFFAAAAAA)
}

@Composable
private fun MeRow(me: User, dark: Boolean, onClick: (() -> Unit)?) {
    val ink = if (dark) Color.White else Color(0xFF0E2A3B)
    Row(Modifier.fillMaxWidth().then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier).padding(start = 16.dp, end = 16.dp, bottom = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        UserAvatar(me.copy(status = if (me.status == "invisible") "offline" else me.status), 52.dp, showStatus = true)
        Spacer(Modifier.width(12.dp))
        Column {
            Row(verticalAlignment = Alignment.Bottom) {
                Text(me.displayName.ifBlank { me.username }, color = ink, fontSize = 19.sp, fontWeight = FontWeight.Medium, maxLines = 1)
                Spacer(Modifier.width(6.dp))
                Text("(" + statusLabel(me.status) + ")", color = ink.copy(alpha = 0.8f), fontSize = 12.sp, modifier = Modifier.padding(bottom = 2.dp))
            }
            if (me.statusMessage.isNotBlank()) Text(me.statusMessage, color = ink.copy(alpha = 0.85f), fontSize = 13.sp, maxLines = 1)
        }
    }
}

/** The sky gradient behind a single bar, for screens that have no signed-in-person row under it (a conversation). */
@Composable
fun SkyBar(content: @Composable () -> Unit) {
    if (LocalEmberSkin.current.skin != Skin.Hybrid) { content(); return }
    val dark = isDarkScheme()
    val colors = if (dark) listOf(Color(0xFF1B5F80), Color(0xFF16506D)) else listOf(Sky, Color(0xFF5DB6DD))
    Column(Modifier.fillMaxWidth().background(Brush.verticalGradient(colors))) { content() }
}
