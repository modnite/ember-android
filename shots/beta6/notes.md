# Checks of 1.20.0-beta6

Commit 3ebeffa, debug build, Android 14 emulator, portrait. Local test server 1.2.2 for the white-screen runs and shots 01, 03, 04, 05; 1.3.1 for the rest. No crashes.

## White screen

| Route | beta5 | beta6 |
| --- | --- | --- |
| Own picture, then two quick taps on Back | 2 white of 4 | 0 of 16 |
| Chat, two quick taps on Back | 0 of 4 here, seen once by hand earlier | 0 of 8 |
| Chat, three quick taps on Back | not run | 0 of 2 |
| Chat, its picture, three quick taps on Back | 0 of 2 | 0 of 2 |
| Back swipe with a tap on Back | not run in this set | 0 of 2 |
| Back swipe with a tap on the picture | not run | 0 of 2 |
| Two quick back swipes | not run | 0 of 2, chat opened in 1 of 2 |

## Still to polish

1. Sticker drawer: the sticker area is a plain white box on the blue drawer (02), and an empty Favourites tab has no text.
2. Sticker packs: packs you can add are still split into "More packs" and "Signal packs" (06). The ones you have are together.
3. Sticker packs: only Hearth packs have the move arrows.
4. Add does nothing and says nothing when the server has no sticker support (seen on 1.2.2).
