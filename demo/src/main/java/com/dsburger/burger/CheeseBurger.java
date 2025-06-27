package com.dsburger.burger;

import java.util.List;

public class CheeseBurger extends Burger {
  private static final int MAX_LAYERS = 5;

  public CheeseBurger() {
    super(List.of(Ingredient.MEAT, Ingredient.CHEESE, Ingredient.MEAT));
  }

  @Override
  public boolean isBurgerOK() {
    return super.isBurgerOK() && layers.stream().filter(i -> i == Ingredient.CHEESE).count() >= 1 &&
        layers.size() <= MAX_LAYERS;
  }

  @Override
  public boolean canAddIngredient(Ingredient ingredient) {
    return layers.size() < MAX_LAYERS;
  }
}