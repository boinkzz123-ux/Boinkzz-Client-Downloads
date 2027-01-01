# Changes from MCEF Codec 0.1.2

This folder is [MCEF Codec](https://github.com/menntdev/mcef-codec) by mennt, version 0.1.2 for Minecraft 26.2
(commit `132576a`), under the LGPL-2.1. See `LICENSE`, `COPYING.LESSER`, `LICENSE-java-cef` and `NOTICE`.

Changed for Boinkzz Client on 2026-12-30:

- The browser is not downloaded or started with the game. That happens the first time someone watches a stream.
- It can only open the player page that Boinkzz Client serves on the same computer.
- The ad blocker is off and its lists are never downloaded.
- It no longer closes other programs' `jcef_helper.exe` processes.
- It no longer hides that it is an automated browser, and it does not ask for the Widevine module.
- (2027-01-01) A browser that is closed while it is still being made no longer stays open.
- (2027-01-01) The browser runs on its own thread instead of once per frame of the game, so a slow game doesn't hold up the video. Pictures are handed to the game's thread, and only the newest one is shown.
- (2027-01-01) Chromium no longer slows the page down as if it were in the background.
- (2027-01-01) Twitch's player starts at 720p60 with low latency off, unless someone changes that in the player.
- (2027-01-01) Tells the game when the site's own player says an ad is playing, so the game can turn its sound down. Ads still play.
