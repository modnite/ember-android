package org.hearth.ember.ui.hearth.settings

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BatteryAlert
import androidx.compose.material.icons.filled.BatteryChargingFull
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.PhoneInTalk
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Sms
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material.icons.filled.Vibration
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import org.hearth.ember.ui.hearth.CapsTitle
import org.hearth.ember.ui.hearth.SettingRow

@Immutable
data class NotificationState(
    val alerts: Boolean, val instantDelivery: Boolean, val showText: Boolean, val lowBatteryInCalls: Boolean, val inChatSounds: Boolean,
    val messageSound: String, val ringtone: String, val nudgeSound: String,
)

@Composable
fun NotificationSettingsView(
    state: NotificationState, onBack: () -> Unit,
    onAlerts: (Boolean) -> Unit, onInstantDelivery: (Boolean) -> Unit, onShowText: (Boolean) -> Unit, onBatterySettings: () -> Unit,
    onLowBattery: (Boolean) -> Unit, onInChatSounds: (Boolean) -> Unit, onMessageSound: () -> Unit, onRingtone: () -> Unit,
    onNudgeSound: () -> Unit, onTryAlert: () -> Unit, onOwnSounds: () -> Unit,
) {
    SettingsPage("Notifications and sounds", onBack) {
        CapsTitle("Message and call alerts")
        SwitchRow(Icons.Filled.NotificationsActive, "Message and call alerts", state.alerts, onAlerts)
        SwitchRow(Icons.Filled.Bolt, "Instant delivery", state.instantDelivery, onInstantDelivery)
        SwitchRow(Icons.Filled.Visibility, "Show message text", state.showText, onShowText)
        SettingRow(Icons.Filled.BatteryChargingFull, "Let Hearth run without being put to sleep", onClick = onBatterySettings)
        SwitchRow(Icons.Filled.BatteryAlert, "Low battery in calls", state.lowBatteryInCalls, onLowBattery)
        CapsTitle("Sounds")
        SwitchRow(Icons.Filled.VolumeUp, "In-chat sounds", state.inChatSounds, onInChatSounds, tag = "this device")
        SettingRow(Icons.Filled.Sms, "Message sound", state.messageSound, onClick = onMessageSound)
        SettingRow(Icons.Filled.PhoneInTalk, "Call ringtone", state.ringtone, onClick = onRingtone)
        SettingRow(Icons.Filled.Vibration, "Nudge sound", state.nudgeSound, onClick = onNudgeSound)
        SettingRow(Icons.Filled.PlayArrow, "Try a message alert", onClick = onTryAlert)
        SettingRow(Icons.Filled.Restore, "Use Hearth's own sounds", onClick = onOwnSounds)
    }
}
