package net.snowsign.snowsalmon;

import com.mojang.serialization.MapCodec;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.consume.ConsumeEffect;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.text.Text;
import net.minecraft.world.World;

public record AteSalmonConsumeEffect() implements ConsumeEffect {
    public static final AteSalmonConsumeEffect INSTANCE = new AteSalmonConsumeEffect();
    public static final MapCodec<AteSalmonConsumeEffect> CODEC = MapCodec.unit(AteSalmonConsumeEffect.INSTANCE);
    public static final PacketCodec<RegistryByteBuf, AteSalmonConsumeEffect> PACKET_CODEC = PacketCodec.unit(AteSalmonConsumeEffect.INSTANCE);
    public static final ConsumeEffect.Type<AteSalmonConsumeEffect> ATE_SALMON = ConsumeEffect.Type.register("ate_salmon", AteSalmonConsumeEffect.CODEC, AteSalmonConsumeEffect.PACKET_CODEC);

    @Override
    public Type<? extends ConsumeEffect> getType() {
        return AteSalmonConsumeEffect.ATE_SALMON;
    }

    @Override
    public boolean onConsume(World world, ItemStack stack, LivingEntity user) {
        if (user instanceof PlayerEntity player) {
            player.sendMessage(Text.literal("Man this salmon tastes good"), true);
            Snowsalmon.LOGGER.info("{} just ate some salmon", player.getName().getLiteralString());
        }
        return true;
    }
}
