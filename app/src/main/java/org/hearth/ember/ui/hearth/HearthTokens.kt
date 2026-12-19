package org.hearth.ember.ui.hearth

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import org.hearth.ember.R

/**
 * The Hearth Live Messenger look, taken value for value from the approved v2 boards
 * (docs/design/mockups in the hearth-live-messenger repo, MobileA/B/C). Every screen draws
 * with these and nothing else, so the app reads as one design.
 */
object H {
    // Text
    val Text = Color(0xFF333333)
    val TextSoft = Color(0xFF6B7B88)
    val TextFaint = Color(0xFF777777)
    val Who = Color(0xFF556B7D)
    val Section = Color(0xFF355A88)
    val Link = Color(0xFF0066CC)
    val Typing = Color(0xFF2F6FA6)
    val Caption = Color(0xFF1B3C5A)
    val Danger = Color(0xFFAA3333)

    // Sky and bars
    val Sky = Color(0xFF349CCD)
    val Sky2 = Color(0xFF8FD0EE)
    val Sky3 = Color(0xFFE8F5FB)
    val BarTop = Color(0xFF49A9D6)
    val BarBottom = Color(0xFF2F93C4)
    val Accent = Color(0xFF2F93C4)

    // Lines and fills
    val Line = Color(0xFFCFE3EF)
    val LineSoft = Color(0xFFE3EEF4)
    val LineMenu = Color(0xFFEEF3F6)
    val ChipFill = Color(0xFFDBEEF7)
    val Wall = Color(0xFFEAF5FB)
    val NavBottom = Color(0xFFDBEEF7)
    val NavOn = Color(0xFFBFE4F5)
    val NavOnText = Color(0xFF0A4A6B)
    val Badge = Color(0xFF2F93C4)
    val SwitchOff = Color(0xFFC9D6DE)
    val Field = Color(0xFF8FB6CC)
    val FieldText = Color(0xFF6D6D6D)
    val CardLine = Color(0xFFD8E8F0)
    val Notice = Color(0xFFFFF8D6)
    val NoticeLine = Color(0xFFE6D98A)

    // Bubbles
    val OutTop = Color(0xFFA6E0F7)
    val OutBottom = Color(0xFF5DB6DF)
    val OutLine = Color(0xFF4DA6D0)
    val OutText = Color(0xFF06324A)
    val InLine = Color(0xFFCFE3EF)
    val ReplyBar = Color(0xFF49A9D6)
    val ReplyText = Color(0xFF52687A)
    val SysLine = Color(0xFFD3E3EC)

    // Selection
    val SelTop = Color(0xFFF7FCFE)
    val SelBottom = Color(0xFFD6F0FD)
    val SelLine = Color(0xFF9ADFFE)

    // Presence
    // Picture tile rings
    val Online = Color(0xFF4CC04C)
    val Offline = Color(0xFFC5CCD2)
    // 10 dp presence squares
    val SqOnline = Color(0xFF3FB53F)
    val SqBusy = Color(0xFFDD3333)
    val SqAway = Color(0xFFE9A31A)
    val SqOffline = Color(0xFFAAAAAA)
    val NoticeFill = Color(0xFFFFFBC6)
    val NoticeEdge = Color(0xFFE8D88A)

    // Tags
    val TagDevice = Color(0xFFFFF0D6)
    val TagDeviceText = Color(0xFF7A4B00)
    val TagServer = Color(0xFFE6F2F9)

    // Calls
    val Dark = Color(0xFF10202B)
    val DarkText = Color(0xFFE8F1F7)
    val CallButton = Color(0xFF2A3A48)
    val Leave = Color(0xFFD9443A)

    val bar = Brush.verticalGradient(listOf(BarTop, BarBottom))
    val nav = Brush.verticalGradient(listOf(Color.White, NavBottom))
    val out = Brush.verticalGradient(listOf(OutTop, OutBottom))
    val glossy = Brush.verticalGradient(listOf(Color(0xFFE8F7FF), Color(0xFF9FD9F3)))
    val plain = Brush.verticalGradient(listOf(Color(0xFFF6F6F6), Color(0xFFD8D8D8)))
    val composer = Brush.verticalGradient(listOf(Color(0xFFF9FCFE), Color(0xFFE3F2F8)))
    val selected = Brush.verticalGradient(listOf(SelTop, SelBottom))

    val Font = FontFamily(
        Font(R.font.selawik_regular, FontWeight.Normal),
        Font(R.font.selawik_semibold, FontWeight.SemiBold),
        Font(R.font.selawik_bold, FontWeight.Bold),
    )

    /** Body text: 14 sp, line height 1.35 as on the boards. */
    val body = TextStyle(fontFamily = Font, fontSize = 14.sp, lineHeight = 19.sp, color = Text)
    val bold = body.copy(fontWeight = FontWeight.SemiBold)
    val small = body.copy(fontSize = 12.5.sp, lineHeight = 17.sp, color = TextSoft)
    val tiny = body.copy(fontSize = 11.5.sp, lineHeight = 15.sp, color = Who)
    val section = body.copy(fontSize = 16.sp, lineHeight = 21.sp, color = Section)
    val caps = body.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.8.sp, color = Section)
    val title = body.copy(fontSize = 18.sp, lineHeight = 23.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
    val name = body.copy(fontSize = 18.sp, lineHeight = 23.sp)
}

/** Material underneath (dialogs, text selection, ripples) takes the same colours and font. */
@Composable
fun HearthTheme(content: @Composable () -> Unit) {
    val scheme = lightColorScheme(
        primary = H.Accent, onPrimary = Color.White,
        secondary = H.Sky, background = Color.White, surface = Color.White,
        onBackground = H.Text, onSurface = H.Text, outline = H.Field,
        surfaceVariant = H.Wall, onSurfaceVariant = H.TextSoft, error = H.Danger,
        // Selected chips and filled tiles in the Material parts (sticker and GIF picker) stay in the Hearth blues, not Material's lilac.
        secondaryContainer = H.Sky3, onSecondaryContainer = H.Section, surfaceContainerHighest = H.Wall, surfaceContainerHigh = H.Wall, surfaceContainer = H.Wall,
    )
    val base = Typography()
    val t = Typography(
        bodyLarge = H.body, bodyMedium = H.body, bodySmall = H.small,
        titleLarge = base.titleLarge.copy(fontFamily = H.Font), titleMedium = H.bold, titleSmall = H.bold,
        labelLarge = H.bold, labelMedium = H.small, labelSmall = H.tiny,
        headlineSmall = base.headlineSmall.copy(fontFamily = H.Font),
    )
    MaterialTheme(colorScheme = scheme, typography = t) { Box { content() } }
}
