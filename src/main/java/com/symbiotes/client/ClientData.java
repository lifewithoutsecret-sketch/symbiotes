package com.symbiotes.client;

import net.minecraft.nbt.CompoundTag;

import java.util.HashMap;
import java.util.Map;

/** Копия данных на клиенте. Без клиентских классов, поэтому безопасна и на сервере. */
public final class ClientData {
    public static CompoundTag data = new CompoundTag();
    public static int version;
    public static final Map<Integer, String> SUITS = new HashMap<>();

    public static void accept(CompoundTag tag) {
        data = tag == null ? new CompoundTag() : tag;
        version++;
    }

    public static final Map<Integer, String> MORPHS = new HashMap<>();

    public static void setSuit(int entityId, String type, String morph) {
        MORPHS.put(entityId, morph);
        if (type.isEmpty()) SUITS.remove(entityId);
        else SUITS.put(entityId, type);
    }

    /** Момент окончания перезарядки по времени клиента, мс. */
    public static final Map<String, Long> COOLDOWNS = new HashMap<>();

    public static void setCooldown(String skill, int ticks) {
        COOLDOWNS.put(skill, System.currentTimeMillis() + ticks * 50L);
    }

    public static void clear() {
        COOLDOWNS.clear();
        accept(new CompoundTag());
        SUITS.clear();
        MORPHS.clear();
    }

    private ClientData() {
    }
}
