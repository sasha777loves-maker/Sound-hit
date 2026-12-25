package com.hitsound;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.entity.LivingEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Identifier;

public class HitSoundClient implements ClientModInitializer {
    public static final Identifier HIT_SOUND_ID = Identifier.of("hitsound", "hit");
    public static final SoundEvent HIT_SOUND = SoundEvent.of(HIT_SOUND_ID);

    @Override
    public void onInitializeClient() {
        Registry.register(Registries.SOUND_EVENT, HIT_SOUND_ID, HIT_SOUND);

        AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player != null && player == client.player && !player.isSpectator()) {
                if (entity instanceof LivingEntity living && living.isAlive() && living.hurtTime == 0) {
                    client.getSoundManager().play(PositionedSoundInstance.master(HIT_SOUND, 1.0F, 1.0F));
                }
            }
            return ActionResult.PASS;
        });
    }
}
