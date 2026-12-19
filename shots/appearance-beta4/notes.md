# Appearance settings in 1.20.0-beta4

Commit c578eb5, debug build, Android 14 emulator, portrait, local test server. No crashes. Settings were written to the app's saved preferences and the app restarted, except Reset, which was tapped.

## Works

Light, Dark and Black; red (light), green and purple (dark) accents; phone colours; says lines off; frames off; Compact in Chats; accent wallpaper with dimming; photo wallpaper with and without dimming.

## Still wrong

1. Links in your own bubbles are hard to read with an accent: red on red (04), purple on purple (11).
2. Reset turns the wallpaper doodles off, but a new install has them on. `HearthSettings.kt:239` calls `setDoodles(false)`.
3. With the attachments sheet open, the strip behind the status bar is not dimmed (15).
4. The chat header and message box do not take any tint from a photo wallpaper (10).

## Not a fault of this build, as far as known

KLIPY stickers say "Not Found" (14). The local test server is 1.2.2 and may not have that feature.

## Not tried

Landscape, the call screens, sign-in, Compact outside Chats, and changing the settings while a chat is open.
