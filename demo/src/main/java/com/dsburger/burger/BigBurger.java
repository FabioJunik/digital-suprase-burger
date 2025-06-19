package com.dsburger.burger;

import java.util.List;

public class BigBurger extends Burger {
  public  BigBurger(List<Ingredient> ingredients) {
    super(ingredients);
  }

  @Override
  public boolean canAddIngredient(Ingredient ingredient) {
    return true;
  }
}