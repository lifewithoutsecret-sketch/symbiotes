package com.symbiotes.core;

/** Задание: что делать (goal), сколько (target), на какой ступени и сколько очков даёт. */
public record Task(String id, Goal goal, int tier, int target, int reward) {
    public enum Goal {
        KILL_MONSTER, KILL_BARE_HANDS, KILL_ENDERMAN, KILL_BLAZE, KILL_WITHER_SKELETON, KILL_BOSS,
        KILL_WARDEN, KILL_ELDER, KILL_RAVAGER, KILL_ANIMAL,
        EAT_MEAT, SPRINT, MINE, TAKE_DAMAGE
    }
}
