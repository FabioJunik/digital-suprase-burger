package com.dsburger.burger;

import com.dsburger.exceptions.InvalidBurgerException;

import java.util.List;

public class SimpleBurger extends Burger {
  public SimpleBurger() {
    super(List.of(Ingredient.MEAT));
  }

  @Override
  public boolean isBurgerOK() {
    return layers.size() == 3 &&
        layers.get(0) == Ingredient.BREAD &&
        layers.get(1) == Ingredient.MEAT;
  }

  @Override
  public boolean canAddIngredient(Ingredient ingredient) {
    return false;
  }

  @Override
  public void add(Ingredient item) {
    throw new InvalidBurgerException("SimpleBurger  não pode ser modificado");
  }
}