# Beta17: emulator checks (commit 6b64194)

Android 14 emulator, debug build, local test server and test accounts, one-to-one video call.

- 5 s and 10 s network cuts: the call survives. "Reconnecting…" on the call screen, strip and card, then the timer. The other side got picture and sound again 5 to 10 s after the network came back.
- Cut of over a minute: the call ended about 55 s after the cut. The app took about 17 s to notice, then LiveKit gave up after 10 tries (38 s), before the 45 s limit. The server listed only Alice afterwards and the chat said "Join".
- `removeParticipant` with the camera on: no freeze, call ended.
- Opening screen: navy in dark mode (#0D1620), pale in light mode.

Small things:
1. While reconnecting, the call screen shows only your own tile, large, as "You · camera off", although your camera button is on. The other person's tile disappears.
2. While reconnecting, the floating card's picture turns grey instead of the person's colour.
3. When the call gives up, it closes without saying why.
