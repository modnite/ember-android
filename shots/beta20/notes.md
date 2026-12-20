# Beta20: emulator checks (commit cb44cdd)

Android 14 emulator, debug build, local test server and test accounts, one-to-one video call with both cameras on. Each test was run once.

| Test | Result |
| --- | --- |
| 10 s cut | "Reconnecting…", came back by itself; picture 2 to 3 s after the network |
| 45 s cut | "Reconnecting…", rejoined; sound 4 s and picture 6 s after the network. LiveKit had not given up, so this did not use the new code |
| 40 s cut, network restored 2 s after LiveKit gave up | rejoined; sound 2 s and picture 4 s after the network. This is the case that ended the call in beta19 |
| 90 s cut | "giving up after 60 s", call ended 60 s after the loss |
| Other person leaves | call ended 3 to 4 s later |

No freezes, no crashes. The timer carried on after each recovery. "Sound" means sound packets arriving; nobody listened to it.

## Still off
1. Leftover banner in the chat after a call ends (`leftover-call-banner.png`). After the 90 s cut it said "In a call: Alice, You" with "Switch", and was right again by 19 s after the network returned. After Alice left, with the network fine, it said "In a call: You" with "Switch" and cleared 13 to 21 s after the call ended. That call had been through a rejoin; a call without one was not checked.
2. In the long outage the tiles said "Alice · muted · camera off" and "You · camera off", although nobody had muted or turned a camera off.
3. Joining a call logs "connection lost: state=CONNECTING" once, so "Reconnecting…" may flash at the start. Not seen on a picture.

## Log lines (tag Call)
    23:11:13.269 W connection lost: state=CONNECTING net=true silent=false   (joining)
    23:11:30.632 W connection lost: state=CONNECTED net=false silent=false   (45 s cut)
    23:12:14.222 W rejoin: lost for 43 s with the network up
    23:12:46.417 W connection lost: state=CONNECTED net=false silent=false   (10 s cut)
    23:13:09.977 W connection lost: state=CONNECTED net=false silent=false   (90 s cut)
    23:14:03.321 W room disconnected during an outage; waiting to rejoin
    23:14:10.294 W giving up after 60 s
    23:14:10.318 I pip params set, phase=Idle
    23:15:14.139 W connection lost: state=CONNECTED net=false silent=false   (40 s cut)
    23:15:52.180 W room disconnected during an outage; waiting to rejoin
    23:15:54.249 W rejoin: lost for 40 s with the network up
    23:16:20.168 I pip params set, phase=Idle                                (other person left at about 23:16:16)
