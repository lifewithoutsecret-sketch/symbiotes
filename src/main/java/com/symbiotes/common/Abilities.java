package com.symbiotes.common;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/** Боевая логика. Все числа баланса собраны здесь. */
public final class Abilities {
    private static final UUID DAMAGE = UUID.fromString("6f1d8a40-1111-4c4e-9d0a-2b7c5e1a0001");
    private static final UUID ARMOR = UUID.fromString("6f1d8a40-1111-4c4e-9d0a-2b7c5e1a0002");
    private static final UUID TOUGHNESS = UUID.fromString("6f1d8a40-1111-4c4e-9d0a-2b7c5e1a0003");
    private static final UUID SPEED = UUID.fromString("6f1d8a40-1111-4c4e-9d0a-2b7c5e1a0004");
    private static final UUID KNOCKBACK = UUID.fromString("6f1d8a40-1111-4c4e-9d0a-2b7c5e1a0005");

    private static final UUID HEALTH = UUID.fromString("6f1d8a40-1111-4c4e-9d0a-2b7c5e1a0006");
    private static final UUID FIST = UUID.fromString("6f1d8a40-1111-4c4e-9d0a-2b7c5e1a0007");
    private static final UUID FIST_SPEED = UUID.fromString("6f1d8a40-1111-4c4e-9d0a-2b7c5e1a0008");

    // Временное состояние, не сохраняется: время окончания подавления, перезарядок и защиты от падения.
    private static final Map<UUID, Long> SUPPRESSED = new HashMap<>();
    private static final Map<UUID, Long> TENDRIL_READY = new HashMap<>();
    private static final Map<UUID, Long> ROAR_READY = new HashMap<>();
    private static final Map<UUID, Long> SOFT_LANDING = new HashMap<>();

    public static void forget(UUID id) {
        SUPPRESSED.remove(id);
        TENDRIL_READY.remove(id);
        ROAR_READY.remove(id);
        SOFT_LANDING.remove(id);
        TitanAbilities.forget(id);
    }

    private static long now(Player player) {
        return player.level().getGameTime();
    }

    public static boolean isSuppressed(Player player) {
        return SUPPRESSED.getOrDefault(player.getUUID(), 0L) > now(player);
    }

    /** Костюм надет и не подавлен огнём или звуком. */
    public static boolean isEmpowered(Player player) {
        return SymbioteData.of(player).suit() && !isSuppressed(player);
    }

    public static boolean hasSoftLanding(Player player) {
        return SOFT_LANDING.getOrDefault(player.getUUID(), 0L) > now(player);
    }

    public static void suppress(ServerPlayer player, int ticks) {
        if (!isSuppressed(player)) {
            player.displayClientMessage(Component.translatable("message.symbiotes.suppressed"), true);
        }
        SUPPRESSED.merge(player.getUUID(), now(player) + ticks, Math::max);
        refresh(player);
    }

    public static void toggleSuit(ServerPlayer player) {
        SymbioteData data = SymbioteData.of(player);
        if (data.type() == null) return;
        data.setSuit(!data.suit());
        sound(player, SoundEvents.SLIME_BLOCK_PLACE, 0.6F);
        refresh(player);
        Network.sync(player);
    }

    /** Пересчитывает бонусы костюма. */
    public static void refresh(ServerPlayer player) {
        SymbioteData data = SymbioteData.of(player);
        boolean on = data.suit() && !isSuppressed(player);
        int strength = data.level("strength");
        int armor = data.level("armor");
        int agility = data.level("agility");
        updateHealth(player, data);
        updateFists(player);

        set(player, Attributes.ATTACK_DAMAGE, DAMAGE, on ? 1 + strength * 1.5 : 0, AttributeModifier.Operation.ADDITION);
        set(player, Attributes.ARMOR, ARMOR, on ? 2 + armor * 3 : 0, AttributeModifier.Operation.ADDITION);
        set(player, Attributes.ARMOR_TOUGHNESS, TOUGHNESS, on ? armor : 0, AttributeModifier.Operation.ADDITION);
        set(player, Attributes.KNOCKBACK_RESISTANCE, KNOCKBACK, on ? armor * 0.15 : 0, AttributeModifier.Operation.ADDITION);
        set(player, Attributes.MOVEMENT_SPEED, SPEED, on ? agility * 0.08 : 0, AttributeModifier.Operation.MULTIPLY_TOTAL);

        if (on && agility > 0) {
            player.addEffect(new MobEffectInstance(MobEffects.JUMP, 40, agility - 1, true, false, false));
        }
    }

