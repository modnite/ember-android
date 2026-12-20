# Beta14 to beta16: emulator checks

Android 14 emulator, local test server and test accounts. The three connection drops and the long network cut ran on beta14 (6238148); everything else ran on beta16 (6972430).

## Results
- Freeze when the connection drops with the camera on: fixed. Three `removeParticipant` drops and three network cuts, no "isn't responding" entries. The app took taps afterwards.
- The camera came back on in every new call after a drop.
- Call card with cameras off: one framed letter, only the other person.
- Icon: normal, themed light and themed dark all fine.

## Still wrong
1. A short network loss ends a one-to-one call (5 s and 10 s cuts, both times). LiveKit's full reconnect empties `remoteParticipants`, so `ParticipantDisconnected` fires, and the 3 s check at `CallController.kt:722` hangs up while LiveKit is still reconnecting. Possible fix: skip that hang-up unless the room state is CONNECTED, and check again after `RoomEvent.Reconnected`.
2. A long network loss leaves the call stuck (about 3.5 min cut). The screen kept "2 connected" and a running timer, with no sign of trouble. About 2.5 min after the network came back it still hadn't recovered, and the app was no longer in the room on the server. Leave worked. Nothing in `CallController` handles `RoomEvent.Reconnecting`.
3. After a short cut the chat says "In a call: Alice, You" with "Switch", although this device has left.
4. The dark opening screen is pure black around a pale disc, not the app's navy. `values-night/themes.xml` sets `windowBackground` but no splash colour.
