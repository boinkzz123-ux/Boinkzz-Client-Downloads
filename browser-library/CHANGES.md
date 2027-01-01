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
