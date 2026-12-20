# Checks of 1.20.0-beta12

Commit e63c48d, debug build, Android 14 emulator, test server 1.3.1 on a copy of the test data. No crashes. Includes the screens changed in beta11.

## Beta10 points 1 to 5

1. Search fields: fixed. GIF and sticker search text start at the same place (79, 1709), and Emoji lines up in the pictures.
2. Band under the sticker search: gone.
3. GIFs > Saved keeps a search field.
4. A sticker search with no matches says "Nothing found".
5. Attach and Emoji now cross-fade. With animations slowed ten times the drawer is never empty.

## Beta11 screens

- Video viewer: plays, with close, pause, scrubber and times.
- Voice messages: play in light, and in dark.
- Send to: lists the chats, and the link arrives.
- Shared media: both tabs work.

## Off

1. Shared media: the two tabs sit in a box that is too tall, with empty space under them and a gap before the month. Looks like the bottom tab bar, with its space for the system navigation bar, used at the top of the page (guess from the picture, not checked in code). Light and dark.
2. Send to: tapping a chat sends straight away, with no confirmation.
3. Voice messages show "Voice message" in place of the length until they are played.
4. In light, the track and speed button of a received voice message are plain grey, not the blue tint used elsewhere.

## Not tried

GIF results (GIF search is off on the test server), stickers from an added pack, and sharing a picture or file into the app.
