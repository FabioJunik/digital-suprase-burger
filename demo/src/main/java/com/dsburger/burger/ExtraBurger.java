package com.dsburger.burger;

import java.util.List;

public class ExtraBurger extends Burger {

  public ExtraBurger() {
    super(List.of(Ingredient.MEAT));
  }

  @Override
  public void add(Ingredient item) {
    int middleIndex = (int) layers.size() / 2;

    layers.add(middleIndex, item);
    layers.add(middleIndex + 1, item);
    layers.add(middleIndex + 3, item);
    layers.add(middleIndex + 4, item);
  }

  @Override
  public boolean isBurgerOK() {
    if (layers.size() == 3)
      return true;


    int middleIndex = (int) layers.size() / 2;
    System.out.println(layers);
    System.out.println(middleIndex);

    for (int i = 1; i < layers.size() - 1; i += 2) {
      System.out.println("ITEM FORA :"+layers.get(i));
      if (i < middleIndex && (layers.get(i) != layers.get(i + 1)) || (i > middleIndex && layers.get(i) != layers.get(i - 1))) {
        System.out.println("ITEM DENTRO :"+layers.get(i));
        return false;
      }
    }
    return true;
  }

  private int getMiddleIndex () {
    return (int) layers.size() / 2;
  }

  @Override
  public boolean canAddIngredient(Ingredient ingredient) {
    return true;
  }
}