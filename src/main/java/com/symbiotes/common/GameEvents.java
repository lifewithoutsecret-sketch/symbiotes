package com.symbiotes.common;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.symbiotes.SymbiotesMod;
import com.symbiotes.core.Progress;
import com.symbiotes.core.SymbioteType;
import com.symbiotes.core.Task;
import com.symbiotes.core.Task.Goal;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.monster.Blaze;
import net.minecraft.world.entity.monster.ElderGuardian;
import net.minecraft.world.entity.monster.Ravager;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.monster.WitherSkeleton;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = SymbiotesMod.ID)
public final class GameEvents {
    private static final Map<UUID, Vec3> LAST_POSITION = new HashMap<>();
    private static final Map<UUID, Double> RUN_BUFFER = new HashMap<>();

    /** Задания идут только в выживательном симбиоте и только в надетом костюме. */
    private static void record(ServerPlayer player, Goal goal, double amount) {
        SymbioteData data = SymbioteData.of(player);
        SymbioteType type = data.type();
        if (type == null || data.creative() || !data.suit() || player.isCreative() || player.isSpectator()) return;

        Progress progress = data.load(type);
        var pending = type.tasks().stream().filter(t -> !progress.isComplete(t)).toList();
        boolean finished = progress.record(type, goal, amount);
        data.save(type, progress);
        if (finished) {
            for (Task task : pending) {
                if (progress.isComplete(task)) {
                    player.sendSystemMessage(Component.translatable("message.symbiotes.task_done",
                            Component.translatable("task.symbiotes." + task.id()), task.reward()));
                }
            }
        }
        // Бег засчитывается порциями, поэтому лишних пакетов здесь нет.
        Network.sync(player);
    }

