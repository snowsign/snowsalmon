package net.snowsign.snowsalmon.mixin;

import net.minecraft.component.type.ConsumableComponents;
import net.minecraft.component.type.FoodComponents;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.item.consume.ApplyEffectsConsumeEffect;
import net.snowsign.snowsalmon.AteSalmonConsumeEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.List;

@Mixin(Items.class)
public abstract class ItemsMixin {
    // WARNING: Specified ordinal for mixin target, this will break with minecraft updates!!
    @Redirect(method = "<clinit>", at = @At(value = "INVOKE", target = "Lnet/minecraft/item/Items;register(Ljava/lang/String;Lnet/minecraft/item/Item$Settings;)Lnet/minecraft/item/Item;", ordinal = 77))
    private static Item modifySalmonItem(String id, Item.Settings settings) {
        return Items.register(
            "salmon",
            new Item.Settings().food(
                FoodComponents.SALMON,
                ConsumableComponents.food()
                    .consumeEffect(
                        new ApplyEffectsConsumeEffect(
                            List.of(
                                new StatusEffectInstance(StatusEffects.SPEED, 30 * 20, 0),
                                new StatusEffectInstance(StatusEffects.STRENGTH, 15 * 20, 0)
                            )
                        )
                    )
                    .consumeEffect(new AteSalmonConsumeEffect())
                    .build()
            )
        );
    }
}
