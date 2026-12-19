package org.hearth.ember.shots

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import org.hearth.ember.ui.hearth.HearthTheme
import org.hearth.ember.ui.hearth.PillTabs
import org.hearth.ember.ui.hearth.Presence
import org.hearth.ember.ui.hearth.home.ChatsList
import org.hearth.ember.ui.hearth.home.HeaderStyle
import org.hearth.ember.ui.hearth.home.LocalHeaderStyle
import org.hearth.ember.ui.hearth.home.MeHeader
import org.hearth.ember.ui.hearth.home.Picture
import org.hearth.ember.ui.hearth.home.SkyHeader
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/** The Chats tab with each header look, for che to compare (Dec 19). */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [34], qualifiers = "w390dp-h844dp-xhdpi", application = android.app.Application::class)
class HeaderStylesShotTest {
    private val me = MeHeader("b", Presence.Online, "Available", "Writing the new skin spec", Picture(fallback = Color(0xFFFFA94D)))

    private fun chats(name: String, style: HeaderStyle) = shot(name, 390, 844) {
        CompositionLocalProvider(LocalHeaderStyle provides style) {
            HearthTheme {
                Column(Modifier.fillMaxSize().background(Color.White)) {
                    SkyHeader(me, "", {}, "Search chats and messages", {}, {}, {})
                    ChatsList(SampleChats, archived = 2, onOpen = {}, onMenu = {}, onArchived = {}, onNewChat = {}, modifier = Modifier.weight(1f))
                    PillTabs(listOf("Chats", "Contacts", "Settings"), 0, {})
                }
            }
        }
    }

    @Test fun fade() = chats("h1-fade", HeaderStyle.Fade)
    @Test fun bar() = chats("h2-bar", HeaderStyle.Bar)
    @Test fun white() = chats("h3-white", HeaderStyle.White)
    @Test fun band() = chats("h4-band", HeaderStyle.Band)
}
