package org.example.wudu.wdCookingPot.item.recipe;

import lombok.Getter;

public enum RecipeType {
    SUM("SUM"),
    SAME("SAME");

    private final String value;

    @Override
    public String toString() {
        return value;
    }

    RecipeType(String value) {
        this.value = value;
    }
}