    /** Дополнительные сердца: 2 ряда у обычного симбиота, 3 у Громилы. Доля здоровья сохраняется. */
    private static void updateHealth(ServerPlayer player, SymbioteData data) {
        AttributeInstance instance = player.getAttribute(Attributes.MAX_HEALTH);
        if (instance == null) return;
        double bonus = data.suit() ? (data.type().titan() ? 40 : 20) : 0;
        AttributeModifier current = instance.getModifier(HEALTH);
        if ((current == null ? 0 : current.getAmount()) == bonus) return;
        float share = player.getHealth() / player.getMaxHealth();
        instance.removeModifier(HEALTH);
        if (bonus > 0) {
            // Постоянный модификатор сохраняется в мире, поэтому перезаход не срезает здоровье.
            instance.addPermanentModifier(new AttributeModifier(HEALTH, "symbiote health", bonus,
                    AttributeModifier.Operation.ADDITION));
        }
        if (player.isAlive()) player.setHealth(share * player.getMaxHealth());
    }

    /** Урон пустой рукой: кулак Громилы, топор или клинок. Вызывается каждый тик. */
    public static void updateFists(ServerPlayer player) {
        SymbioteData data = SymbioteData.of(player);
        double damage = 0;
        double speed = 0;
        if (data.type() != null && isEmpowered(player) && !Feeding.starving(player)
                && player.getMainHandItem().isEmpty()) {
            int level = data.level("weapon");
            boolean titan = data.type().titan();
            switch (data.morph()) {
                case "axe" -> {
                    damage = 10 + level * 2 + (titan ? 4 : 0);
                    speed = -2.8;
                }
                case "blade" -> {
                    damage = 6 + level * 2 + (titan ? 4 : 0);
                    speed = -2.2;
                }
                default -> damage = titan ? 8 : 0;
            }
        }
        set(player, Attributes.ATTACK_DAMAGE, FIST, damage, AttributeModifier.Operation.ADDITION);
        set(player, Attributes.ATTACK_SPEED, FIST_SPEED, speed, AttributeModifier.Operation.ADDITION);
    }

    static boolean unlocked(ServerPlayer player, int level) {
        if (level > 0) return true;
        player.displayClientMessage(Component.translatable("message.symbiotes.locked"), true);
        return false;
    }

    private static void set(Player player, Attribute attribute, UUID id, double value, AttributeModifier.Operation op) {
        AttributeInstance instance = player.getAttribute(attribute);
        if (instance == null) return;
        AttributeModifier current = instance.getModifier(id);
        if (current != null && current.getAmount() == value) return;
        instance.removeModifier(id);
        if (value != 0) instance.addTransientModifier(new AttributeModifier(id, "symbiote", value, op));
    }

    /** Вызывается раз в секунду. */
    public static void everySecond(ServerPlayer player) {
        SymbioteData data = SymbioteData.of(player);
        refresh(player);
        if (data.suit()) Feeding.everySecond(player);
        if (!isEmpowered(player)) return;
        // 4 единицы истощения = 1 деление голода, то есть костюм съедает его за 40 секунд.
        player.causeFoodExhaustion(0.1F);
        int regen = data.level("regeneration");
        int period = 5 - regen; // 4, 3 или 2 секунды на половину сердца
        if (regen > 0 && player.getHealth() < player.getMaxHealth() && player.getFoodData().getFoodLevel() > 6
                && (player.level().getGameTime() / 20) % period == 0) {
            player.heal(1F);
            player.causeFoodExhaustion(0.6F);
        }
    }

