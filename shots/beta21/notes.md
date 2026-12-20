# Beta21: emulator checks (commit 4b0d522)

Android 14 emulator, debug build, local test server and test accounts, one-to-one video call with both cameras on. One run each, except the 10 s cut (three).

| Test | Result |
| --- | --- |
| Join a call | no "connection lost" line when joining (three joins) |
| Other person leaves, no outage before | call ended 3 to 4 s later, no call banner in the chat |
| 90 s cut | no "muted" or "camera off" labels at 25 s and 50 s; "giving up after 60 s"; chat said "In a call: Alice" with "Join", right before and after the network returned |
| 10 s cut, three times | came back each time, picture 7 s after the network |
| 40 s cut, then the other person leaves | rejoined, picture 2 to 3 s after the network; call ended 3 to 4 s after they left; **leftover banner, see below** |

No freezes, no crashes. "Sound" was not listened to.

`chat-after-the-call.png`: top, after a normal leave; middle, after the 90 s cut; bottom, after the rejoin and leave.

## Still off: leftover banner after a rejoin
23:29:14 Alice left, 23:29:17 the call ended in the app. The chat said "In a call: Alice" / "Join" at 23:29:19 (Alice had already gone), then "In a call: You" / "Switch" from 23:29:22. It was still there at 23:30:13 and gone at 23:30:24, so 56 to 67 s after the call ended. The network was fine throughout.

Likely cause, from reading the code, not proven with a log: after the outage the app was not yet back on the chat websocket. It was either waiting between tries (`Realtime.lost()`, up to 30 s) or still treating the dead socket as open (pings go out every 25 s).
- `call.leave` was then lost: `Realtime.send()` drops a frame when there is no socket, and a dead socket delivers nothing. `call.join` in `rejoin()` can be lost the same way.
- `forgetMeInCall` worked, but the `ready` frame on reconnect then replaced the list with the server's, which still had the app in the call.
- `Repository.onNetworkAvailable()` is meant to reconnect at once when the network returns, but nothing in the app calls it. `Realtime.nudge()`, which it uses, also does nothing while `_connected` is still true, so a dead socket would be left alone.

Suggestion: call `onNetworkAvailable()` from a network callback (or at the start of `rejoin()`), have it replace the socket even if it looks connected after an outage, and after `ready` send `call.leave` again for a call that was left while offline.

## 10 s cut compared with beta20
In beta21 the app left and rejoined the LiveKit room in all three runs, and both pictures were blank during the cut. Beta20 on the same emulator did the same in two of three runs, and resumed without leaving in the third (picture after 4 s). So this varies from run to run and is not shown to be new in beta21.

## Log lines (tag Call)
    23:24:53.011 I pip params set, phase=Connected                           (joined, nothing lost)
    23:25:01.399 W connection lost: state=CONNECTED net=false silent=false   (10 s cut)
    23:25:22.468 W connection lost: state=CONNECTED net=false silent=false   (90 s cut)
    23:26:00.620 W room disconnected during an outage; waiting to rejoin
    23:26:22.602 W giving up after 60 s
    23:27:34.776 W connection lost: state=CONNECTED net=false silent=false   (10 s cut)
    23:27:55.726 W connection lost: state=CONNECTED net=false silent=false   (10 s cut)
    23:28:19.778 W connection lost: state=CONNECTED net=false silent=false   (40 s cut)
    23:28:57.766 W room disconnected during an outage; waiting to rejoin
    23:29:00.896 W rejoin: lost for 41 s with the network up
    23:29:17.368 I pip params set, phase=Idle                                (other person left at 23:29:14)
