package com.symbiotes.core;

import java.util.List;

/** Описание симбиота. color — цвет костюма и жидкости в колбе. */
public record SymbioteType(String id, int color, List<Skill> skills, List<Task> tasks,
                           boolean titan, boolean tendrilWalk) {
    public SymbioteType(String id, int color, List<Skill> skills, List<Task> tasks) {
        this(id, color, skills, tasks, false, true);
    }
    public Skill skill(String skillId) {
        return skills.stream().filter(s -> s.id().equals(skillId)).findFirst().orElse(null);
    }
}
