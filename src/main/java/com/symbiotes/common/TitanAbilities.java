package com.symbiotes.common;

import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.monster.ElderGuardian;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/** Способности Громилы. Все числа баланса собраны здесь. */
public final class TitanAbilities {
    private static final Map<String, Long> READY = new HashMap<>();
    private static final Map<UUID, Long> SLAMMING = new HashMap<>();
    private static final Map<UUID, Long> CHARGING = new HashMap<>();
    private static final Map<UUID, Set<UUID>> CHARGE_HITS = new HashMap<>();

    /** true, пока урон наносит способность: он не считается ударом голой рукой. */
    static boolean casting;

    public static void forget(UUID id) {
        READY.keySet().removeIf(key -> key.startsWith(id.toString()));
        SLAMMING.remove(id);
        CHARGING.remove(id);
        CHARGE_HITS.remove(id);
    }

    /** Уровень навыка, если способность можно применить прямо сейчас, иначе 0. */
    private static int ready(ServerPlayer player, String skill) {
        SymbioteData data = SymbioteData.of(player);
        if (data.type() == null || data.type().skill(skill) == null) return 0;
        int level = data.level(skill);
        Map<UUID, Long> ready = new HashMap<>();
        ready.put(player.getUUID(), READY.getOrDefault(player.getUUID() + skill, 0L));
        return Abilities.canUse(player, level, ready) ? level : 0;
    }

    private static void used(ServerPlayer player, String skill, int ticks) {
        READY.put(player.getUUID() + skill, player.level().getGameTime() + ticks);
        Network.cooldown(player, skill, ticks);
    }

    public static void slam(ServerPlayer player) {
        if (ready(player, "slam") == 0) return;
        Vec3 look = player.getLookAngle();
        player.setDeltaMovement(look.x * 0.9, 0.95, look.z * 0.9);
        player.hurtMarked = true;
        Abilities.softLanding(player, 100);
        SLAMMING.put(player.getUUID(), player.level().getGameTime());
        Abilities.sound(player, SoundEvents.RAVAGER_ATTACK, 0.6F);
        used(player, "slam", 240);
    }

    public static void spikes(ServerPlayer player) {
        int level = ready(player, "spikes");
        if (level == 0) return;
        double radius = 3 + level;
        damageAround(player, radius, 4 + level * 2, 0.7);
        ring(player, radius, 5);
        Abilities.sound(player, SoundEvents.EVOKER_FANGS_ATTACK, 0.6F);
        used(player, "spikes", 280);
    }

    public static void charge(ServerPlayer player) {
        int level = ready(player, "charge");
        if (level == 0) return;
        Vec3 look = player.getLookAngle();
        Vec3 flat = new Vec3(look.x, 0, look.z).normalize().scale(1.4 + level * 0.4);
        player.setDeltaMovement(flat.x, 0.25, flat.z);
        player.hurtMarked = true;
        CHARGING.put(player.getUUID(), player.level().getGameTime() + 14);
        CHARGE_HITS.put(player.getUUID(), new HashSet<>());
        Abilities.sound(player, SoundEvents.RAVAGER_STEP, 0.6F);
        used(player, "charge", 200);
    }

