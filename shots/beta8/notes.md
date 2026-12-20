# Checks of 1.20.0-beta8

Commit 971af8e, debug build, Android 14 emulator, test server 1.3.1 on a copy of the test data. No crashes.

## The three beta7 findings

1. Dragging: fixed for the emoji and attachments drawers. The message box and messages follow the drawer with no gap; a small drag springs back, a long one closes it.
2. Sticker drawer: fixed. No white box, and it says "No favourites yet" or "No recent stickers". Light and Dark.
3. Compact: fixed. Contact rows and the Settings tab header are tighter.

## Also looked at

- Photo wallpaper: emoji and attachments drawers look right.
- Landscape: the drawers open, but with a pinned message showing there is no room left for any messages, and the attachments drawer cuts off below the second row of buttons. Not checked whether it scrolls.

## Not tried

The notice for servers without sticker support, and dragging in landscape.
