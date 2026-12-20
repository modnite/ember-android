# Beta18: emulator checks (commit c0ca93b)

Android 14 emulator, debug build, local test server and test accounts, one-to-one video call. The two "reconnecting" pictures are cropped to leave out an emulator notification.

| Cut | What happened |
| --- | --- |
| 10 s | Noticed. The other person's tile and the card's colour stay. Picture and sound back both ways about 9 s after the network. |
| 9 s | Not noticed. Frozen picture, timer running, black card, no "Reconnecting…". Back about 4 s after the network. |
| 32 s | Stuck. Timer running, no "Reconnecting…", no picture or sound. Still stuck 67 s after the network came back, when Leave was tapped. Leave worked. |

## The stuck call
- 16 s after the cut LiveKit logged "Reconnecting to signal, attempt 1", then "Attempting soft reconnect" and `connecting to ws://…/rtc?reconnect=1`.
- Nothing more came from that attempt. When the network returned it logged "Reconnection is already in progress" and did nothing.
- The server had removed the app 21 s after the cut.
- The app showed no "Reconnecting…" the whole time, so `room.state` most likely stayed CONNECTED during the soft reconnect. `watchConnection()` only looks at `room.state`, so neither the label nor the 45 s limit applied. Not confirmed by reading the state directly.
- Probably the same fault as the long cut in beta14 (`shots/beta16/notes.md`).

Possible fix: let `watchConnection()` also count the call as lost when no media bytes have arrived for about 5 s while others are in the room, or when Android reports no network. If the network is back and it is still lost after about 10 s, drop the room and join again with a new token.

Also: both tiles say "camera off" while reconnecting, though both cameras are on.
