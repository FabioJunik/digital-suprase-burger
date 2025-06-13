package com.dsburger.burger;

import java.util.List;

public class VeggieBurger extends Burger {
  public VeggieBurger() {
    super(List.of(Ingredient.TOFU));
  }

  @Override
  public boolean isBurgerOK() {
    return super.isBurgerOK() &&
        layers.stream().allMatch(Ingredient::isVegetarian);
  }

  @Override
  public boolean canAddIngredient(Ingredient ingredient) {
    return ingredient.isVegetarian();
  }
}