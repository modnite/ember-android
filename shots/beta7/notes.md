# Checks of 1.20.0-beta7

Commit 45b7cba, debug build, Android 14 emulator, portrait, test server 1.3.1 on a copy of the test data. No crashes.

## Works

- Compact, switched on from Appearance: smaller headers and pictures in Chats, Contacts and chats, tighter chat rows, bubbles and settings rows. Switching back works.
- Emoji, GIFs, stickers and attachments open in the same kind of drawer: message box above it, no dimming, same gradient. A tap above closes it (tried with stickers and attachments). Light and Dark.
- Sticker packs: one "Add packs" list, one search for both kinds, last row fully visible.

## Still wrong

1. Dragging a drawer down leaves the message box up, so an empty strip opens between them until you let go (dark-drag-mid, dark-emoji-drag-mid).
2. Sticker drawer: the sticker area is a plain white box on the gradient, and an empty Favourites tab has no text (drawer-stickers).
3. Compact does not tighten the rows in the Contacts list, or the header of the Settings tab.

## Not tried

The notice for servers without sticker support, landscape, and drawers over a photo wallpaper.
