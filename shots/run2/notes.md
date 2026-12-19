# Run 2: Hearth UI on two emulators

Commit 218b6b9, debug build (1.19.1), Android 14, 1080x2400 at 420 dpi. tester on 5558, bob on 5560. Local hearth-server 1.2.2 with a local LiveKit 1.9.4, so calls were on. Landscape was shot with the camera cutout on the left and on the right.

No crashes on either emulator, so there is no logcat excerpt.

## The call

- Pre-call, ringing, incoming, answer, in-call and leave all work in portrait.
- Permission prompts no longer close the call. The microphone is asked for first, and each prompt was left open for 5 seconds or more.
- Video arrived in both directions. Each app published its voice track and subscribed to the other's. The emulators ran without sound, so nobody has listened to it.

## Broken

1. Pre-call in landscape has no Start call or Join button. They are off the bottom edge and the screen does not scroll, so a call cannot be started in landscape. The preview is squeezed to a strip. `PreCallView` in `call/CallViews.kt`. Shots 16, 24.
2. Android Back on the Archived list leaves the app instead of returning to Chats. `showArchived` in `HearthHome.kt` has no BackHandler.
3. Choosing a status does not change your own header or the tick in the menu. Other people do see the new status. `Repository.kt:447` skips the presence update when it is your own. Shot 14 is the menu after choosing Available.

## Looks wrong

- Archived: its blue bar sits under the home header and has an empty gap the height of the status bar, in portrait and landscape. `HearthHome.kt:152`. Shots 13.
- Sign-in in landscape: the tile and title fill the top half, and Sign in is below the fold. Shots 02, 03.
- Settings in landscape: shows "Search chats and messages", and has no Edit profile button. Shots 07.
- Message menu in landscape: covers the message, and is cut off at the bottom with no sign that it scrolls. It does scroll. Shots 11, 25.
- When one person leaves a two-person call, the other stays in it on "Waiting for others". Shot 23.
- In-call self picture is sideways in landscape. This may only be the emulator's fake camera; check on a phone. Shots 20.
- Backup page still has grey description lines. Settings rows still have no icons. Shots 07, 08.

## Fixed since run 1

Landscape header clear of the status bar and its tabs tappable, cutout margins on both sides, landscape message box width, doodle wallpaper, sign-in tile and form jump, app name in permission prompts, light status bar icons on call screens, message menu next to the message, newest message kept in view with the keyboard open and after rotating (shot 26), Add in Contacts.
