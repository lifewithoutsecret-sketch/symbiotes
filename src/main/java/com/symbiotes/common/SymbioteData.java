package com.symbiotes.common;

import com.symbiotes.core.Progress;
import com.symbiotes.core.SymbioteType;
import com.symbiotes.core.SymbioteTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;

/**
 * Обёртка над NBT игрока. Креативная колба не трогает выживательный прогресс:
 * пока стоит флаг Creative, все навыки просто считаются максимальными.
 */
public record SymbioteData(CompoundTag tag) {
    public static SymbioteData of(Player player) {
        CompoundTag root = player.getPersistentData();
        CompoundTag persisted = root.getCompound(Player.PERSISTED_NBT_TAG);
        root.put(Player.PERSISTED_NBT_TAG, persisted);
        CompoundTag data = persisted.getCompound("symbiotes");
        persisted.put("symbiotes", data);
        return new SymbioteData(data);
    }

    public SymbioteType type() {
        return SymbioteTypes.byId(tag.getString("Active"));
    }

    public boolean creative() {
        return tag.getBoolean("Creative");
    }

    public boolean suit() {
        return type() != null && tag.getBoolean("Suit");
    }

    public void setSuit(boolean on) {
        tag.putBoolean("Suit", on);
    }

    public static final int FULL = 100;

    /** Сытость симбиота: 0 — голодает. */
    public int hunger() {
        return tag.contains("Hunger") ? tag.getInt("Hunger") : FULL;
    }

    public void setHunger(int value) {
        tag.putInt("Hunger", Math.max(0, Math.min(FULL, value)));
    }

    /** "", "axe" или "blade" — во что превращена рука. */
    public String morph() {
        return tag.getString("Morph");
    }

    public void setMorph(String morph) {
        tag.putString("Morph", morph);
    }

    public void bind(SymbioteType type, boolean creative, boolean refund) {
        tag.putString("Active", type.id());
        tag.putBoolean("Creative", creative);
        tag.putBoolean("Refund", refund);
        tag.putBoolean("Suit", false);
    }

    /** true, если при расставании надо вернуть колбу. */
    public boolean release() {
        boolean refund = tag.getBoolean("Refund");
        tag.remove("Active");
        tag.remove("Creative");
        tag.remove("Refund");
        tag.remove("Suit");
        tag.remove("Morph");
        return refund;
    }

    public int level(String skillId) {
        SymbioteType type = type();
        if (type == null || type.skill(skillId) == null) return 0;
        return creative() ? type.skill(skillId).maxLevel() : load(type).level(skillId);
    }

    public Progress load(SymbioteType type) {
        CompoundTag saved = tag.getCompound("Types").getCompound(type.id());
        Progress progress = new Progress();
        progress.points = saved.getInt("Points");
        CompoundTag levels = saved.getCompound("Levels");
        levels.getAllKeys().forEach(k -> progress.levels.put(k, levels.getInt(k)));
        CompoundTag tasks = saved.getCompound("Tasks");
        tasks.getAllKeys().forEach(k -> progress.tasks.put(k, tasks.getDouble(k)));
        return progress;
    }

    public void save(SymbioteType type, Progress progress) {
        CompoundTag levels = new CompoundTag();
        progress.levels.forEach(levels::putInt);
        CompoundTag tasks = new CompoundTag();
        progress.tasks.forEach(tasks::putDouble);
        CompoundTag saved = new CompoundTag();
        saved.putInt("Points", progress.points);
        saved.put("Levels", levels);
        saved.put("Tasks", tasks);
        CompoundTag types = tag.getCompound("Types");
        types.put(type.id(), saved);
        tag.put("Types", types);
    }
}