    public static void tendril(ServerPlayer player) {
        SymbioteData data = SymbioteData.of(player);
        if (data.type() == null || data.type().skill("tendrils") == null) return;
        int level = data.level("tendrils");
        if (!canUse(player, level, TENDRIL_READY)) return;

        double range = 6 + level * 6;
        Vec3 eye = player.getEyePosition();
        HitResult block = player.pick(range, 0F, false);
        Vec3 end = block.getType() == HitResult.Type.MISS
                ? eye.add(player.getLookAngle().scale(range))
                : block.getLocation();
        AABB box = player.getBoundingBox().expandTowards(end.subtract(eye)).inflate(1.0);
        EntityHitResult hit = ProjectileUtil.getEntityHitResult(player, eye, end, box,
                e -> e instanceof LivingEntity && e.isAlive() && !e.isSpectator(), range * range);

        Vec3 target;
        if (hit != null) {
            Entity entity = hit.getEntity();
            if (entity instanceof Player other && !player.canHarmPlayer(other)) return;
            target = entity.getBoundingBox().getCenter();
            entity.hurt(player.damageSources().playerAttack(player), 1 + level);
            if (!(entity instanceof WitherBoss || entity instanceof EnderDragon)) {
                Vec3 pull = player.position().subtract(entity.position()).normalize().scale(0.8 + level * 0.2);
                entity.setDeltaMovement(pull.x, pull.y + 0.3, pull.z);
                entity.hurtMarked = true;
            }
        } else if (block.getType() != HitResult.Type.MISS) {
            target = block.getLocation();
            Vec3 path = target.subtract(player.position());
            Vec3 motion = path.normalize().scale(Math.min(2.4, 0.6 + path.length() * 0.09));
            player.setDeltaMovement(motion.x, motion.y + 0.25, motion.z);
            player.hurtMarked = true;
            player.fallDistance = 0;
            SOFT_LANDING.put(player.getUUID(), now(player) + 80);
        } else {
            return;
        }

        ServerLevel world = player.serverLevel();
        for (int i = 1; i <= 16; i++) {
            Vec3 point = eye.lerp(target, i / 16.0).add(0, -0.3, 0);
            world.sendParticles(ParticleTypes.SQUID_INK, point.x, point.y, point.z, 2, 0.03, 0.03, 0.03, 0);
        }
        sound(player, SoundEvents.SLIME_ATTACK, 0.7F);
        TENDRIL_READY.put(player.getUUID(), now(player) + 80 - level * 15);
        Network.cooldown(player, "tendrils", 80 - level * 15);
    }

    public static void roar(ServerPlayer player) {
        int level = SymbioteData.of(player).level("roar");
        if (!canUse(player, level, ROAR_READY)) return;

        double radius = 4 + level * 2;
        for (LivingEntity enemy : player.level().getEntitiesOfClass(LivingEntity.class,
                player.getBoundingBox().inflate(radius), e -> e instanceof Enemy && e.isAlive())) {
            enemy.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 60 + level * 40, 0));
            enemy.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60 + level * 40, 1));
            enemy.knockback(0.6 + level * 0.4, player.getX() - enemy.getX(), player.getZ() - enemy.getZ());
            enemy.hurtMarked = true;
        }
        sound(player, SoundEvents.RAVAGER_ROAR, 0.8F);
        player.causeFoodExhaustion(2F);
        ROAR_READY.put(player.getUUID(), now(player) + 600);
        Network.cooldown(player, "roar", 600);
    }

    static void softLanding(Player player, int ticks) {
        SOFT_LANDING.put(player.getUUID(), now(player) + ticks);
    }

    static boolean canUse(ServerPlayer player, int level, Map<UUID, Long> ready) {
        if (player.isSpectator() || !isEmpowered(player)) return false;
        if (!unlocked(player, level)) return false;
        if (Feeding.starving(player)) {
            Voice.say(player, "starving");
            return false;
        }
        long left = ready.getOrDefault(player.getUUID(), 0L) - now(player);
        if (left > 0) {
            player.displayClientMessage(Component.translatable("message.symbiotes.cooldown", (left + 19) / 20), true);
            return false;
        }
        return true;
    }

    static void sound(Player player, SoundEvent sound, float pitch) {
        player.level().playSound(null, player.blockPosition(), sound, SoundSource.PLAYERS, 1F, pitch);
    }

    private Abilities() {
    }
}
