package com.dsburger.beverage;

public enum BeverageType {
    WATER("Água"),
    SODA("Refrigerante"),
    JUICE("Sumo");

    private final String displayName;

    BeverageType(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}