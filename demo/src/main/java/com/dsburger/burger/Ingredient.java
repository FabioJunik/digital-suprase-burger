package com.dsburger.burger;

public enum Ingredient {
  BREAD, MEAT, CHEESE, TOMATO, TOFU, MUSHROOMS, EGG, FISH, KETCHUP, VEGETABLE, LETTUCE;

  public boolean isVegetarian() {
    return this != MEAT && this != CHEESE && this != FISH && this != EGG && this != KETCHUP;
  }
}
