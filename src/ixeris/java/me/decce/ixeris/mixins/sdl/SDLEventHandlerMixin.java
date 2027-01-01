package me.decce.ixeris.mixins.sdl;

//? if >=26.3 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.platform.SDLEventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.KeyEvent;
import org.lwjgl.sdl.SDL_Event;
import org.lwjgl.sdl.SDL_MouseMotionEvent;
//? if >=26.4 {
/^import org.lwjgl.sdl.SDL_MouseWheelEvent;
^///?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = SDLEventHandler.class, remap = false)
public abstract class SDLEventHandlerMixin {
    @Shadow
    private static long getWindowHandle(SDL_Event event) {
        throw new AssertionError();
    }

    @WrapOperation(method = "handleMouseMotionEvent", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;execute(Ljava/lang/Runnable;)V"))
    private void ixeris$copyMouseMotionEvent(Minecraft minecraft, Runnable runnable, Operation<Void> original, @Local SDL_MouseMotionEvent motion, @Local long handle) {
        double x = motion.x();
        double y = motion.y();
        double xrel = motion.xrel();
        double yrel = motion.yrel();
        original.call(minecraft, (Runnable) () -> minecraft.mouseHandler.onMove(handle, x, y, xrel, yrel));
    }

    //? if >=26.4 {
    /^@WrapOperation(method = "handleMouseWheelEvent", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;execute(Ljava/lang/Runnable;)V"))
    private void ixeris$copyMouseWheelEvent(Minecraft minecraft, Runnable runnable, Operation<Void> original, @Local SDL_MouseWheelEvent wheel, @Local long handle) {
        double x = wheel.x();
        double y = wheel.y();
        original.call(minecraft, (Runnable) () -> minecraft.mouseHandler.onScroll(handle, x, y));
    }
    ^///?}

    @WrapOperation(method = "handleKeyEvent", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;execute(Ljava/lang/Runnable;)V"))
    private void ixeris$copyKeyEvent(
            Minecraft minecraft,
            Runnable runnable,
            Operation<Void> original,
            @Local(argsOnly = true) SDL_Event event,
            //? if >=26.4 {
            /^@Local Integer action,
            ^///?} else {
            @Local int action,
            //?}
            @Local KeyEvent key
    ) {
        long handle = getWindowHandle(event);
        int keyAction = action;
        original.call(minecraft, (Runnable) () -> minecraft.keyboardHandler.keyPress(handle, keyAction, key));
    }
}
*///?} else {
import org.spongepowered.asm.mixin.Mixin;

// No need for this Mixin; cannot comment out the entire class as it is still present in the mixin json
@Mixin(com.mojang.blaze3d.platform.Window.class)
public class SDLEventHandlerMixin {}
//?}
