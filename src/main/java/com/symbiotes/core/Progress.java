package com.symbiotes.core;

import java.util.HashMap;
import java.util.Map;

/** Прогресс игрока по одному симбиоту. */
public final class Progress {
    public int points;
    public final Map<String, Integer> levels = new HashMap<>();
    public final Map<String, Double> tasks = new HashMap<>();

    public int level(String skillId) {
        return levels.getOrDefault(skillId, 0);
    }

    public double done(Task task) {
        return tasks.getOrDefault(task.id(), 0.0);
    }

    public boolean isComplete(Task task) {
        return done(task) >= task.target();
    }

    /** Ступень открыта, когда выполнены все задания предыдущих ступеней. */
    public boolean isUnlocked(SymbioteType type, int tier) {
        return type.tasks().stream().filter(t -> t.tier() < tier).allMatch(this::isComplete);
    }

    /** Засчитывает действие. Возвращает true, если хотя бы одно задание завершилось. */
    public boolean record(SymbioteType type, Task.Goal goal, double amount) {
        // Сначала решаем, какие задания открыты, чтобы одно действие не шло сразу в две ступени.
        var open = type.tasks().stream()
                .filter(t -> t.goal() == goal && !isComplete(t) && isUnlocked(type, t.tier()))
                .toList();
        boolean finished = false;
        for (Task task : open) {
            tasks.put(task.id(), Math.min(task.target(), done(task) + amount));
            if (isComplete(task)) {
                points += task.reward();
                finished = true;
            }
        }
        return finished;
    }

    public boolean upgrade(SymbioteType type, String skillId) {
        Skill skill = type.skill(skillId);
        if (skill == null || level(skillId) >= skill.maxLevel()) return false;
        int cost = level(skillId) + 1;
        if (points < cost) return false;
        points -= cost;
        levels.put(skillId, cost);
        return true;
    }
}
