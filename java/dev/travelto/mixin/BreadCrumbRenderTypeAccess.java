package dev.travelto.mixin;

import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(RenderType.class)
public interface BreadCrumbRenderTypeAccess {
    @Invoker("create")
    static RenderType traveltoCreate(String name, RenderSetup setup) {
        throw new AssertionError();
    }
}
