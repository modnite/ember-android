# Beta19: emulator checks (commit 0a4f041)

Android 14 emulator, debug build, local test server and test accounts, one-to-one video call with both cameras on. Each cut was run once.

| Cut | Reconnecting shown | Came back | Other side saw you leave |
| --- | --- | --- | --- |
| 9 s | yes | by itself; picture about 4 s after the network | no |
| 10 s | yes | by itself; picture about 3 s after the network | no |
| 32 s | yes | by rejoining; sound 2 to 3 s and picture 4 s after the network | the call server did (about 11 s); the chat kept listing both |
| 90 s | not captured | no: call ended 37 s after the cut | yes; chat listed one person 12 s after the call ended |

- Timer: carries on counting the whole call after each recovery.
- Other person muted for 30 s, then unmuted but silent for 18 s: no "Reconnecting…", no rejoin.
- No freezes, no crashes.
- "Sound" means sound packets arriving. The emulator has no real microphone, so nobody listened to it.

## Still off
1. The 90 s cut never reached the 60 s limit. LiveKit noticed at once, gave up after its own tries and sent `Disconnected`, and the app hung up at 37 s. An outage of 40 to 60 s can therefore still end the call. To honour the limit, `Disconnected` while `lostAt != 0` should wait and rejoin instead of calling `hangup()`.
2. Right after the network returned from the long cut, the chat said "In a call: Alice, You" with "Switch". It changed to "Join" within a few seconds.

## Log lines (tag Call)
    22:59:04.363 W connection lost: state=CONNECTED net=false silent=false      (32 s cut)
    22:59:35.454 W rejoin: lost for 31 s with the network up
    23:00:09.020 W connection lost: state=CONNECTED net=false silent=false      (9 s cut)
    23:00:43.250 W connection lost: state=CONNECTED net=false silent=false      (10 s cut)
    23:01:28.373 W connection lost: state=RECONNECTING net=false silent=false   (90 s cut)
    23:02:05.031 I pip params set, phase=Idle                                   (call ended; no "giving up" line)