    public static void shield(ServerPlayer player) {
        int level = ready(player, "shield");
        if (level == 0) return;
        player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 160, level, false, false, true));
        player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 160, 0, false, false, true));
        player.serverLevel().sendParticles(ParticleTypes.SQUID_INK,
                player.getX(), player.getY() + 1, player.getZ(), 80, 0.6, 0.9, 0.6, 0.02);
        Abilities.sound(player, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.6F);
        used(player, "shield", 800);
    }

    public static void devour(ServerPlayer player) {
        int level = ready(player, "devour");
        if (level == 0) return;
        double range = 4.5;
        Vec3 eye = player.getEyePosition();
        Vec3 end = eye.add(player.getLookAngle().scale(range));
        AABB box = player.getBoundingBox().expandTowards(end.subtract(eye)).inflate(1.0);
        EntityHitResult hit = ProjectileUtil.getEntityHitResult(player, eye, end, box,
                e -> e instanceof LivingEntity && e instanceof Enemy && e.isAlive(), range * range);
        if (hit == null || !player.hasLineOfSight(hit.getEntity())) return;
        LivingEntity prey = (LivingEntity) hit.getEntity();
        boolean boss = prey instanceof WitherBoss || prey instanceof EnderDragon
                || prey instanceof Warden || prey instanceof ElderGuardian;
        if (boss || prey.getHealth() > level * 12) return;
        casting = true;
        boolean hurt = prey.hurt(player.damageSources().playerAttack(player), 1000F);
        casting = false;
        if (!hurt) return;
        player.heal(level * 4F);
        player.getFoodData().eat(4, 0.5F);
        player.serverLevel().sendParticles(ParticleTypes.CRIMSON_SPORE,
                prey.getX(), prey.getY() + 1, prey.getZ(), 60, 0.4, 0.6, 0.4, 0.05);
        Abilities.sound(player, SoundEvents.PLAYER_BURP, 0.5F);
        used(player, "devour", 300);
    }

    /** Вызывается каждый тик: приземление после прыжка и столкновения во время тарана. */
    public static void tick(ServerPlayer player) {
        UUID id = player.getUUID();
        long now = player.level().getGameTime();
        Long jumped = SLAMMING.get(id);
        if (jumped != null) {
            if (now - jumped > 5 && player.onGround()) {
                SLAMMING.remove(id);
                int level = SymbioteData.of(player).level("slam");
                if (level > 0 && Abilities.isEmpowered(player)) {
                    damageAround(player, 3 + level, 5 + level * 3, 0.55);
                    ring(player, 2, 2);
                    ring(player, 3 + level, 2);
                    player.serverLevel().sendParticles(ParticleTypes.EXPLOSION,
                            player.getX(), player.getY() + 0.3, player.getZ(), 4, 1.2, 0.1, 1.2, 0);
                    Abilities.sound(player, SoundEvents.GENERIC_EXPLODE, 0.6F);
                }
            } else if (now - jumped > 80) {
                SLAMMING.remove(id);
            }
        }
        Long chargeEnd = CHARGING.get(id);
        if (chargeEnd != null) {
            if (now > chargeEnd || !Abilities.isEmpowered(player)) {
                CHARGING.remove(id);
                CHARGE_HITS.remove(id);
                return;
            }
            int level = SymbioteData.of(player).level("charge");
            for (LivingEntity enemy : enemies(player, player.getBoundingBox().inflate(0.9))) {
                if (CHARGE_HITS.get(id).add(enemy.getUUID())) {
                    hit(player, enemy, 4 + level * 3, 0.4);
                    enemy.knockback(1.4, player.getX() - enemy.getX(), player.getZ() - enemy.getZ());
                }
            }
            player.serverLevel().sendParticles(ParticleTypes.LARGE_SMOKE,
                    player.getX(), player.getY() + 0.5, player.getZ(), 6, 0.3, 0.4, 0.3, 0.01);
        }
    }

    private static Iterable<LivingEntity> enemies(ServerPlayer player, AABB box) {
        return player.level().getEntitiesOfClass(LivingEntity.class, box, e -> e instanceof Enemy && e.isAlive());
    }

    private static void damageAround(ServerPlayer player, double radius, float damage, double lift) {
        for (LivingEntity enemy : enemies(player, player.getBoundingBox().inflate(radius, 2, radius))) {
            hit(player, enemy, damage, lift);
        }
    }

    private static void hit(ServerPlayer player, LivingEntity enemy, float damage, double lift) {
        casting = true;
        enemy.hurt(player.damageSources().playerAttack(player), damage);
        casting = false;
        if (!(enemy instanceof WitherBoss || enemy instanceof EnderDragon || enemy instanceof Warden)) {
            enemy.setDeltaMovement(enemy.getDeltaMovement().add(0, lift, 0));
            enemy.hurtMarked = true;
        }
    }

    /** Кольцо чёрных шипов из частиц. */
    private static void ring(ServerPlayer player, double radius, int height) {
        ServerLevel world = player.serverLevel();
        var dark = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.BLACK_CONCRETE.defaultBlockState());
        int count = (int) (radius * 5);
        for (int i = 0; i < count; i++) {
            double angle = Math.PI * 2 * i / count;
            double x = player.getX() + Math.cos(angle) * radius;
            double z = player.getZ() + Math.sin(angle) * radius;
            for (int h = 0; h < height; h++) {
                world.sendParticles(dark, x, player.getY() + h * 0.3, z, 4, 0.08 - h * 0.012, 0.08,
                        0.08 - h * 0.012, 0);
            }
        }
    }

    private TitanAbilities() {
    }
}
