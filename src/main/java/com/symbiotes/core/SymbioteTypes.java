package com.symbiotes.core;

import com.symbiotes.core.Task.Goal;

import java.util.List;

/** Все симбиоты мода. Новый симбиот добавляется одной записью в ALL. */
public final class SymbioteTypes {
    public static final List<Skill> DEFAULT_SKILLS = List.of(
            new Skill("strength", 3),
            new Skill("armor", 3),
            new Skill("agility", 3),
            new Skill("regeneration", 3),
            new Skill("tendrils", 3),
            new Skill("roar", 2));

    // Сумма наград (33) равна стоимости всех уровней (33): всё выполнил — всё прокачал.
    public static final List<Task> DEFAULT_TASKS = List.of(
            new Task("hunt", Goal.KILL_MONSTER, 1, 20, 2),
            new Task("feed", Goal.EAT_MEAT, 1, 16, 2),
            new Task("run", Goal.SPRINT, 1, 1000, 2),
            new Task("dig", Goal.MINE, 1, 128, 2),

            new Task("claws", Goal.KILL_BARE_HANDS, 2, 25, 3),
            new Task("enderman", Goal.KILL_ENDERMAN, 2, 8, 3),
            new Task("endure", Goal.TAKE_DAMAGE, 2, 150, 3),
            new Task("blaze", Goal.KILL_BLAZE, 2, 10, 3),

            new Task("massacre", Goal.KILL_MONSTER, 3, 150, 3),
            new Task("feast", Goal.EAT_MEAT, 3, 64, 3),
            new Task("skeleton", Goal.KILL_WITHER_SKELETON, 3, 12, 3),
            new Task("apex", Goal.KILL_BOSS, 3, 1, 4));

    /** Обычная форма: четыре опорных щупальца и способность «Щупальца». */
    public static final SymbioteType VENOM = new SymbioteType("venom", 0x23202B, DEFAULT_SKILLS, DEFAULT_TASKS, false, true);
    /** Гигантская форма: визуально крупнее, без опорных щупалец, сильнее удар рукой. */
    public static final SymbioteType VENOM_TITAN = new SymbioteType("venom_titan", 0x1C2233,
            DEFAULT_SKILLS.stream().filter(s -> !s.id().equals("tendrils")).toList(), DEFAULT_TASKS, true, false);

    public static final List<SymbioteType> ALL = List.of(VENOM, VENOM_TITAN);

    public static SymbioteType byId(String id) {
        return ALL.stream().filter(t -> t.id().equals(id)).findFirst().orElse(null);
    }

    private SymbioteTypes() {
    }
}
