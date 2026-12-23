package com.symbiotes.common;

import com.symbiotes.SymbiotesMod;
import com.symbiotes.client.ClientData;
import com.symbiotes.core.Progress;
import com.symbiotes.core.SymbioteType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

import java.util.Optional;
import java.util.function.Supplier;

public final class Network {
    private static final String VERSION = "3";
    private static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(SymbiotesMod.ID, "main"), () -> VERSION, VERSION::equals, VERSION::equals);

    public enum Action { TOGGLE_SUIT, TENDRIL, ROAR, RELEASE, UPGRADE, SLAM, SPIKES, CHARGE, SHIELD, DEVOUR, MORPH }

    /** Клиент → сервер. argument нужен только для UPGRADE. */
    public record Request(Action action, String argument) {
    }

    /** Сервер → клиент: полные данные самого игрока. */
    public record Sync(CompoundTag data) {
    }

    /** Сервер → клиенты рядом: какой костюм рисовать на игроке ("" — никакой). */
    public record Suit(int entityId, String type, String morph) {
    }

    /** Сервер → клиент: перезарядка способности для индикатора. */
    public record Cooldown(String skill, int ticks) {
    }

    public static void cooldown(ServerPlayer player, String skill, int ticks) {
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new Cooldown(skill, ticks));
    }

    public static void register() {
        CHANNEL.registerMessage(3, Cooldown.class,
                (m, buf) -> {
                    buf.writeUtf(m.skill(), 64);
                    buf.writeVarInt(m.ticks());
                },
                buf -> new Cooldown(buf.readUtf(64), buf.readVarInt()),
                (m, ctx) -> {
                    ctx.get().enqueueWork(() -> ClientData.setCooldown(m.skill(), m.ticks()));
                    ctx.get().setPacketHandled(true);
                }, Optional.of(NetworkDirection.PLAY_TO_CLIENT));
        CHANNEL.registerMessage(0, Request.class,
                (m, buf) -> {
                    buf.writeEnum(m.action());
                    buf.writeUtf(m.argument(), 64);
                },
                buf -> new Request(buf.readEnum(Action.class), buf.readUtf(64)),
                Network::onRequest, Optional.of(NetworkDirection.PLAY_TO_SERVER));
        CHANNEL.registerMessage(1, Sync.class,
                (m, buf) -> buf.writeNbt(m.data()),
                (FriendlyByteBuf buf) -> new Sync(buf.readNbt()),
                (m, ctx) -> {
                    ctx.get().enqueueWork(() -> ClientData.accept(m.data()));
                    ctx.get().setPacketHandled(true);
                }, Optional.of(NetworkDirection.PLAY_TO_CLIENT));
        CHANNEL.registerMessage(2, Suit.class,
                (m, buf) -> {
                    buf.writeVarInt(m.entityId());
                    buf.writeUtf(m.type(), 64);
                    buf.writeUtf(m.morph(), 16);
                },
                buf -> new Suit(buf.readVarInt(), buf.readUtf(64), buf.readUtf(16)),
                (m, ctx) -> {
                    ctx.get().enqueueWork(() -> ClientData.setSuit(m.entityId(), m.type(), m.morph()));
                    ctx.get().setPacketHandled(true);
                }, Optional.of(NetworkDirection.PLAY_TO_CLIENT));
    }

    public static void send(Action action) {
        CHANNEL.sendToServer(new Request(action, ""));
    }

    public static void upgrade(String skillId) {
        CHANNEL.sendToServer(new Request(Action.UPGRADE, skillId));
    }

    public static void sync(ServerPlayer player) {
        SymbioteData data = SymbioteData.of(player);
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new Sync(data.tag().copy()));
        CHANNEL.send(PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> player), suitOf(player));
    }

    public static void showSuit(ServerPlayer target, ServerPlayer viewer) {
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> viewer), suitOf(target));
    }

    private static Suit suitOf(ServerPlayer player) {
        SymbioteData data = SymbioteData.of(player);
        return new Suit(player.getId(), data.suit() ? data.type().id() : "", data.suit() ? data.morph() : "");
    }

    private static void onRequest(Request request, Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context ctx = supplier.get();
        ctx.enqueueWork(() -> {
            ServerPlayer player = ctx.getSender();
            if (player == null || !player.isAlive() || player.isSpectator()) return;
            SymbioteData data = SymbioteData.of(player);
            SymbioteType type = data.type();
            if (type == null) return;
            switch (request.action()) {
                case TOGGLE_SUIT -> Abilities.toggleSuit(player);
                case TENDRIL -> Abilities.tendril(player);
                case ROAR -> Abilities.roar(player);
                case SLAM -> TitanAbilities.slam(player);
                case SPIKES -> TitanAbilities.spikes(player);
                case CHARGE -> TitanAbilities.charge(player);
                case SHIELD -> TitanAbilities.shield(player);
                case DEVOUR -> TitanAbilities.devour(player);
                case MORPH -> Morph.cycle(player);
                case RELEASE -> {
                    boolean creative = data.creative();
                    if (data.release()) {
                        ItemHandlerHelper.giveItemToPlayer(player, ModItems.flaskOf(type, creative));
                    }
                    Abilities.refresh(player);
                    sync(player);
                }
                case UPGRADE -> {
                    if (data.creative()) return;
                    Progress progress = data.load(type);
                    if (progress.upgrade(type, request.argument())) {
                        data.save(type, progress);
                        Abilities.refresh(player);
                        sync(player);
                    }
                }
            }
        });
        ctx.setPacketHandled(true);
    }

    private Network() {
    }
}
