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
        SwitchRow("Message and call alerts", state.alerts, onAlerts)
        SwitchRow("Instant delivery", state.instantDelivery, onInstantDelivery)
        SwitchRow("Show message text", state.showText, onShowText)
        SettingRow("Let Hearth run without being put to sleep", onClick = onBatterySettings)
        SwitchRow("Low battery in calls", state.lowBatteryInCalls, onLowBattery)
        CapsTitle("Sounds")
        SwitchRow("In-chat sounds", state.inChatSounds, onInChatSounds)
        SettingRow("Message sound", state.messageSound, onClick = onMessageSound)
        SettingRow("Call ringtone", state.ringtone, onClick = onRingtone)
        SettingRow("Nudge sound", state.nudgeSound, onClick = onNudgeSound)
        SettingRow("Try a message alert", onClick = onTryAlert)
        SettingRow("Use Hearth's own sounds", onClick = onOwnSounds)
    }
}
