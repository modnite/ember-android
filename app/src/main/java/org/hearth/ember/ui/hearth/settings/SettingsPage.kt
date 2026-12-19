package org.hearth.ember.ui.hearth.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import org.hearth.ember.ui.hearth.HearthSwitch
import org.hearth.ember.ui.hearth.SettingRow
import org.hearth.ember.ui.hearth.Tag
import org.hearth.ember.ui.hearth.TitleBar

/** The frame of every settings sub-page: the blue title bar with a back chevron, then a scrolling white body. */
@Composable
fun SettingsPage(title: String, onBack: () -> Unit, content: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.fillMaxSize().background(Color.White)) {
        TitleBar(title, onBack)
        Column(Modifier.fillMaxWidth().weight(1f).verticalScroll(rememberScrollState()).navigationBarsPadding(), content = content)
    }
}

/** A settings row with a switch at the end, and an optional tag before it. */
@Composable
fun SwitchRow(icon: ImageVector, title: String, on: Boolean, onChange: (Boolean) -> Unit, value: String? = null, tag: String? = null, tagIsDevice: Boolean = true) {
    SettingRow(
        icon, title, value,
        tag = tag?.let { { Tag(it, tagIsDevice) } },
        onClick = { onChange(!on) },
        trailing = { HearthSwitch(on, onChange) },
    )
}
