# Reddit 2650001 compatibility ports

The APK supplied by the owner (`com.reddit.frontpage` 2026.50.0, version code 2650001, arm64-v8a) is the pinned input. The coverage ledger pins every source commit.
These changes support integration and strict matching; device checks and post-login limitations are reported separately.

- Preserve the original name, icon, logos, package and version code. Remove the automatic maximum-version-code dependency (`disablePlayStoreUpdatesPatch`), `App icon`, `Custom branding name for Reddit`, and logo recolouring.
- Upgrade official Reddit patches and shared/assistant extensions to `MorpheApp/morphe-patches` `dev` (`v2.6.0-dev.10`, Patcher 2.9.0, Patches Library 2.4.1). Remove superseded `bin0culars` duplicates whose features were upstreamed into official `dev`.
- Give extension payloads unique asset names and keep classes called by injected bytecode or reflection. Declare `minSdk = 29` consistently on every `2026.50.0` `AppTarget`.
- Resolve `Compact feed density` (`nullfieldloop/redditpatch`) semantically by `"listingViewMode.globalDefault"` rather than hardcoded obfuscated class names, trimming the extension to `FeedViewModeHelper.java`. Exclude the three `2649050`-only obfuscated `nullfieldloop` patches and four fail-soft `bryceaspringfield` patches that hook zero methods on `2650001`.
- Resolve RedSave's action-bar model and Repost string resources by name instead of older numeric IDs.
- Match the primary overflow event by its stable first five parameters, allowing the added boolean without pinning an obfuscated class name.
- Match the TreeData constructor by List/Map/Map parameter and field-write structure.
- Hook both independent comment-author layouts, requiring the same native Text target ABI for the shared bridge.
- Anonymous Browsing was removed in 2026.48.0+. The older mod-queue auto-enforce banner anchor is absent in 2648001/2650001. Both patches retain older targets and are excluded from the 2026.50.0 verification selection.
- **Swipe actions (`2650001` port):**
  - `PostSwipePatch`: resolve `localToWindow` through `boundsInWindow` when the card callback does not invoke `localToWindow` directly, and resolve `isAttached` via `LayoutCoordinates` call sites when `LayoutCoordinates` declares multiple `()Z` methods.
  - `OwnSwipeAreas`: pass `p0` directly in `invoke-static` when `p0 <= 15` (as in `VideoCarouselSection`, where all 16 registers are live at default modifier load) instead of failing register allocation.
  - `CommentSwipeActionsPatch`: Reddit 2026.50.0 removed `UserCommentElement$commentGestureHandling$1$3` and passes an R8-merged `PointerInputEventHandler` to `detectTapGestures` with `NoPressGesture`. Track comment handlers semantically at `comment_layout`'s `pointerInput` call, hook the resolved handler's `invoke` to map `PointerInputScope -> Row`, and record finger-down coordinates semantically at `TapGestureDetectorKt` `processTapGesture`'s first-down `consume()` call.
  - Conversation-card hooks preserve the original register window and use three additional consecutive registers when a short invoke cannot address the arguments. Toolbar listeners are queued from entry while their parameters retain their original types.
