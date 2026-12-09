package eu.pb4.enderscapepatch.mixin.mod;

import com.mojang.serialization.MapCodec;
import eu.pb4.polymer.core.api.other.PolymerMapCodec;
import eu.pb4.polymer.core.api.utils.PolymerSyncedObject;
import net.minecraft.core.Registry;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.dispenser.DropItemDispenseBehavior;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.DispenseBehaviors;
import net.penumbra.enderscape.Enderscape;
import net.penumbra.enderscape.block.dispenser.EnderscapeDispenseBehaviorTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EnderscapeDispenseBehaviorTypes.class)
public class EnderscapeDispenseBehaviorTypesMixin {

    @Inject(method = "register", at = @At("RETURN"))
    private static void register(String string, MapCodec<DispenseBehavior> behavior, CallbackInfo ci) {
        PolymerMapCodec.setOverlay((Registry) BuiltInRegistries.DISPENSE_BEHAVIOR_TYPE, (MapCodec) behavior,
                (PolymerMapCodec) PolymerMapCodec.ofStatic(behavior, DropItemDispenseBehavior.INSTANCE));
    }
}
