package net.snowsign.snowsalmon.mixin;

import net.minecraft.component.type.FoodComponent;
import net.minecraft.component.type.FoodComponents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(FoodComponents.class)
public class FoodComponentsMixin {
    // WARNING: Specified ordinal for mixin target, this will break with minecraft updates!!
    @Redirect(method = "<clinit>", at=@At(value = "INVOKE", target = "Lnet/minecraft/component/type/FoodComponent$Builder;build()Lnet/minecraft/component/type/FoodComponent;", ordinal = 34))
    private static FoodComponent modifySalmonFoodComponent(FoodComponent.Builder instance) {
        return new FoodComponent.Builder().nutrition(6).saturationModifier(0.5F).alwaysEdible().build();
    }
}
