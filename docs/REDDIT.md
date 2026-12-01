# Reddit patches

Reddit **2026.48.0 (2648001), arm64-v8a**, package `com.reddit.frontpage`.
The original Reddit name, icons, logos and version are preserved. The modified APK uses the retained Rebel6969 signing key.

The reviewed snapshot contains **69 official and 95 community entries from 15 providers**.
After deduplication and exclusions, the bundle has **111 Reddit patch choices**. **109 target 2026.48.0**, and the verification APK selects **105**.
The [coverage ledger](reddit-provider-coverage.json) records every source entry and immutable source commit.
The original APKM supplied by the user has SHA-256 `91cde1da04af8eeb467bb021b08b3263dcbd72692b51af94aa53c1dd8d746ea1`; all 27 split APK signatures verify against the original publisher.

## Selection

For Android rebuilds use Morphe Manager 2.9.0 or newer. In the Rebel6969 source options, enable **Experimental app versions** for Reddit 2026.48.0; this target retains the upstream experimental marker. Choose the original APKM from storage and use the Rebel6969 source on its own.

The bundle defaults select all **105** tested choices for 2026.48.0 in Morphe Manager. The 15 previously opt-in but tested features now join that default selection. The two incompatible older-version choices stay opt-in and are filtered by app version. Use only the Rebel6969 source for this selection; enabling duplicate provider bundles is outside this deduplicated set. Existing Manager selections may need **Reset to defaults** after updating the source.

The verification APK preserves current mature-content settings. `Block NSFW content`, `Local content gates`, `Proxy` and `Employee Debug Flags` are left unselected for the reasons in the ledger. `Private browsing mode` and the older mod-queue auto-enforce banner patch retain older targets and are unavailable on 2026.48.0.
Patch selection makes runtime switches available; it does not turn every switch on. Contradictory runtime choices should be configured individually.
The hard NSFW blocker also changes account preferences and requires repatching to remove. Selecting it together with Local content gates is rejected before an APK is produced. Local gate bypass is the opposite content policy.
Proxy requires a personal endpoint; credentials are entered on the device. Translation starts with English as the target language.

## Exclusions

Branding/name/icon replacement and the Lemmy-backend conversion are excluded.
Adobo’s prominent search-bar patch applies only through 2026.24.0 and is not represented as working on this target.
The more configurable navigation-bar implementation replaces the smaller overlapping glass-bar patch.
Post score/award controls use the official patch; additional comment controls use the adapted community implementation.
Wallpaper colours never recolour the Reddit logo in this bundle.

## Network behaviour

Optional archived content, gallery metadata and user insights use public Arctic Shift endpoints; deleted-content restoration can fall back to PullPush. These services receive the post/comment/user identifiers needed for the selected feature.
Media downloads can contact Reddit media hosts, Redgifs, Streamable, Imgur or Giphy when resolving that content. Translation uses Reddit’s existing translation path.
No personal account credentials are embedded. Third-party archive coverage and server access remain outside this bundle’s control.
User insights includes an optional accessibility service that must be enabled by the device owner; its added launcher shortcut is disabled.

Implementation changes for the pinned APK are described in [compatibility ports](REDDIT_PORTS.md).

## Catalog

