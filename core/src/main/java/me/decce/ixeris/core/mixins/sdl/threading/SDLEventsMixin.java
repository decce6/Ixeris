package me.decce.ixeris.core.mixins.sdl.threading;

import me.decce.ixeris.core.Ixeris;
import me.decce.ixeris.core.sdl.SdlEventHandler;
import me.decce.ixeris.core.threading.MainThreadDispatcher;
import org.lwjgl.PointerBuffer;
import org.lwjgl.sdl.*;
import java.nio.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = SDLEvents.class, remap = false)
public final class SDLEventsMixin {
    @Inject(method = "SDL_FlushEvent", at = @At("HEAD"), cancellable = true)
    private static void ixeris$SDL_FlushEvent(int type, CallbackInfo ci) {
        if (Ixeris.isOnMainThread()) {
            if (Ixeris.getEventHandler() instanceof SdlEventHandler sdlEventHandler) {
                sdlEventHandler.flushEvents(type, type);
            }
        }
        else {
            ci.cancel(); MainThreadDispatcher.runNow(() -> SDLEvents.SDL_FlushEvent(type));
        }
    }

    @Inject(method = "SDL_FlushEvents", at = @At("HEAD"), cancellable = true)
    private static void ixeris$SDL_FlushEvents(int minType, int maxType, CallbackInfo ci) {
        if (Ixeris.isOnMainThread()) {
            if (Ixeris.getEventHandler() instanceof SdlEventHandler sdlEventHandler) {
                sdlEventHandler.flushEvents(minType, maxType);
            }
        }
        else {
            ci.cancel(); MainThreadDispatcher.runNow(() -> SDLEvents.SDL_FlushEvents(minType, maxType));
        }
    }

    @Inject(method = "SDL_PumpEvents", at = @At("HEAD"), cancellable = true)
    private static void ixeris$SDL_PumpEvents(CallbackInfo ci) {
        if (!Ixeris.isOnMainThread()) {
            ci.cancel(); MainThreadDispatcher.run(() -> SDLEvents.SDL_PumpEvents());
        }
    }

    @Inject(method = "nSDL_WaitEvent", at = @At("HEAD"), cancellable = true)
    private static void ixeris$nSDL_WaitEvent(long event, CallbackInfoReturnable<Boolean> cir) {
        if (!Ixeris.isOnMainThread()) {
            cir.setReturnValue(MainThreadDispatcher.query(() -> SDLEvents.nSDL_WaitEvent(event)));
        }
    }
    
    @Inject(method = "nSDL_WaitEventTimeout", at = @At("HEAD"), cancellable = true)
    private static void ixeris$nSDL_WaitEventTimeout(long event, int timeoutMS, CallbackInfoReturnable<Boolean> cir) {
        if (!Ixeris.isOnMainThread()) {
            cir.setReturnValue(MainThreadDispatcher.query(() -> SDLEvents.nSDL_WaitEventTimeout(event, timeoutMS)));
        }
    }
}
