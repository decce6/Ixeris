package me.decce.ixeris.core.sdl;

import me.decce.ixeris.core.EventHandler;
import me.decce.ixeris.core.Ixeris;
import me.decce.ixeris.core.sdl.state_caching.SdlStateCache;
import me.decce.ixeris.core.threading.MainThreadDispatcher;
import me.decce.ixeris.core.util.MemoryHelper;
import org.lwjgl.sdl.SDLKeyboard;
import org.lwjgl.system.MemoryUtil;

public class SdlEventHandler implements EventHandler {
    private final SdlEventQueue queue = new SdlEventQueue();
    private volatile boolean requestedSetTextInputArea;
    private volatile long textInputArea;
    private volatile int textInputCursor;

    @Override
    public boolean canPollEvents() {
        return Ixeris.sdlInitialized;
    }

    @Override
    public void pollEvents() {
        if (Ixeris.sdlInitialized) {
            while (queue.pollEvent());
            queue.flush();
        }
    }

    @Override
    public void afterMainThreadTask() {
        if (Ixeris.sdlInitialized) {
            SdlStateCache.refreshWindowFlags();
        }
    }

    public void requestSetTextInputArea(long window, long rect, int cursor) {
        if (window != Ixeris.accessor.getMinecraftWindow()) {
            MainThreadDispatcher.query(() -> SDLKeyboard.nSDL_SetTextInputArea(window, rect, cursor));
            return;
        }
        if (this.textInputArea != 0L) {
            MemoryHelper.free(this.textInputArea);
        }
        this.textInputArea = SdlMemoryHelper.copySDL_Rect(rect);
        this.textInputCursor = cursor;
        this.requestedSetTextInputArea = true;
    }

    public void updateTextInputArea() {
        MainThreadDispatcher.run(() -> {
            if (!requestedSetTextInputArea) {
                return;
            }
            requestedSetTextInputArea = false;
            var area = textInputArea;
            textInputArea = 0L;
            SDLKeyboard.nSDL_SetTextInputArea(Ixeris.accessor.getMinecraftWindow(), area, textInputCursor);
            MemoryHelper.free(area);
        });
    }

    public boolean readEvents(long event) {
        return queue.readEvent(event);
    }

    public void flushEvents(int minType, int maxType) {
        queue.flushEvents(minType, maxType);
    }
}
