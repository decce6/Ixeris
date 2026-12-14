## 4.7.1

- Fixed the issue where the camera moves with mouse in pause menu in Flashback and Axiom GUIs

## 4.7.0

- Added 26.4 support
- Fixed macOS crash on 26.x
- Fixed occasional native crash due to access violation error

## 4.6.11

- Fixed drag & drop functionality on SDL

## 4.6.10

- Fixed shadowing bundled libraries. This is a regression in 4.6.9 that caused launch failures.

## 4.6.9

- Improved performance on SDL by serving `SDL_GetWindowFlags` from a cache instead of blocking the render thread on the main thread every frame
- Fixed memory leak on SDL when polling events
- Fixed occasional duplicate event handler creation
- Fixed retrieving last SDL error
- Fixed OpenGL not working on 26.3-neoforge with early window enabled
- Bumped ClassTransform, Reflect, and night-config to latest versions

## 4.6.8

- Fixed game crash on 26.3 NeoForge
- Improved blocking behavior when setting window progress on SDL

## 4.6.7

Fixed the issue where `IxerisApi#runLaterOnRenderThread` was not working.

## 4.6.6

- Updated to 26.3
- Added `allowBusyWaitInFramerateLimiter` config option (<=1.21.11)
- Fixed keyboard behavior with BlazeSDL

## 4.6.5

This is a hotfix for several important regressions introduced in 4.6.4

- Fixed the issue where the cursor cannot be reset to the default arrow shape
- Fixed crash on Forge when changing cursor
- Slightly improved cursor cache performance

## 4.6.4

- Refactored cursor cache for better performance and compatibility
  - Specifically, this fixes cursor animation from the Cursors Extended mod

## 4.6.3

- Several SDL fixes/improvements:
  - Fixed mouse capture
  - Fixed vsync not working
  - Fixed native crash when closing the window
  - Fixed crash with BlazeSDL mod
  - Improved performance when using BlazeSDL
- Added `iconFile` and `bannerFile` properties for the new NeoForge mod list screen
  
## 4.6.2

- Fixed various mixin target not found warnings
- Fixed crash on macOS due to flexible threading optimization
- Fixed crash on Java 8 on 1.16.5
- Updated bundled MixinExtras on Forge
- Various SDL3 improvements:
  - The API in use (GLFW / SDL3) is now determined at runtime
  - Implemented more SDL3 state cache
  - Added `SDL_PeepEvents` support

## 4.6.1

This is a hotfix for crash during mixin apply on Farbic. This release is Fabric-only because other platforms were unaffected.

## 4.6.0

- Added initial SDL3 support and ported to 26.3-snapshot-5
  - Buffered raw input does not currently work on SDL3
- Fixed an occasional crash at startup caused by setting cursor position
- Fixed the issue where the game cannot reach the FPS target when used alongside FPS Reducer

## 4.5.2

Fixed game freeze after tabbing out.

## 4.5.1

- Fixed the issue where delayed main thread tasks are not executed until main thread initialization
  - Specifically, this fixes the issue where buttons are unresponsive on the NeoForge error screen

## 4.5.0

- Added 26.2 support
- Significantly improved buffered raw keyboard input
- Fixed a native crash on exit on certain AMD drivers

## 4.4.5

Hotfix for a class transformation error. This only affects Forge.

## 4.4.4

- Fixed camera position snapping on GUI close
- Fixed missing window cache cleanup when destroying window from the main thread
- Cache boolean calculations and avoid unboxing in some hot code path

## 4.4.3

This is a quick hotfix for a startup crash on NeoForge introduced in 4.4.2. This release is NeoForge-specific because builds for other loaders were unaffected.

## 4.4.2

- Fixed ItemSwapper compatibility
- Fixed GLFW module discovery on specific Forge versions

## 4.4.1

This version fixes an IME-related crash on Wayland.

## 4.4.0

- The main sources jar is now published
- Reduced bootstrap logging level to debug on NeoForge and Forge
- Improved cursor handling when opening/closing screens
- Fixed callback usage when invoking delayed GLFW functions
- LWJGL FFM backend: handle uncaught upcall exceptions

