package com.dsburger.burger;

import com.dsburger.exceptions.InvalidBurgerException;
import com.dsburger.exceptions.InvalidIngredientException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

public abstract class Burger {
  protected List<Ingredient> layers;
  protected LocalDateTime creationTime;

  // Construtor padrão: pão + carne
  public Burger() {
    this.layers = new ArrayList<>();
    this.layers.add(Ingredient.BREAD);
    this.layers.add(Ingredient.MEAT);
    this.layers.add(Ingredient.BREAD);
    this.creationTime = LocalDateTime.now();
  }

  // Construtor com ingredientes personalizados
  public Burger(List<Ingredient> ingredients) {
    this.layers = new ArrayList<>(ingredients);

    layers.add(0, Ingredient.BREAD);
    layers.add(Ingredient.BREAD);

    if (!isBurgerOK()) {
      throw new InvalidBurgerException();
    }
  }

  public String getName() {
    return this.getClass().getSimpleName();
  }

  public boolean isBurgerOK() {
    // Verifica se o número de camadas é ímpar e maior que 2
    if (layers.size() < 3 || layers.size() % 2 == 0) {
      return false;
    }

    // Verifica se as camadas estão em espelho
    for (int i = 0; i < layers.size() / 2; i++) {
      if (!layers.get(i).equals(layers.get(layers.size() - 1 - i))) {
        return false;
      }
    }

    // Verifica se não há duplicados seguidos
    for (int i = 1; i < layers.size(); i++) {
      if (layers.get(i).equals(layers.get(i - 1))) {
        return false;
      }
    }

    return true;
  }

  public abstract boolean canAddIngredient(Ingredient ingredient);

  // Métodos comuns
  public void add(Ingredient item) {
    if (!canAddIngredient(item)) throw new InvalidIngredientException();

    int middleIndex = layers.size() / 2;
    layers.add(middleIndex, item);
    layers.add(middleIndex + 2, item);
  }

  public List<Ingredient> getItems() {
    return new ArrayList<>(layers);
  }

  public List<Ingredient> getLayers() {
    return this.layers;
  }

  public int getCalories() {
    return 100;
  }
  // Outros métodos (remove, replace, etc.) serão implementados aqui.
}