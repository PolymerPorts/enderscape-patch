package eu.pb4.enderscapepatch.mixin.mod;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import eu.pb4.polymer.rsm.api.RegistrySyncUtils;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.level.block.state.BlockState;
import net.penumbra.enderscape.registry.entity.EnderscapePoi;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Set;

@Mixin(EnderscapePoi.class)
public abstract class EnderscapePoiMixin {
    @WrapOperation(
        method = "<clinit>",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/ai/village/poi/PoiTypes;register(Lnet/minecraft/resources/ResourceKey;Ljava/util/Set;II)Lnet/minecraft/core/Holder;"
        )
    )
    private static Holder<PoiType> polymerify(ResourceKey<PoiType> key, Set<BlockState> matchingStates, int maxTickets, int validRange, Operation<Holder<PoiType>> original) {
        var pointOfInterestType = original.call(key, matchingStates, maxTickets, validRange);
        RegistrySyncUtils.setServerEntry(BuiltInRegistries.POINT_OF_INTEREST_TYPE, pointOfInterestType.value());
        return pointOfInterestType;
    }
}
