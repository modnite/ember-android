package org.hearth.ember.ui.hearth.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Contrast
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Colorize
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.TextFields
import androidx.compose.material.icons.filled.Wallpaper
import androidx.compose.material.icons.filled.ViewCompact
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.hearth.ember.ui.hearth.H
import org.hearth.ember.ui.hearth.SettingRow
import org.hearth.ember.ui.hearth.Tag

@Immutable
data class SkinChoice(val id: String, val name: String, val previewTop: Color, val previewBottom: Color)

@Immutable
data class AppearanceState(
    val skins: List<SkinChoice>, val selectedSkin: String, val skinValue: String, val themeOptions: String, val accent: String,
    val usePhoneColours: Boolean, val nameSays: Boolean, val framedTiles: Boolean, val density: String, val wallpaper: String,
)

@Composable
fun AppearanceSettingsView(
    state: AppearanceState, onBack: () -> Unit, onSkin: (String) -> Unit, onSkinMenu: () -> Unit, onTheme: () -> Unit, onAccent: () -> Unit,
    onUsePhoneColours: (Boolean) -> Unit, onNameSays: (Boolean) -> Unit, onFramedTiles: (Boolean) -> Unit,
    onDensity: () -> Unit, onWallpaper: () -> Unit, onFollowSkin: () -> Unit,
) {
    SettingsPage("Appearance", onBack) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 12.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            state.skins.forEach { s -> SkinCard(s, s.id == state.selectedSkin, Modifier.weight(1f)) { onSkin(s.id) } }
        }
        SettingRow(Icons.Filled.Style, "Skin", state.skinValue, tag = { Tag("new") }, onClick = onSkinMenu)
        SettingRow(Icons.Filled.Contrast, "Theme", state.themeOptions, onClick = onTheme)
        SettingRow(Icons.Filled.Colorize, "Accent colour", state.accent, onClick = onAccent)
        SwitchRow(Icons.Filled.Smartphone, "Use phone colours", state.usePhoneColours, onUsePhoneColours)
        SwitchRow(Icons.Filled.RecordVoiceOver, "\u201CName says:\u201D lines", state.nameSays, onNameSays, tag = "skin")
        SwitchRow(Icons.Filled.Face, "Framed picture tiles", state.framedTiles, onFramedTiles, tag = "skin")
        SettingRow(Icons.Filled.ViewCompact, "Density", state.density, tag = { Tag("skin") }, onClick = onDensity)
        SettingRow(Icons.Filled.Wallpaper, "Chat wallpaper", state.wallpaper, onClick = onWallpaper)
        SettingRow(Icons.Filled.Restore, "Follow the skin again", onClick = onFollowSkin)
    }
}

/** One of the two skin cards: a gradient preview and the skin's name; the chosen one has a blue edge. */
@Composable
private fun SkinCard(s: SkinChoice, selected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    val shape = RoundedCornerShape(10.dp)
    Column(
        modifier.clip(shape).background(Color.White).border(if (selected) 2.dp else 1.dp, if (selected) H.Accent else H.CardLine, shape)
            .clickable(onClick = onClick).padding(horizontal = 12.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(7.dp),
    ) {
        Box(Modifier.fillMaxWidth().height(70.dp).clip(RoundedCornerShape(8.dp)).background(Brush.verticalGradient(listOf(s.previewTop, s.previewBottom))))
        Text(s.name, style = H.bold)
    }
}
