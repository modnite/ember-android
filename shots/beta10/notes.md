# Checks of 1.20.0-beta10

Commit 6b13d97, debug build, Android 14 emulator, test server 1.3.1 on a copy of the test data. No crashes.

## Works

- The three search fields have the same shape, border and text.
- No Sticker button in the message box, no GIFs or Stickers tiles in Attach, no KLIPY shelf in Stickers.
- The chat above the message box dims, in Light and Dark.
- Landscape with a pinned message: the pinned strip hides while a drawer is open, the last message stays visible, and Attach scrolls.

## Still inconsistent

1. The Stickers search field is narrower and sits lower than the other two (text starts at x 111, y 1725, against 79, 1709 on a 1080 wide screen), so it jumps when switching tabs.
2. The sticker shelf is a full-width tinted band with an underline. Emoji categories have no band and GIF sources are chips.
3. GIFs > Saved has no search field, so its chips jump up to where the field was.
4. A sticker search with no matches leaves the drawer blank, with no text.
5. Switching between Attach and the others fades nearly to empty halfway through. Only clear in slowed frames.
6. Settings pages such as Appearance and Sticker packs have a darker blue header with white text. Chats, Contacts, Settings and the chat have the pale one. May be as designed.

## Not tried

GIF results, because GIF search is off on the test server, and stickers from an added pack.
