# Checks of 1.20.0-beta13

Commit 1f5aa7d, debug build, Android 14 emulator, test server 1.3.1 and a local LiveKit server. The other caller was a test account on the PC sending a made-up picture and a tone.

## Bug: the app freezes when the connection drops with the camera on

Reproduced by joining with the camera on, then removing the app from the LiveKit room (RoomServiceClient.removeParticipant). The app stops responding and was still frozen 55 seconds later. It also happened once by itself when the emulator was overloaded and the server closed the connection. Both had the same main thread stack:

    ThreadUtils.invokeAtFrontUninterruptibly
    SurfaceTextureHelper.stopListening
    LensCapturer.closeCamera      (LensCapturer.kt:258)
    LensCapturer.stopCapture      (LensCapturer.kt:273)
    LocalVideoTrack.stopCapture
    CallController.stopCamera     (CallController.kt:327)
    CallController.hangup         (CallController.kt:653)
    CallController.onEvent        (CallController.kt:703, RoomEvent.Disconnected)

Line 273 is the branch for handler == null, so the capturer had already been stopped once. Likely cause, not confirmed: LiveKit has already stopped and disposed the track, its helper thread is gone, and stopListening waits for that thread with no time limit. Possible fix: make stopCapture do nothing the second time, and clear helper after the first.

The other person leaving, with the camera on, ended the call normally (tried twice).

## The four beta12 points: fixed

Shared media tabs are chips, Send to asks first (Cancel and Send both work), voice messages show their length, and received ones use the blue tint. The sample voice files were made at 64 kbit/s, so other rates were not checked.

## Call strip and card: work

Seen on Chats, Contacts, Settings and in a chat, light and dark. The card can be dragged and keeps its place. Home turns the call into a system floating window.

## Small things

1. The chat list says "In a call, tap to join" for the call you are already in.
2. With cameras off, the card's picture has no frame and uses two letters (CT), where the rest of the app has a frame and one letter (C). It also showed your own picture over Alice's name once, just after the app was reopened.
3. The call screen writes 01:55 where the strip and card write 1:55.
4. The opening screen still has the orange Ember flame on white (debug build).

## Not tried

Ringing, group calls, and calls without video.