## 4.3.0

- API: Added `queryAsync`, `runAsyncOnMainThread`
  - These methods allow more efficiently executing methods on the main thread by avoiding blocking the caller thread
- A separate API jar, and a sources jar, are now published alongside the main file
  - The API is now 0-BSD licensed to make usage easier and more convenient; the license for the mod itself remains unchanged.

## 4.2.0

- Improved compatibility with external programs
  - Fixed mouse button state (compatibility with specific IMEs)
  - Fixed SpecialK compatibility
- Slight overall performance improvement
- Fixed error callback execution
  - This fixes the issue where, on the event of window creation failure, the vanilla help message box was not displayed
- Added `messageOptimizationStrategy` option
- Added `logPollingCalls` debug option

## 4.1.10

This is a hotfix for mixin failure on older versions.

## 4.1.9

- Fixed crash on 26.2 snapshots
- Fixed `StackOverflowError` with some external programs
- Fixed camera flicks when quickly opening/closing GUIs
- Prevent game crash on `GetRawInputBuffer` failure

## 4.1.8

Fixed IME candidate window not moving to caret position on 26.1+.

## 4.1.7

This is a hotfix release, fixing a couple of bugs.

- [1.21.1 NeoForge] Fixed `java.nio.file.ProviderNotFoundException: Provider "jar" not found` errors caused by the mod
- Improved main thread loop, fixing the issue where the game may hang forever when the render thread is exited abnormally
- Fixed occasional freeze when pasting text on Wayland
- Fixed the issue where error messages are not suppressed (as in vanilla) when attempting to paste non-text item from clipboard

## 4.1.6

- Added a check in `glfwGetWindowMonitor`, which prints the actual stacktrace when a null window is used, to prevent false blames of Ixeris causing crashes
- Reworked raw mouse button input to be more reliable
  - The `releaseOnLosingFocus` option, added in 4.1.4, has been removed - behavior now matches vanilla fully
- Fixed window not getting focus when clicked (when "pause on losing focus" is disabled)
- Added 26.1 support

## 4.1.5

Hotfix for in-game crash on 1.18.2- when using buffered raw input.

## 4.1.4

- Fixed crash on older versions of LWJGL (caused by `Platform.getArchitecture()` not existing)
- Fixed crash with some mods when pressing mouse buttons (replay render thread queue at the correct place)
- Buffered raw input can now be enabled for the keyboard independently of the mouse
- Optimized native memory allocation
- Added an option for buffered raw input, which allows releasing mouse buttons when the game window loses focus, to match vanilla behavior
- Fixed the issue where the camera may jump around when quickly opening/closing GUI screens

## 4.1.3

- Fixed unable to move under some setups
- Fixed buffered raw keyboard input option (was not able to input text)

## 4.1.2

- Fixed random window flickering & focus loss with buffered raw input
- Added support for swap buttons Windows setting
- The in-game raw mouse input option is now respected

## 4.1.1

- Improved input latency
- Fixed various issues with buffered raw input
- Added 26.1-pre-1 support

## 4.1.0

- Added support for IME related GLFW APIs
- Improved Buffered Raw Input optimization, which uses a faster API for reading input and reduces CPU usage:
  - Now **enabled by default** for the mouse!
    - The config key has been changed. This is intentional to make sure the feature is automatically enabled when the mod is upgrade.
  - Added buffered raw input for the keyboard (currently disabled by default)

## 4.0.2

- Fixed a crash on certain Intel GPUs when tabbing out
- Fixed several bugs with buffered raw input:
  - The cursor was able to exceed the window boundaries
  - Input events were occasionally lost

## 4.0.1

- Fixed the issue where mouse cannot be used in GUIs with buffered raw input enabled
- Fixed buffered raw input unfunctional on Forge
- Improved platform detection

## 4.0.0

This is a major update to Ixeris, implementing **buffered raw input** for massive event polling performance improvement on Windows.

- Makes use of `GetRawInputBuffer` to process input in *batches*
- Mouse processing is performed in Java code, massively reducing the number of JNI upcalls