| Patch | Description |
| --- | --- |
| `Always show Hide` | Adds an option to always show Hide in the menu of feed posts, also when Reddit replaces it with recommendation options. This patch works with Reddit 2026.40.0 and newer. |
| `Auto-translate Reddit content` | Automatically invokes Reddit's existing post and comment translation path. |
| `AutoModerator comments` | Adds an option to collapse or hide comments from u/AutoModerator. |
| `Block NSFW content` | Hides NSFW posts, always turns off 'Show mature content' (also on the Reddit account) and turns on safe search and NSFW image blurring. Removes the NSFW options from settings and incognito mode. This patch cannot be turned off in the app settings. |
| `Change share domain` | Replaces reddit.com in shared links with vxreddit.com, redditez.com or a custom domain. Configure in Settings → bin0culars mods. |
| `Collapse all comments` | Adds an option to show a button next to the comment count of a post that collapses or expands all comments. This patch works with Reddit 2026.40.0 and newer. |
| `Colorize comment indent lines` | Adds an option to give each reply level in a comment thread its own line color. |
| `Comment emoji reply` | Press and hold a comment to reply with an emoji. Turn it on or off in Settings → bin0culars mods. |
| `Content-type filter` | Show only videos, images, text or link posts on Home and Popular. |
| `Copy text` | Adds an option to make post and comment text selectable and copyable. This patch works with Reddit 2026.24.0 and newer. |
| `Create button in communities` | Adds a Create post button to the top bar of each community. Turn it on in Settings → bin0culars mods. |
| `Custom font` | Adds an option to replace Reddit Sans / Roboto with a custom TTF or OTF font file at runtime. |
| `Customize navigation bar` | Restyles the bottom navigation bar (the side rail on tablets): floating glass, solid or ready-made templates, plus a search button and Home tabs in the top bar. Turn it on in Settings → bin0culars mods → Navigation bar. |
| `Customize post layout` | Adds options to show or hide the view count of posts, to move the vote and comment buttons of posts to the right side, and to swap the vote and comment buttons. Moving and swapping the buttons works with Reddit 2026.39.0 and newer. |
| `Disable Click Tracking` | Forces the outbound click-tracking account preference off at the Account deserialization choke point (local; server-side click analytics may still be recorded). Enabled by default. |
| `Disable Reddit video autoplay` | Forces Reddit's video autoplay preference to 'Never' so videos only play after a tap. Scoped to Reddit; included by default. |
| `Disable bottom bar auto-hide` | Adds an option to keep the bottom navigation bar visible while scrolling. |
| `Disable home feed auto-refresh` | Adds an option to stop the home feed from reloading and jumping to the top when you return to the app. |
| `Disable home feed swipe` | Disables the horizontal page swipe gesture used to switch feeds. |
| `Disable home screen redirect` | Disables the automatic redirect to the home screen after being away from the app or returning from the background. |
| `Disable modern home` | Adds an option to disable the modern home UI. This patch works with Reddit 2026.24.0 and earlier, and 2026.40.0 and later. |
| `Disable post detail swipe` | Adds an option to stop swiping sideways in a post from opening the next or previous post. |
| `Disable refresh on back to exit` | Adds an option to exit the app with back on the home feed without first scrolling to the top and reloading. This patch works with Reddit 2026.24.0 and newer. |
| `Disable screenshot popup` | Adds an option to disable the popup that appears when taking a screenshot. |
| `Disable trackers` | Stops the AppsFlyer attribution SDK and turns off Firebase Crashlytics, Analytics and Sessions data collection. |
| `Double-tap to upvote` | Double-tap a post in the feed to upvote it and show an upvote animation. |
| `Download Reddit gallery originals` | Adds an in-app Download Originals button and share target. Fetches gallery metadata from Arctic Shift (fallback to Reddit) and saves original-quality images or a ZIP. |
| `Download all from gallery` | Adds an option to download every item of a gallery post with the Download button of the share sheet. This patch works with Reddit 2026.44.0 and newer. |
| `Download location` | Adds options to choose the folder and file name of downloaded images and videos, which can use the subreddit, author and account, and can be set per account. |
| `Download media` | Adds a native-styled download pill between Repost and Share in the feed action bar, and overrides native media download. |
| `Employee Debug Flags` | Spoofs is_employee locally at the Account JSON adapter, exposing Reddit's internal employee/debug UI menus (mostly non-functional without the employee backend, and a few may misbehave — enable for exploration only). Off by default. |
| `Enable debugging` | Adds options for exporting Morphe logs and for blocking or forcing Reddit experiments. |
| `Feed auto-scroll` | Adds an option to slowly scroll the feed on screen automatically. |
| `Feed media max height` | Adds an option to change the maximum height of images, videos and galleries in the feed. |
| `Finer text size` | Gives Reddit's Increase text size slider finer steps: 85% to 150% in 5% steps, then 180% and 200%. Adds a Text size row to Settings → bin0culars mods → Appearance. |
| `Fix search media taps` | Opens the tapped post from a search's Media tab. Reddit opens the post next to it after an account is blocked, or when the viewer leaves out a hidden, removed, or promoted post listed before it. Select it together with Hide keyword content. |
| `Flair filters` | Adds an option to hide feed posts with a flair of a community. |
| `Force system font` | Adds an option that renders Reddit with the device system font instead of Reddit Sans / Roboto. |
| `Full width feed media` | Adds an option to show images and videos edge to edge in the feed and post details, without side padding and rounded corners. |
| `Full-screen reply` | Adds an option to write replies in the older full-screen editor, which shows the comment you are replying to. This patch works with Reddit 2026.24.0 and newer. |
| `Hide Answers preview` | Adds an option to hide the Reddit Answers preview at the top of search results. |
| `Hide Ask button` | Adds an option to hide Ask button in the search bar. |
| `Hide People also search for section` | Adds an option to hide the 'People also search for' section from search results. |
| `Hide Reddit search` | Permanently hides the Reddit search in the contextual menu. This patch does not work with root mounting |
| `Hide Related Posts section` | Adds an option to hide the 'Related Posts' section below the comments of a post. |
| `Hide Trending shelves` | Adds an option to hide the Trending shelves from feed and search suggestions. |
| `Hide Videos for you shelf` | Adds an option to hide the 'Videos for you' shelf in the home feed. This patch works with Reddit 2026.40.0 and newer. |
| `Hide ads` | Adds options to hide ads. |
| `Hide comment awards` | Hides awards on comments. Post awards are controlled by Hide post buttons. |
| `Hide comment flairs and badges` | Adds options to hide user flairs and community badges next to the authors of comments. |
| `Hide comment scores` | Hides comment scores. Post score visibility is controlled by Hide post buttons. |
| `Hide communities shelf` | Adds an option to hide the related or suggested communities shelf in subreddits. |
| `Hide community highlights` | Adds an option to hide the Community highlights section at the top of subreddits. |
| `Hide community menu badge` | Adds an option to hide the red dot on the community menu button. |
| `Hide crossposts` | Hides crossposts in feeds and listings, keeping ordinary posts and comments. Client-side only; included by default. |
| `Hide home tabs` | Adds options to hide the For You, Following and Popular tabs of the home feed. This patch works with Reddit 2026.40.0 and later. |
| `Hide interactive posts` | Adds an option to hide game and other interactive app posts from the home feed and other recommended feeds. |
| `Hide keyword content` | Hides posts and comments by keyword, community, author, flair, type, score, and number of comments, and can hide the Inbox tab, sidebar rows, and the sidebar button's badge. Select it together with Morphe Patches' Reddit patches, whose settings screen (Settings > Morphe) gets the Keyword filter sections. |
| `Hide live streams` | Hides live streams and broadcasts in feeds and listings. Client-side only; included by default. |
| `Hide media viewer components` | Adds options to hide the "See the conversation" button and the title, buttons and video controls of the media viewer. Hiding the title, buttons and video controls requires Reddit 2026.38.0 or newer. |
| `Hide mod queue's auto-enforce banner` | Hide the auto-enforce promotion banner in the mod queue. |
| `Hide navigation buttons` | Adds options to hide buttons in the navigation bar. |
| `Hide post buttons` | Adds options to hide the buttons of posts in the feeds, the post detail screen and the media viewer, such as the Join, vote, comment, award, repost and share buttons. Hiding the buttons below posts works with Reddit 2026.24.0 and newer. |
| `Hide post view counts` | Removes the "views" indicator from the post metadata. |
| `Hide read posts` | Hides posts Reddit has marked as read/visited in feeds and listings. Client-side only; included by default. |
| `Hide sidebar components` | Adds options to hide the sidebar components. |
| `Hide suspension banner` | Adds an option to hide the banner Reddit shows while your account is suspended or permanently banned. Turn it on in Settings → bin0culars mods. |
| `High quality avatars` | Adds an option to show user avatars in full resolution instead of the low resolution version. |
| `High-contrast navigation buttons` | Shows the unselected buttons of the navigation bar and the top tabs in black or white instead of grey. Turn it on in Settings → bin0culars mods. |
| `Home feed tabs` | Adds options to show the For You, Following and Popular tabs on the home feed, and to switch them by swiping or only by tapping. This patch works with Reddit 2026.43.0 and newer. |
| `Keep feed position` | Adds an option to keep the feed at the same position after closing a post, image or video, instead of moving the opened post to the top of the screen. |
| `Keep media viewer in subreddit` | Adds an option to show only posts from the same subreddit when swiping through the full screen media viewer. |
| `Keyword filters` | Adds an option to hide feed posts with a title or text that matches a regular expression. |
| `Local content gates` | Locally bypasses NSFW, spoiler and quarantine gates and over-18 flags. Server-side filtering still applies. Opt-in: changes local mature-content policy. |
| `Make system navigation bar transparent` | Sets the system navigation bar to fully transparent. |
| `Media viewer black background` | Adds an option to use a black background behind images and videos in the media viewer, instead of the theme background color. |
| `Media viewer fade` | Adds an option to lower or remove the dark fade behind the caption when viewing images and videos. |
| `Navigation bar editor` | Adds an editor to reorder, remove and add back navigation bar buttons, and an option to move You to the Home top bar. Turn it on in Settings → bin0culars mods. |
| `Open links directly` | Adds an option to skip over redirection URLs in external links. |
| `Open links externally` | Adds an option to always open links in your browser instead of with the in-app-browser. |
| `Open system share sheet` | Adds an option to always open the system share sheet instead of the in-app share sheet. This patch works with Reddit 2026.24.0 and newer. |
| `Post side panel` | Adds an option to open posts in a panel next to the feed on wide tablet screens. |
| `Private browsing mode` | Adds an option to choose whether private browsing uses Anonymous Browsing or Incognito. This patch works with Reddit 2026.43.0 to 2026.47.0 and is opt-in; Anonymous Browsing was removed in 2026.48.0. |
| `Proxy` | Routes all of the app's traffic through your HTTP, HTTPS or SOCKS5 proxy, with optional username and password. Set it up in the app: long-press the app icon → Proxy settings (the login is entered there, never baked into the APK). Nothing goes direct, even if the proxy is down, unless you turn on "Run without proxy" there. |
| `Native post-menu originals` | Use Reddit's actual post overflow-menu event to identify the current post, show a contextual Save Originals action, and let the existing downloader save the original images or ZIP without a share link. |
| `Reddit: Diagnostic crash log` | DIAGNOSTIC ONLY - writes the full stack trace to Downloads/reddit-crash-*.txt when the app crashes, for remote diagnosis. Included by default; keeps crash details locally to produce a crash log. Installs on the first account sync after launch; crashes before that are not captured. Chain-forwards to the original crash handler. |
| `Redgifs audio` | Adds an option to play the original Redgifs video, which has audio, instead of Reddit's silent copy. |
| `Remember collapsed comments` | Adds an option to keep comments you collapsed collapsed when reopening a post. |
| `Remove subreddit dialog` | Adds options to remove the NSFW community warning and notifications suggestion dialogs by dismissing them automatically. |
| `Repost button downloads` | Adds an option to turn the Repost button under posts into a one-tap Download button. Turn it on in Settings → bin0culars mods. |
| `Sanitize sharing links` | Adds an option to sanitize sharing links by removing tracking query parameters. |
| `Say subreddits` | Renames communities to subreddits throughout Reddit's own text, in English and Spanish, and in the keyword filter's settings. |
| `Search hidden profiles` | Adds an option to make the profile search find the posts of profiles that hide their posts or comments. |
| `See-through status bar` | Adds an option to let the home feed scroll up under the status bar and fade into it. This patch works with Reddit 2026.43.0 and newer. |
| `Settings in sidebar` | Adds an option to show the Morphe settings at the top of the sidebar. |
| `Share post content` | Adds an option to share the image, video or text of a post instead of its link when using app shortcuts or "Share via…" in the share sheet. |
| `Show deleted posts and comments` | Shows the original text of posts and comments deleted or removed on Reddit, restored at render time from the free Arctic Shift archive (no API key; falls back to PullPush). Only the ids of deleted rows in the listings you open are sent, and restored text is prefixed with [archived]. Coverage depends on the archive; needs network. Included by default. |
| `Show flairs in home feed` | Adds an option to show post flair badges in the home feed. This patch works with Reddit 2026.24.0 and newer. |
| `Skip mature post dialog` | Adds an option to open 18+ posts without the "Mature post" confirmation when Mature content is on in your Reddit settings. Turn it on in Settings → bin0culars mods. |
| `Spoof signature` | Spoofs the signature of the app to fix notification issues. |
| `Start as guest` | Skips the forced startup login screen using Reddit's native guest browsing mode. |
| `Swipe actions` | Adds swipe actions to comments and posts: swipe left or right to vote, save, reply, hide, share, collapse and more. Each direction has a first and a second action, picked by how far it is swiped. Posts swipe in feeds, subreddits, profiles, saved posts and history. Settings: Reddit settings, General, Swipe actions. |
| `Swipe up for comments` | Adds an option to open the comments by swiping up in the media viewer, and to swipe sideways for the next post. This patch works with Reddit 2026.24.0 and newer. |
| `Tablet grid feed` | Adds an option to show feeds as a grid with 2 or 3 columns on tablets. |
| `Unlock Account Entitlements` | Locally flips account-gating flags at the Account JSON adapter: can_create_subreddit, can_edit_name, password_set (kills the SSO 'set password' nag) and has_verified_email. Included by default; server entitlements still rule API actions. |
| `Unlock Premium` | Flips the local isGold/has_gold_subscription account flags at the JSON adapter to enable Reddit Premium UI (custom icons, premium screens). Server-side perks cannot be unlocked. |
| `User insights` | Shows each user's top 3 subreddits next to their name and unhides hidden profiles. |
| `User insights pills in comments` | Draws the top subreddits inside the comment header, right after the name. |
| `User insights settings entry` | Adds User Insights to Reddit's settings, above the Morphe entry. Reddit 2026.30.0 or newer. |
| `Video playback speed` | Adds an option to show Reddit's playback speed controls in the full-screen video player. This patch works with Reddit 2026.40.0 and newer. |
| `Wallpaper colors` | Recolors Reddit's blue accents and grey surfaces to match your wallpaper (Android 12+). Turn it on in Settings → bin0culars mods. |
