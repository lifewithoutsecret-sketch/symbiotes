package com.symbiotes.core;

/** Ветка прокачки. Цена уровня N равна N очкам. */
public record Skill(String id, int maxLevel) {
    public int totalCost() {
        return maxLevel * (maxLevel + 1) / 2;
    }
}