This option is currently disabled by default, but it is very likely to become enabled by default after more thorough testing.

Happy Lunar New Year! 🎉

## 3.8.8

- Fixed a regression introduced in 3.8.7, where Java 17 was not considered a supported Java version and the mod was disabled on that version
- Fixed a NPE in NeoForge early loading screen
- Fixed compatibility with Controllable mod (unable to drag mouse in screens)

## 3.8.7

- Improved FPS stability when using FPS limiter
- Fixed fullscreen crash on macOS
- Fixed deadlock due to context locking on macOS
- Fixed crash with some EA builds of Java
- Fixed freezing on startup in large modpacks
- Fixed a crash in GLFW window state cache
- Detach context before destroying window to prevent native crashes

## 3.8.6

- [1.16.5] Fixed crash on Java 8
- Fixed event polling in Forge & NeoForge early loading screens

## 3.8.5

- Fixed 1.19.2 crash at startup
- Fixed thread checking in API when mod is disabled

## 3.8.4

This version fixes two crashes caused by key name cache and standard cursor cache.

## 3.8.3

- Fixed framebuffer size on Windows
- Improved the startup process to prevent false blames by crash analysis tools

## 3.8.2

- Improved cursor grabbing & releasing performance (opening / closing GUI screens)
- Fixed compatibility with Night Config Fixes mod

## 3.8.1

