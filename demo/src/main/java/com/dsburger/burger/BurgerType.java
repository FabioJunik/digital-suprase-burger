package com.dsburger.burger;


import java.util.List;
import java.util.function.Supplier;

public enum BurgerType {
    SIMPLE("SimpleBurger", SimpleBurger::new),
    CHEESE("CheeseBurger", CheeseBurger::new),
    VEGGIE("VeggieBurger", VeggieBurger::new),
    BIG("BigBurger", () -> new BigBurger(List.of(Ingredient.MEAT))),
    EXTRA("ExtraBurger", ExtraBurger::new);

    private final String name;
    private final Supplier<Burger> constructor;

    BurgerType(String name, Supplier<Burger> constructor) {
        this.name = name;
        this.constructor = constructor;
    }

    public Burger createBurger() {
        return constructor.get();
    }

    @Override
    public String toString() {
        return name;
    }
}