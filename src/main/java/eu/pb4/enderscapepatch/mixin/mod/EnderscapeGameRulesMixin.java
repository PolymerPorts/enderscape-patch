package eu.pb4.enderscapepatch.mixin.mod;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import eu.pb4.polymer.core.api.other.PolymerGameRule;
import net.minecraft.world.level.gamerules.GameRule;
import net.penumbra.enderscape.registry.server.EnderscapeGameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;


@Mixin(EnderscapeGameRules.class)
public class EnderscapeGameRulesMixin {
    @ModifyReturnValue(method = {"register", "registerBoolean"}, at = @At("TAIL"))
    private static GameRule<?> polymerify(GameRule<?> original) {
        PolymerGameRule.registerOverlay(original);
        return original;
    }
}
