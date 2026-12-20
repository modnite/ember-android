# Beta23: emulator checks (commit 1dab207)

Android 14 emulator, debug build, hearth-server from GitHub run locally, test accounts, one-to-one video call with both cameras on. The other person (Alice) is a script that stays online and logs what the server tells her; nobody looked at a second screen.

| Test | Result |
| --- | --- |
| Alice leaves | the app hung up 3.7 s later and the server ended the call 4.2 s after she left (23 s in beta22). Again 3.9 s in a second call |
| You leave | Alice was told you were gone 1.1 s after the tap; she stayed in the call |
| 10 s cut, twice | came back by itself both times, sound and picture about 8 to 9 s after the network |
| You leave after such a cut | Alice was told 1.1 s after the tap |
| Your chat after each call | no banner when the call was over; "In a call: Alice" with "Join" while she was still in it |

No freezes, no crashes. `chat-after-the-call.png`: top, after Alice left; bottom, after you left while she stayed.

## Still off: 20 s when the last person leaves from another client
When Alice left last, at 23:55:51.510, the server logged "call kept: the media room is not empty" and ended the call at 23:56:11.527. The script sends `call.leave` before it disconnects from LiveKit. The web app does the same (`web/src/components/CallView.tsx`, `signalCallLeave` before `room.disconnect()`, read on cdsrv), so it should show the same delay; that was not run. A fix in the server's `endIfEmpty` (look again after 1 to 2 s when somebody left on purpose) would cover every client.

## cdsrv compared with GitHub (read only, nothing changed)
`/opt/hearth-src/server/src/realtime.ts` differs from GitHub main in 10 lines. `endIfEmpty`, `leaveCall`, `endCall`, `endCallAfterGrace`, `mediaRoomOccupied`, `removeDevice` and `deferLeave` are identical, and `EMPTY_CALL_GRACE_MS` is 20 s in both. This compared the source folder, not the code inside the running container.

## Log lines
    23:52:35.131 Alice leaves
    23:52:38.861 app: pip params set, phase=Idle
    23:52:39.356 server: call ended
    23:53:23.624 Leave tapped in the app
    23:53:24.279 app: pip params set, phase=Idle
    23:53:24.772 server tells Alice: only Alice in the call
    23:53:54.048 app: connection lost: state=CONNECTED net=false silent=false   (first 10 s cut)
    23:55:43.698 Leave tapped in the app, after the second cut
    23:55:44.801 server tells Alice: only Alice in the call
