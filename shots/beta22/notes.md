# Beta22: emulator checks (commit fc0c1bf)

Android 14 emulator, debug build, local test server and test accounts, one-to-one video call with both cameras on. Each test was run once. The test caller (Alice) stayed online after leaving a call.

| Test | Result |
| --- | --- |
| Normal call, Alice leaves | call ended 3 s later; no call banner in the chat |
| 10 s cut | came back: sound and picture about 8 s after the network. The app left and rejoined the LiveKit room, as beta20 and beta21 often did |
| 40 s cut | rejoined; sound and picture about 4 s after the network |
| Alice leaves after that rejoin | call ended 3 s later; no call banner in eight looks over the next 20 s (beta21 showed "In a call: You" for about a minute) |
| What Alice is told after the rejoin | the server kept listing both people, during the cut and after it |
| Chat open, 30 s cut, two messages sent during it, one as the network returned, one 7 s later | all there at the first look, within about 1 to 2 s; each shown once, in order |

No freezes, no crashes. Alice is a script, so "what Alice is told" is the server's messages to her, not a screen. Nobody listened to the sound. `messages-after-30-second-cut.png` is cropped.

## Still off: the other person sees the call for 20 s more
After Alice left at 23:43:37 and the app hung up at 23:43:40, the server still told Alice the app was in the call until 23:44:00. The first call was also still listed 14 s after it ended, so this does not need an outage.

Cause: the app sends `call.leave` just before it disconnects from LiveKit. The server's `endIfEmpty` then finds the media room still occupied, logs "call kept: the media room is not empty", and looks again only after `EMPTY_CALL_GRACE_MS` (20 s). It sends Alice nothing in between.

Suggestion, in hearth-server: look again after 1 to 2 s when somebody left on purpose, or tell the room right away that the list is empty. In the app: send `call.leave` after the LiveKit disconnect has finished.

## Log lines (tag Call)
    23:41:41.209 I pip params set, phase=Idle                                   (Alice left at 23:41:37.968)
    23:42:23.138 W connection lost: state=RECONNECTING net=false silent=false   (10 s cut)
    23:42:45.249 W connection lost: state=CONNECTED net=false silent=false      (40 s cut)
    23:43:25.463 W rejoin: lost for 40 s with the network up
    23:43:40.236 I pip params set, phase=Idle                                   (Alice left at 23:43:37.340)
