# Rebel6969 patches

A deduplicated Morphe patch provider for **Plus Messenger (`org.telegram.plus`)**, **Reddit (`com.reddit.frontpage`)**, and **Truecaller (`com.truecaller`)**.

Reddit 2026.50.0 (2650001) support includes 124 canonical patch choices (117 defaults targeting 2026.50.0) from 177 reviewed source entries across 17 providers.
See the [Reddit selection, exclusions and catalog](docs/REDDIT.md) and [Reddit source coverage](docs/reddit-provider-coverage.json).
147 entries from the six baseline Plus providers (plus three additional audited providers) resolve to 80 canonical entries; **79 Plus patches** are included (77 defaults), with branding excluded.
The GPL notices, pinned upstream provenance and internal extension namespaces are retained.
See [complete coverage and source pins](docs/provider-coverage.json) and [NOTICE](NOTICE).

Truecaller 26.49.9 (2649009) adds 40 deduplicated choices (35 defaults) from 69 reviewed entries across seven providers, preserving original identity and SMS components.
See [Truecaller selection and SMS permissions](docs/TRUECALLER.md) and [coverage](docs/truecaller-provider-coverage.json).

## Install

Add `https://github.com/rebel6969/morphe-patches` as a patch source in Morphe Manager.
[Add Rebel6969 to Morphe Manager](https://morphe.software/add-source?github=rebel6969%2Fmorphe-patches).
The provider name is **Rebel6969**. Releases contain a signed `.mpp` bundle, its SHA-256
checksums and an SBOM. A bundle is applied to an original APK by Manager/Desktop; it is
not an APK itself. The public verification key is [morphe-signing.pub](morphe-signing.pub).
Use Morphe Manager 2.11.0 or newer, with patcher 2.9.0 support.

## Supported and tested target

The port targets **Plus Messenger 13.4.3.0, version code 22790, arm64-v8a** from Google
Play (alongside Reddit **2026.50.0 / 2650001** and Truecaller **26.49.9 / 2649009**).
The original split package is merged before patching. Original Plus signer SHA-256:
`6ebb622268aad319dbe8a1f414837d2843a9b35856aefb7dee2971a3d493f276`.
Android 10 (API 29) or newer is required for Reddit and Truecaller targets; Android 9 or newer is required by the Telegram/Plus extension. Other Telegram compatibility
entries (13.4.6, version codes 74211/74219) are inherited from HushTelegram 0.0.29 and are not certified by this fork's Plus test.
Release verification results are published beside the bundle after testing.
The provider coverage ledgers and those release results define this fork's scope.
The inherited HushTelegram source census and Windows release tooling retain upstream
research and policy decisions for reference.

## Configuration

All 79 non-branding Plus patches are available. The verification APK selects 77: **Use registered
Maps API key** and **Use registered Telegram API credentials** require values from the
owner and are left unselected. Branding and launch-logo patches are absent from the published bundle to preserve the original app identity. Register your Telegram app at
[my.telegram.org/apps](https://my.telegram.org/apps) to get its API ID and hash.
A phone login does not generate these development credentials.

The app retains the original Plus Messenger identity: launcher label **Plus**, original icons, package `org.telegram.plus` and stock app version. Independent runtime
switches retain their defaults: enable the features you want in Rebel6969 settings.
Conflicting settings are not forced on together. Local Premium changes local UI only;
server subscriptions, paid services and Telegram's limits still depend on the account.
The native account allocation is preserved. Original Firebase initialization and
Messaging are preserved for push registration.

**Local Premium features** and **Bypass translation restrictions** are selected during
patching and have no separate in-app switch. Repatch without them to remove those changes.

## Build

Use JDK 21, Android SDK build-tools 37.0.0 and the repository's Gradle wrapper. The
Morphe dependency requires GitHub Packages access with `read:packages`.

```bash
export ANDROID_HOME=/path/to/android-sdk
export GITHUB_ACTOR=your-github-name
export GITHUB_TOKEN=your-read-packages-token
./gradlew :patches:generatePatchesList :patches:buildAndroid --no-daemon
```

The bundle is `patches/build/release/patches-1.3.0.mpp`. For a signed release set
`MORPHE_SIGNING_KEY` to the base64 Ed25519 seed matching the public key before building.
Keep private signing material outside this repository. Run patch and extension tests
with `./gradlew :patches:test :extensions:telegram:test`; fixture tests additionally
require the original APKs specified by `HUSHTELEGRAM_FIXTURE_DIR`. A skipped fixture is
not a passed device test. Use Morphe Desktop's strict patch mode and inspect the result
report for an empty `failedPatches` list before signing and installing an APK.

## Patches

This table lists the 81 entries inherited from the Plus provider; 79 apply to Plus Messenger. Reddit has a separate [catalog](docs/REDDIT.md).
Names and descriptions below are checked against the generated Morphe catalog.

| Patch | Description |
| --- | --- |
| `Add Repeat to the message menu` | Adds Repeat, Copy photo, Message details and Quick forward to a message's press-and-hold menu, for resending, copying and forwarding faster. All four start off. Turn them on in HushTelegram settings > Conversations. |
| `Allow chat blur on slower phones` | Lets slower phones show the blurred chat header and panels that Telegram keeps for fast phones. Starts off. Turn it on in HushTelegram settings > Look and feel. |
| `AMOLED black` | Gives Telegram's Night and Dark themes pure black screens for a darker look. Message bubbles and menus keep their colors. On Android 13 and up the launch screen turns black too while your phone is in dark mode. Starts off. Turn it on in HushTelegram settings > Look and feel, then restart Telegram. |
| `Ask before sending a sticker` | Asks you to confirm before a sticker, GIF, voice or video message, or call goes out, so a stray tap doesn't send it. All four start off. Turn them on in HushTelegram settings > Conversations. |
| `Auto-forwarding rules` | Forwards new messages others send in one chat to another by rules you set, every message or only messages with media. A forward from any account you're signed in to is never forwarded again, so rules can't loop, and at most 20 go out a minute. Starts off. Turn it on and add rules in HushTelegram settings > Privacy. |
| `Bot token sign-in` | Adds a Sign in with a bot token button to the phone number screen, so an account can sign in as a bot made with @BotFather. The bot sees a chat once someone messages it, without older history, contacts or stickers. Starts off. Turn it on in HushTelegram settings > Chat list. |
| `Bypass channel restrictions` | Lets you forward, copy and save from channels and chats that turn those off. A second switch, Open restricted channels, opens channels, groups and messages Telegram marks unavailable for copyright or local law, as long as Telegram still sends them, and offers a channel that banned you on the web. Both start off. Turn them on in HushTelegram settings > Privacy. |
| `Bypass integrity check` | Makes Telegram's two emulator checks always say your phone isn't an emulator. Starts off. Turn it on in HushTelegram settings > Privacy. |
| `Bypass translation restrictions` | Keeps Plus Messenger's message translation available when a chat's hidden-translation flag would suppress it. Separate from the configurable translate bar and outside translation service. |
| `Change sticker size` | Shows stickers in chats smaller or larger than Telegram does, at a size you pick. Animated emoji and dice keep their size. A second switch, Keep downloaded stickers, keeps sticker files out of Telegram's automatic cache cleanup, so packs you've used don't download again. A Sticker panel size row shows fewer, bigger stickers in the sticker panel and its search. All three start off. Change them in HushTelegram settings > Look and feel. |
| `Chat preview buttons` | Adds Open chat and Close preview to the menu under a chat you press and hold, so the preview opens fully or goes away with one tap. Starts off. Turn it on in HushTelegram settings > Chat list. |
| `Disable analytics` | Stops Telegram from reporting how you use the app, like how long you read channel posts and what you tap on Premium screens, and keeps the camera from reporting your phone's maker and model. Messages, calls and notifications work as before. On by default. Turn it off in HushTelegram settings > Privacy, where Receive only mode, Power off accounts, Instant lock, Don't notify contacts and Duress passcode also live, all off by default. |
| `Disable call debug upload` | Stops your phone from sending call problem reports and log files to Telegram when its server asks for them. On by default. Turn it off in HushTelegram settings > Privacy. |
| `Disable chat swipe actions` | Stops a sideways swipe on a chat from archiving, muting, pinning, deleting or marking it read, so a slip can't change a chat. Press and hold still has every action. Starts off. Turn it on in HushTelegram settings > Chat list. |
| `Disable double-tap reactions` | Stops a double tap on a message from adding a reaction, handy if you keep reacting by accident. Starts off. Turn it on in HushTelegram settings > Conversations. |
| `Disable draft link previews` | Keeps Telegram from looking up a link's preview before you send the message. Sent messages still get a preview. The same page has Keep drafts on this phone, so unsent drafts stop syncing to your other devices, and Keep searches on this phone, so what you type in the main search isn't sent to Telegram. Each starts off. Turn them on in HushTelegram settings > Privacy. |
| `Disable pull to archive` | Stops pulling down the chat list from opening the hidden archive. Open it from Archived chats in the chat list's menu instead. Starts off. Turn it on in HushTelegram settings > Chat list, then restart Telegram. |
| `Disable pull to next channel` | Stops pulling up at the bottom of a channel from jumping to the next channel. A second switch does the same for forum topics. The channel switch starts on and the topic switch starts off. Find them in HushTelegram settings > Conversations. |
| `Disable update checks` | Stops Telegram from offering its own updates from telegram.org, which can't install over a patched app. Patch each new version in Morphe Manager instead. On by default. Turn it off in HushTelegram settings > More settings > Updates. |
| `Exact numbers` | Shows member, subscriber, view, reply and reaction counts in full, like 12,345 instead of 12.3K. Starts off. Turn it on in HushTelegram settings > Look and feel. |
| `Faster downloads` | Plus Messenger uses 1 MB pieces and 12 concurrent requests when enabled, preserving the small-piece fallback. Other Telegram builds download in 512 KB pieces, 8 at a time, the way Telegram already does for accounts its servers pick, instead of 128 KB pieces 4 at a time. If a big piece fails, Telegram still drops back to small ones. A second switch, Hold automatic downloads on Data Saver, keeps Telegram from downloading media on its own while Android's Data Saver is on and the network is metered. A third, Faster uploads, keeps four times as many upload pieces in flight. A fourth, Download manager, runs downloads one at a time in the order you asked and adds a Downloads row to the side menu. A fifth, Send photos and videos in the best quality, sends photos in HD and videos at their own size unless you lower one first. All five start off. Turn them on in HushTelegram settings > Playback. |
| `Folders by chat type` | Makes Private, Groups, Channels and Bots folders in one tap. They're Telegram's own folders, so they show as tabs above the chat list and on your other devices too. Turning it off removes the ones it made, unless you renamed or changed them. Starts off. Turn it on in HushTelegram settings > Chat list. |
| `Free proxies` | Downloads a public list of MTProto proxies, times them and keeps the 10 fastest in Telegram's proxy list, refreshed every 6 hours. Telegram connects through them unless you use a proxy of your own. The phone number screen also always has the proxy button, so you can add one before you sign in, and Proxy order puts Telegram's proxy list in an order of your own, with pinned proxies on top. V2Ray-style servers routes Telegram through your own VMess, VLESS, Trojan and Shadowsocks servers by way of a proxy that runs inside Telegram. Finding proxies and V2Ray-style servers start off. Turn them on in HushTelegram settings > Chat list. |
| `Gallery camera on tap` | Keeps the attachment gallery from starting the camera or asking for camera access when it opens. The camera starts when you tap its tile. Starts off. Turn it on in HushTelegram settings > Privacy. |
| `Hide ads` | Removes sponsored messages in channels, sponsored accounts in search and ads in Telegram's video player, so you see fewer ads. On by default. Turn it off in HushTelegram settings > Ads. |
| `Hide blocked users in groups` | Leaves messages from people you've blocked out of groups and supergroups you open, and keeps them from notifying you. Nothing is deleted. Starts off. Turn it on in HushTelegram settings > Conversations. |
| `Hide channel bar buttons` | Removes the Search, Direct messages and Info buttons from the bar at the bottom of a channel. Mute and Join stay. Starts off. Turn it on in HushTelegram settings > Look and feel. |
| `Hide contacts on Telegram` | Hides the Your contacts on Telegram list that shows under a short chat list. Chats, folders and search stay. Starts off. Turn it on in HushTelegram settings > Chat list. |
| `Hide Contacts tab` | Removes the Contacts tab from the bar at the bottom of the main screen, and swiping doesn't open its page either. The Calls or Settings tab stays as Telegram has it, and the chat list's new message button still opens your contacts. A second switch, Compact bottom bar, makes that bar shorter and only as wide as its tabs need. A third, Side menu, brings back a menu that slides in when you swipe right on the chat list. All three start off. Turn them on in HushTelegram settings > Chat list. |
| `Hide folder tab counters` | Hides the unread count on each folder tab above the chat list, for a calmer look. A second switch, Open a folder at launch, opens the chat list on a folder you pick instead of All Chats. Both start off. Turn them on in HushTelegram settings > Chat list. |
| `Hide gallery camera tile` | Removes the live camera tile from the attachment menu's photo grid, so the grid starts with your photos. Starts off. Turn it on in HushTelegram settings > Conversations. |
| `Hide greeting stickers` | Hides the sticker that an empty private chat offers to send as a greeting. Starts off. Turn it on in HushTelegram settings > Conversations. |
| `Hide keyboard on scroll` | Closes the on-screen keyboard when you start scrolling a chat, so you can read more. Starts off. Turn it on in HushTelegram settings > Look and feel. |
| `Hide messages by keyword` | Leaves messages that match your own words or regular expressions out of the groups and channels you open, with one list for groups and one for channels. Private chats and your own messages stay. Nothing is deleted, and the filters stay on the phone. Starts off. Turn it on in HushTelegram settings > Conversations. |
| `Hide phone number` | Covers your own phone number with dots in Settings and your profile, which helps when you share your screen. A second switch, Don't share my number by default, leaves the share-my-number box clear when you add someone as a contact from their chat. Both start off. Turn them on in HushTelegram settings > Privacy. |
| `Hide popular apps` | Hides the Popular apps list on the Apps tab of search and stops Telegram from loading it. On by default. Turn it off in HushTelegram settings > Ads. More switches there start off. Search only my chats keeps search to your own chats and contacts, with nothing public. Find names in styled letters finds names written in decorative letters when you type plain ones. Disable secret chats ignores it when someone asks for a secret chat, with no answer sent back. |
| `Hide Premium, gifts and Stars` | Removes Premium, Stars, My Grams, Wallet, Business and Send a Gift from Settings, Wallet and Send Gram from the chat, profile and link menus, Gifts tabs on profiles, the Gift button in channels, and Premium stickers, their effects and Premium emoji packs for an account without Premium, for a less cluttered app. On by default. Turn it off in HushTelegram settings > Ads. |
| `Hide promotional banners` | Hides Premium, birthday and low Stars balance banners above your chat list. Account security notices still show. On by default. Turn it off in HushTelegram settings > Ads. |
| `Hide recommendations` | Hides suggested similar channels and bots, and stops Telegram from loading new suggestions. On by default. Turn it off in HushTelegram settings > Look and feel. |
| `Hide Send as button` | Hides your picture next to the message box in groups and channels where you could post as a channel, while you're posting as yourself. Starts off. Turn it on in HushTelegram settings > Look and feel. |
| `Hide sender names when forwarding` | Turns on Telegram's Hide sender's name option each time you forward, from the forward preview, the Share sheet or the chat picker when you pick several chats, so copies arrive without the original author. You can still turn it off in the preview or the Share sheet's send menu. Forwards to Saved Messages keep the sender. Starts off. Turn it on in HushTelegram settings > Conversations. |
| `Hide sponsored proxy channel` | Hides the sponsored channel a proxy adds to your chat list and folders. Your proxy settings aren't touched. On by default. Turn it off in HushTelegram settings > Ads. |
| `Hide Stories` | Removes the story bar above your chats, the rings around profile pictures and the Post Story button. Profile stories and archives stay. On by default. Turn it off in HushTelegram settings > Chat list. |
| `Hide Telegram Features and Invite Friends` | Removes the Telegram Features row from Settings and the Invite Friends rows from Contacts. Starts off. Turn it on in HushTelegram settings > Look and feel. |
| `Hide time on stickers` | Removes the time and read checks from stickers and big animated emoji in chats. Starts off. Turn it on in HushTelegram settings > Look and feel. |
| `Hide translate bar` | Hides the translate bar at the top of chats in another language. Translate moves to the chat's menu. Starts off. Turn it on in HushTelegram settings > Conversations. |
| `Holiday look all year` | Shows Telegram's Santa hat and New Year snow all year, not just around New Year. Starts off. Turn it on in HushTelegram settings > Look and feel. The same page has Emoji next to the chat list title, which puts an emoji or a few letters of your choice after Telegram's name, on this phone only. |
| `HushTelegram settings` | Adds a HushTelegram row to Telegram's Settings, where you turn features on or off, pause HushTelegram, save your choices and export a report. You can also press and hold Telegram's app icon or the Telegram title at the top of the chat list. Works as soon as you patch it in, with no switch. |
| `Ignore mentions in muted chats` | Stops mentions and replies in groups or channels you've muted from notifying you. Chats you haven't muted notify as before. Starts off. Turn it on in HushTelegram settings > Notifications. |
| `Keep captions with their photos` | When you remove or reorder photos that each have a caption in the attach menu, every caption stays with its own photo instead of moving to the new first photo. On by default. Turn it off in HushTelegram settings > Conversations. |
| `Keep deleted messages` | Keeps a message on your phone when someone else deletes it, and marks it deleted next to the time. Your own deletes still work normally. Starts off. Turn it on in HushTelegram settings > Conversations. |
| `Keep videos muted on volume keys` | Makes the volume keys only change the volume in a chat, instead of playing the video on screen with sound. Starts off. Turn it on in HushTelegram settings > Playback. |
| `Local Premium features` | Enables Plus Messenger's local Premium UI for your own account. Other users retain their real Premium status. Keeps the native account-slot allocation. Server subscriptions, upload limits and paid services still require Telegram's entitlement. |
| `Lyrics and song dates` | Adds Lyrics to the music player's menu, found on lrclib.net and scrolling along with the song, and shows when you added each song to your profile. Starts off. Turn it on in HushTelegram settings > Playback. |
| `Message times with seconds` | Shows seconds in each message's time, like 9:41:27 PM, so messages sent close together are easy to tell apart. Starts off. Turn it on in HushTelegram settings > Look and feel. |
| `My messages` | Adds My messages to a group's menu at the top, which searches the group for the messages you sent. Starts off. Turn it on in HushTelegram settings > Conversations. |
| `Never send an uncropped photo` | When Telegram can't finish cropping a photo, keeps the editor open and asks you to try again instead of sending the photo uncropped. On by default. Turn it off in HushTelegram settings > Conversations. |
| `Open links externally` | Opens ordinary web links in your browser instead of inside Telegram. Telegram links, sign-in and payment pages work as before. On by default. Turn it off in HushTelegram settings > More settings > Links. A second switch there, Keep your location from Mini Apps, starts off. With it on, Mini Apps and web pages opened in Telegram are told your location isn't available. |
| `Play voice messages one at a time` | Stops the next voice or video message from playing by itself when one ends. A second switch, Keep voice messages quiet while locked, stops voice and round video messages from starting while your phone is locked. Both start off. Turn them on in HushTelegram settings > Playback. |
| `Proxy in the chat list menu` | Keeps Proxy in the chat list's menu, which Telegram only shows while a proxy is on or where Telegram is blocked. Starts off. Turn it on in HushTelegram settings > Chat list. |
| `Quiet contacts nag` | Once you've said no, stops the Contacts tab from asking for contacts access again and clears its warning badge. On by default. Turn it off in HushTelegram settings > Look and feel. |
| `Repair Firebase push registration` | Tries to help a patched Telegram sign up for push notifications, by giving Google's Firebase service Telegram's original certificate. If Telegram's server still turns the sign-up down, as it does with your own API ID, it turns on Telegram's own Keep-Alive Service and Background Connection instead, unless you've set either one yourself. While Keep-Alive Service is on, it runs with a quiet notification so Android doesn't stop it in the background. On by default, except for a root mount, which keeps Telegram's own certificate. Turn it off in HushTelegram settings > Notifications. |
| `Reveal spoilers` | Shows spoiler text, photos and videos without the cover, so you don't have to tap. View-once media, sensitive content and login codes stay covered. Starts off. Turn it on in HushTelegram settings > Conversations. |
| `Save downloaded files` | Copies each file and song you download to Download/Telegram on your phone, where file managers and other apps can open it, the way Save to Downloads does one at a time. Files from secret chats and from chats that don't allow saving stay in Telegram. Starts off. Turn it on in HushTelegram settings > Playback. |
| `Show user and chat IDs` | Adds a copyable ID number for a user or chat to the profile menu. A second switch also shows where the profile photo is stored. A third, Special contacts, adds Track this user to a person's profile menu and keeps a history of their status and profile changes on this phone. All three start off. Turn them on in HushTelegram settings > Look and feel. |
| `Silence people outside your contacts` | Shows notifications from people who aren't in your contacts without sound or vibration. Bots, reminders and login codes keep their sound. Starts off. Turn it on in HushTelegram settings > Notifications. |
| `Start the camera on the rear lens` | Opens the attachment menu's camera on the rear lens every time, not the lens you used last. Starts off. Turn it on in HushTelegram settings > Conversations. |
| `Strip link tracking` | Removes tracking tags like utm_source, gclid and fbclid from links you open or share. Links with any other extra part stay unchanged. A second switch, Clean links when you copy or paste, does the same for a link you copy or paste into the message box. A third, No automatic sign-in on Telegram's sites, opens links to Telegram's own websites without the sign-in token Telegram adds for your account. All start off. Turn them on in HushTelegram settings > More settings > Links. |
| `Suppress screenshot notification` | Stops Telegram from telling the other person you took a screenshot, in regular and secret chats. Starts off. Turn it on in HushTelegram settings > Privacy. |
| `Swipe back on profiles` | Makes a swipe right on a profile's photos or media tabs go back, like the rest of the profile. Starts off. Turn it on in HushTelegram settings > Look and feel. |
| `Test server sign-in` | Shows Telegram's Test Backend box on the sign-in screen for every new account. Tick it to sign that account in on Telegram's test servers, kept apart from your other accounts. Starts off. Turn it on in HushTelegram settings > Chat list. |
| `Text direction` | Adds Right to left, Left to right and Control character to the text menu of the message box, so you can set which way a line reads or add an invisible Unicode mark. Starts off. Turn it on in HushTelegram settings > Conversations. |
| `Translate with an outside service` | Adds Translate here to a message's menu and Translate this chat to a chat's menu. Text you turn on goes to Google's web translate, or to an AI service with your own key if you set one, one message at a time, and nothing is sent before that. With an AI service, a How to translate box lets you say how you want it done. Telegram's own translation and its Premium checks stay as they are. Starts off. Turn it on in HushTelegram settings > Conversations. |
| `Turn off haptic feedback` | Stops Telegram from vibrating for taps, long presses, swipes and wrong entries. Calls and notifications still vibrate. Starts off. Turn it on in HushTelegram settings > Look and feel. |
| `Turn off reaction effects` | Stops the emoji burst and fly-in when someone reacts. The reaction still shows on the message. Starts off. Turn it on in HushTelegram settings > Look and feel. |
| `UnifiedPush notifications` | Lets Telegram get its notifications through a UnifiedPush app like ntfy, for phones where Firebase notifications don't arrive. Telegram's servers wake it through the app, and the messages still come from Telegram. It also turns on Telegram's own Keep-Alive Service and Background Connection, unless you've set either one yourself, so messages keep coming while Telegram is closed. Starts off. Turn it on in HushTelegram settings > Notifications. |
| `Use normal paste` | Pastes text exactly as you copied it, without Telegram adding formatting, tables or code styling. A second switch, Mention by ID, turns @ and a user ID typed in the message box into a real mention of people the app has already seen. Both start off. Turn them on in HushTelegram settings > Conversations. |
| `Use registered Maps API key` | Lets maps in your patched Telegram use a Google Maps key you registered. Leave the option empty to keep Telegram's key. It has no switch and isn't selected by default. Turn on Expert mode in Morphe Manager to pick it and enter your key. |
| `Use registered Telegram API credentials` | Signs in to Telegram with the API ID and hash you registered at my.telegram.org. Fill in both options, or leave both empty to keep the originals. It has no switch and isn't selected by default. Use Expert mode in Morphe Manager. |
| `Use system font` | Draws Telegram's bold, italic and code text in your phone's font instead of the one built into the app. Starts off. Turn it on in HushTelegram settings > Look and feel, then restart Telegram. |
| `Voice messages in the music player` | Makes tapping the bar above a chat, while a voice message plays, open Telegram's full music player with a seek bar. A second switch gives voice messages next and previous in the notification, on the lock screen and on headphones. Both start off. Turn them on in HushTelegram settings > Playback. |

## Credits and license

This fork is based on [HushTelegram](https://github.com/SysAdminDoc/HushTelegram).
Additional sources are credited in [NOTICE](NOTICE), [provenance.json](provenance.json)
and [the coverage ledger](docs/provider-coverage.json). The original upstream guide is
preserved in [docs/UPSTREAM_README.md](docs/UPSTREAM_README.md) as historical reference.
The source is distributed under [GPL-3.0](LICENSE), including the retained section 7 notices.

## Credential checks

Run `python3 -I -B scripts/check-secrets.py` before pushing. For release builds, add
`--artifact patches/build/release/patches-1.3.0.mpp` to scan every compiled payload too.
The check reports only file, line and credential type, never a matched value. GitHub runs
the same source check on pushes and pull requests. Synthetic token fixtures are constructed
at runtime; production credential literals are not allow-listed.

The public Git history was reset to a clean 1.1.2 snapshot for credential cleanup, and earlier releases/tags were removed. Refresh existing clones before contributing; do not merge the retired history back into this repository. Attribution and pinned upstream provenance remain in the source and NOTICE. This cleanup does not verify provider-side revocation of the inherited key.