    @SubscribeEvent
    public static void onTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player)) return;
        UUID id = player.getUUID();
        SymbioteData data = SymbioteData.of(player);
        if (data.type() == null) return;
        TitanAbilities.tick(player);
        Abilities.updateFists(player);

        if (player.isOnFire() && !player.hasEffect(MobEffects.FIRE_RESISTANCE)) {
            Abilities.suppress(player, 100);
        }

        Vec3 position = player.position();
        Vec3 last = LAST_POSITION.put(id, position);
        if (last != null && player.isSprinting() && !player.isPassenger()
                && !player.getAbilities().flying && !player.isFallFlying()) {
            double dx = position.x - last.x;
            double dz = position.z - last.z;
            double distance = Math.sqrt(dx * dx + dz * dz);
            if (distance < 2) RUN_BUFFER.merge(id, distance, Double::sum); // больше 2 — это телепорт
        }
        if (RUN_BUFFER.getOrDefault(id, 0.0) >= 10) {
            record(player, Goal.SPRINT, RUN_BUFFER.remove(id));
        }
        if (player.tickCount % 20 == 0) {
            Abilities.everySecond(player);
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onDeath(LivingDeathEvent event) {
        if (!(event.getSource().getEntity() instanceof ServerPlayer player)) return;
        LivingEntity victim = event.getEntity();
        if (victim == player) return;
        Feeding.onKill(player, victim);
        if (victim instanceof Animal) record(player, Goal.KILL_ANIMAL, 1);
        boolean boss = victim instanceof WitherBoss || victim instanceof EnderDragon;
        if (boss) record(player, Goal.KILL_BOSS, 1);
        if (!(victim instanceof Enemy)) return;
        record(player, Goal.KILL_MONSTER, 1);
        if (!TitanAbilities.casting && event.getSource().getDirectEntity() == player
                && player.getMainHandItem().isEmpty() && Morph.active(player).isEmpty()) {
            record(player, Goal.KILL_BARE_HANDS, 1);
        }
        if (victim instanceof EnderMan) record(player, Goal.KILL_ENDERMAN, 1);
        if (victim instanceof Blaze) record(player, Goal.KILL_BLAZE, 1);
        if (victim instanceof WitherSkeleton) record(player, Goal.KILL_WITHER_SKELETON, 1);
        if (victim instanceof Warden) record(player, Goal.KILL_WARDEN, 1);
        if (victim instanceof ElderGuardian) record(player, Goal.KILL_ELDER, 1);
        if (victim instanceof Ravager) record(player, Goal.KILL_RAVAGER, 1);
    }

    /** Дракон Края не проходит через обычное событие смерти, поэтому ловим смертельный удар. */
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onDragonDamage(LivingDamageEvent event) {
        if (event.getEntity() instanceof EnderDragon dragon
                && event.getSource().getEntity() instanceof ServerPlayer player
                && event.getAmount() >= dragon.getHealth()) {
            record(player, Goal.KILL_BOSS, 1);
        }
    }

    /** Слабости симбиота: огонь и звуковой удар. */
    @SubscribeEvent
    public static void onDamage(LivingDamageEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        SymbioteData data = SymbioteData.of(player);
        if (!data.suit()) return;
        if (event.getSource().is(DamageTypes.SONIC_BOOM)) {
            event.setAmount(event.getAmount() * 1.25F);
            Abilities.suppress(player, 200);
        } else if (event.getSource().is(DamageTypeTags.IS_FIRE)) {
            event.setAmount(event.getAmount() * 1.5F);
            Abilities.suppress(player, 100);
        } else if (event.getSource().getEntity() != null && event.getSource().getEntity() != player) {
            record(player, Goal.TAKE_DAMAGE, Math.min(event.getAmount(), player.getHealth()));
        }
    }

    /** Клинок задевает всех монстров рядом с целью. */
    @SubscribeEvent
    public static void onBladeHit(LivingHurtEvent event) {
        if (TitanAbilities.casting || !(event.getSource().getEntity() instanceof ServerPlayer player)
                || !event.getSource().is(DamageTypes.PLAYER_ATTACK)
                || !Morph.active(player).equals("blade")) return;
        LivingEntity target = event.getEntity();
        TitanAbilities.casting = true;
        for (LivingEntity near : target.level().getEntitiesOfClass(LivingEntity.class,
                target.getBoundingBox().inflate(2, 0.5, 2),
                e -> e != target && e instanceof Enemy && e.isAlive())) {
            near.hurt(player.damageSources().playerAttack(player), event.getAmount() * 0.5F);
        }
        TitanAbilities.casting = false;
    }

    @SubscribeEvent
    public static void onBreakSpeed(PlayerEvent.BreakSpeed event) {
        if (event.getState().is(BlockTags.MINEABLE_WITH_AXE) && Morph.active(event.getEntity()).equals("axe")) {
            event.setNewSpeed(Math.max(event.getNewSpeed(), 14F));
        }
    }

    /** Подарок симбиота: сытый симбиот один раз в 5 минут не даёт хозяину умереть. */
    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onHostDeath(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)
                || event.getSource().is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return;
        SymbioteData data = SymbioteData.of(player);
        long now = player.level().getGameTime();
        long ready = data.tag().getLong("ReviveAt");
        // Второе условие защищает от переноса значения в мир с другим счётчиком времени.
        if (data.type() == null || data.hunger() < 50 || (now < ready && ready - now <= 6000)) return;
        event.setCanceled(true);
        data.tag().putLong("ReviveAt", now + 6000);
        data.setHunger(data.hunger() - 50);
        player.setHealth(player.getMaxHealth() * 0.5F);
        player.clearFire();
        player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 100, 2));
        player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 200, 0));
        player.serverLevel().sendParticles(ParticleTypes.SQUID_INK,
                player.getX(), player.getY() + 1, player.getZ(), 120, 0.6, 1.0, 0.6, 0.08);
        Voice.say(player, "saved");
        Network.sync(player);
    }

    @SubscribeEvent
    public static void onFall(LivingFallEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if (Abilities.hasSoftLanding(player)) {
            event.setCanceled(true);
        } else if (Abilities.isEmpowered(player)) {
            event.setDistance(Math.max(0, event.getDistance() - 3 * SymbioteData.of(player).level("agility")));
        }
    }

    @SubscribeEvent
    public static void onEat(LivingEntityUseItemEvent.Finish event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        FoodProperties food = event.getItem().getItem().getFoodProperties();
        if (food != null && food.isMeat()) record(player, Goal.EAT_MEAT, 1);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onBreak(BlockEvent.BreakEvent event) {
        // Мгновенно ломающиеся блоки (трава, факелы) не считаются.
        if (event.getPlayer() instanceof ServerPlayer player
                && event.getState().getDestroySpeed(event.getLevel(), event.getPos()) > 0) {
            record(player, Goal.MINE, 1);
            if (!event.isCanceled() && !player.isShiftKeyDown() && event.getState().is(BlockTags.LOGS)
                    && Morph.active(player).equals("axe")) {
                Morph.fell(player, player.level(), event.getPos());
            }
        }
    }

    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        refreshAndSync(event.getEntity());
    }

    @SubscribeEvent
    public static void onRespawn(PlayerEvent.PlayerRespawnEvent event) {
        LAST_POSITION.remove(event.getEntity().getUUID());
        if (!event.isEndConquered() && event.getEntity() instanceof ServerPlayer player) {
            SymbioteData data = SymbioteData.of(player);
            data.setHunger(Math.max(data.hunger(), 50));
        }
        refreshAndSync(event.getEntity());
    }

    @SubscribeEvent
    public static void onDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        LAST_POSITION.remove(event.getEntity().getUUID());
        refreshAndSync(event.getEntity());
    }

    private static void refreshAndSync(Object entity) {
        if (entity instanceof ServerPlayer player) {
            Abilities.refresh(player);
            Network.sync(player);
        }
    }

    @SubscribeEvent
    public static void onTracking(PlayerEvent.StartTracking event) {
        if (event.getTarget() instanceof ServerPlayer target && event.getEntity() instanceof ServerPlayer viewer) {
            Network.showSuit(target, viewer);
        }
    }

    @SubscribeEvent
    public static void onLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        UUID id = event.getEntity().getUUID();
        Abilities.forget(id);
        LAST_POSITION.remove(id);
        RUN_BUFFER.remove(id);
    }

    /** /symbiote points|reset|unbind — для операторов и тестирования. */
    @SubscribeEvent
    public static void onCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("symbiote")
                .requires(source -> source.hasPermission(2))
                .then(Commands.literal("points")
                        .then(Commands.argument("amount", IntegerArgumentType.integer(1, 100))
                                .executes(ctx -> {
                                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                                    SymbioteData data = SymbioteData.of(player);
                                    SymbioteType type = data.type();
                                    if (type == null) return 0;
                                    Progress progress = data.load(type);
                                    progress.points += IntegerArgumentType.getInteger(ctx, "amount");
                                    data.save(type, progress);
                                    Network.sync(player);
                                    return 1;
                                })))
                .then(Commands.literal("hunger")
                        .then(Commands.argument("value", IntegerArgumentType.integer(0, SymbioteData.FULL))
                                .executes(ctx -> {
                                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                                    SymbioteData.of(player).setHunger(IntegerArgumentType.getInteger(ctx, "value"));
                                    refreshAndSync(player);
                                    return 1;
                                })))
                .then(Commands.literal("reset").executes(ctx -> {
                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                    SymbioteData data = SymbioteData.of(player);
                    if (data.type() == null) return 0;
                    data.save(data.type(), new Progress());
                    refreshAndSync(player);
                    return 1;
                }))
                .then(Commands.literal("unbind").executes(ctx -> {
                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                    SymbioteData.of(player).release();
                    refreshAndSync(player);
                    return 1;
                })));
    }

    private GameEvents() {
    }
}