- Improved bootstrap speed on Forge & NeoForge
- Improved flexible threading
- Fixed Intel GPU driver crash when tabbing out the game
- Fixed the issue where the game might not stop if crashed very early
- Fixed context locking on macOS
- Deferred event polling until window creation to fix framebuffer size on macOS when not using Retina (workaround for a [GLFW bug](https://github.com/glfw/glfw/issues/1968))

## 3.8.0

- Added flexible threading option
  - Improves performance without breaking the requirements for thread safety of the underlying operating system.
  - Enabled by default, but can be disabled in config if you wish.
- Backported to 1.19.2, 1.18.2 and 1.16.5
  - Note: although Minecraft only requires Java 8 on 1.16.5, Ixeris needs at least Java 17 to work. It will be automatically disabled if run on an older Java.
- Added fix for occasional crash when resizing window on macOS
- Fixed framebuffer size on macOS

## 3.7.0

- Updated Reflect to fix some antivirus false-positives on Forge ([explanation](https://github.com/decce6/Ixeris/issues/49#issuecomment-3580740300) here)
- Improved frame stability when using the FPS limiter
- Migrated the configuration format to TOML and added comments to explain what each option does
- Removed the obsolete `greedyEventPolling` option: it is now always on
- Fixed an issue with cursor position when `aggressiveCaching` is enabled
- Improved compatibility with mods that rely on the grabbed state of MouseHandler

## 3.6.3

- Fixed the issue where the mod cannot be disabled properly on NeoForge, which caused mouse to be unusable
- Fixed a crash in newer versions of Forge

## 3.6.2

- Added support for 1.21.10 NeoForge (make sure to use the latest version of NeoForge!)
- Added experimental cursor position cache to improve performance when using certain mods (enabled via the `aggressiveCaching` config option)
- Improved compatibility with mods that use ImGui

Note: due to a GLFW bug, the mod will now disable itself by default when running on macOS. For more information, see https://github.com/decce6/Ixeris/issues/40.

## 3.6.1

- Fixed a regression in 3.6.0 that caused various crashes on startup
- Fixed incorrect version requirements in mod metadata
- Fixed framebuffer size on macOS when not using Retina framebuffer

## 3.6.0

- Forge support!
- Added 1.21.10 support
- Added option for verbose logging about cache issues (debug only)

Note: NeoForge is not yet supported on 1.21.9 and 1.21.10

## 3.5.3

- Added 1.21.9 Fabric support (NeoForge is not yet supported)
- [NeoForge] Fixed crash when used on dedicated server

## 3.5.2

Hotfix for game freezing on launch.

## 3.5.1

- [NeoForge] Fixed compatibility with other mods that implement ITransformationService

Fabric builds are not provided for this version because the changes in this version are exclusive to NeoForge.

## 3.5.0

NeoForge support!

This is an early preview version and is not considered stable. Bug reports welcome!

Fabric builds are not provided for this version because not much has changed compared with 3.4.2.

## 3.4.2

- Fixed window minimized state (crash when tabbing out on Intel GPUs)
- Optimized cursor functions by allowing them to be delayed
- Fixed compatibility with [FPS to the trash](https://modrinth.com/mod/fps-to-the-trash) mod

## 3.4.1

- Fixed callback breakage in certain scenarios
- Slightly improved performance when setting callbacks
- Fixed glfwSetCursor
- Implemented window hovered state cache

## 3.4.0

This version resolved rare crashes, improved stability and also performance.

- Many awesome thread safety and scheduling strategy improvements, courtesy of [@LitnhJacuzzi](https://github.com/LitnhJacuzzi). These changes bring improved stability and a decent FPS boost.
- Added 1.19.4 support (courtesy of [LitnhJacuzzi](https://github.com/LitnhJacuzzi))
- Refactored the callback threading system to be simpler yet more reliable
- Fixed slow memory leak when setting callbacks

## 3.3.1

Small hotfix release to fix regressions in 3.3.0 and Java 17 compatibility.

- Fixed freezes introduced in 3.3.0
- Fixed Java 17 compatibility (Thanks @LitnhJacuzzi!)

## 3.3.0

This version consists of some internal refactors that aim to significantly enhance mod compatibility. 

- Implemented a new system for ensuring the thread safety of GLFW callbacks. Compared with the old system that wraps and schedules every callback, this is compatible with more mods
- Refactored the cache system to be more reliable
- Fixed segmentation fault caused by standard cursor cache
- Fixed monitor cache
- Added cache for window content scale, window size, framebuffer size, and window focused & iconified state to improve performance
- Slightly optimized memory usage

## 3.2.2

- Improved input latency when using the enhanced FPS limiter
- [1.20.4] Fixed usage of methods that do not exist in this version
- Added 1.21.8 support

## 3.2.1

This is a bugfix release that fixes known issues in 3.2.0.

- Fully fixed the camera flickering issue when closing screens
- Fixed drag & drop function not working
- Fixed the issue where the window occasionally doesn't close when exiting the game.

## 3.2.0

- Massively improved performance of blocking GLFW calls
- Added an API for ensuring thread safety when using native functions
- Re-added support for some popular versions. The currently supported versions are: `1.20.1~1.20.6`, `1.21.1`, and `1.21.4~1.21.7`.
- Fixed compatibility with Frostbyte's Improved Inventory mod
- Added standard cursor cache to improve performance

## 3.1.2

- Fixed macOS crash (hopefully; tester wanted)
- Added an optimization for the FPS limiter. The enhanced FPS limiter provides more stable FPS and ensures thread safety.
- Improved input latency
- More GLFW threading fixes

## 3.1.1

- Improved mod compatibility
- Added mouse button cache and monitor cache to improve performance
- Fixed glfwGetKey cache (was causing Shift+clicking to be unable to move items in inventories)

## 3.1.0

- Implemented GLFW state caching. This allowed Ixeris to achieve full thread safety while maintaining great performance.
- Fixed handling for null callbacks
- Added missing threading check for monitor callbacks
- (1.20.1) Fixed Minecraft#gameThread field not set

## 3.0.0

- Fixed compatibility with ModernUI mod
- Fixed GLFWErrorCallback description
- Migrated development toolchain to stonecutter on modstitch. While no difference is instantly visible by the user, this makes the development process more streamlined and helps reduce the number of issues caused by dealing with different Minecraft versions
- Dropped support for Minecraft versions that are considered obsolete. The currently supported versions are: `1.20.1`, `1.21.1`, `1.21.5`, `1.21.6`, `1.21.7`

## 2.0.3

- Correctly fixed camera flickering when closing menus

## 2.0.2

- Fixed crash when setting window icon
- Fixed camera flickering when closing menus in some cases
- 1.21.6 is now supported

## 2.0.1

- Massively improved the background CPU usage of the event polling thread

## 2.0.0

Initial release for 1.21.5+