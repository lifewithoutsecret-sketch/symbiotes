package com.symbiotes.core;

import com.symbiotes.core.Task.Goal;

import java.util.List;
import java.util.stream.Stream;

/** Все симбиоты мода. Новый симбиот добавляется одной записью в ALL. */
public final class SymbioteTypes {
    public static final List<Skill> DEFAULT_SKILLS = List.of(
            new Skill("strength", 3),
            new Skill("armor", 3),
            new Skill("agility", 3),
            new Skill("regeneration", 3),
            new Skill("tendrils", 3),
            new Skill("roar", 2),
            new Skill("weapon", 3));

    // Сумма наград равна стоимости всех уровней: всё выполнил — всё прокачал.
    public static final List<Task> DEFAULT_TASKS = List.of(
            new Task("hunt", Goal.KILL_MONSTER, 1, 20, 2),
            new Task("feed", Goal.EAT_MEAT, 1, 16, 2),
            new Task("run", Goal.SPRINT, 1, 1000, 2),
            new Task("dig", Goal.MINE, 1, 128, 2),
            new Task("prey", Goal.KILL_ANIMAL, 1, 20, 3),

            new Task("claws", Goal.KILL_BARE_HANDS, 2, 25, 3),
            new Task("enderman", Goal.KILL_ENDERMAN, 2, 8, 3),
            new Task("endure", Goal.TAKE_DAMAGE, 2, 150, 3),
            new Task("blaze", Goal.KILL_BLAZE, 2, 10, 3),
            new Task("herd", Goal.KILL_ANIMAL, 2, 60, 3),

            new Task("massacre", Goal.KILL_MONSTER, 3, 150, 3),
            new Task("feast", Goal.EAT_MEAT, 3, 64, 3),
            new Task("skeleton", Goal.KILL_WITHER_SKELETON, 3, 12, 3),
            new Task("apex", Goal.KILL_BOSS, 3, 1, 4));

    // У Громилы нет щупалец, зато есть пять своих способностей и три своих задания.
    public static final List<Skill> TITAN_SKILLS = List.of(
            new Skill("strength", 3),
            new Skill("armor", 3),
            new Skill("agility", 3),
            new Skill("regeneration", 3),
            new Skill("roar", 2),
            new Skill("weapon", 3),
            new Skill("slam", 3),
            new Skill("spikes", 2),
            new Skill("charge", 2),
            new Skill("shield", 2),
            new Skill("devour", 2));

    public static final List<Task> TITAN_TASKS = Stream.concat(DEFAULT_TASKS.stream(), Stream.of(
            new Task("warden", Goal.KILL_WARDEN, 4, 1, 5),
            new Task("elder", Goal.KILL_ELDER, 4, 1, 3),
            new Task("ravager", Goal.KILL_RAVAGER, 4, 3, 4))).toList();

    public static final SymbioteType VENOM = new SymbioteType("venom", 0x23202B, DEFAULT_SKILLS, DEFAULT_TASKS, false);
    public static final SymbioteType VENOM_TITAN = new SymbioteType("venom_titan", 0x1F253A, TITAN_SKILLS, TITAN_TASKS, true);

    public static final List<SymbioteType> ALL = List.of(VENOM, VENOM_TITAN);

    public static SymbioteType byId(String id) {
        return ALL.stream().filter(t -> t.id().equals(id)).findFirst().orElse(null);
    }

    private SymbioteTypes() {
    }
}
