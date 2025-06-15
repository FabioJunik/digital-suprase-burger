package com.dsburger.burger;

import com.dsburger.exceptions.InvalidBurgerException;
import com.dsburger.exceptions.InvalidIngredientException;

import java.time.LocalDateTime;
import java.util.Collections;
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
    if (!canAddIngredient(item))
      throw new InvalidIngredientException();

    int middleIndex = layers.size() / 2;
    layers.add(middleIndex, item);
    layers.add(middleIndex + 2, item);
  }

  public List<Ingredient> getItems() {
    return new ArrayList<>(layers);
  }

  public List<Ingredient> getDistinctItems() {
    List<Ingredient> distinctItems = new ArrayList<>();
    for (Ingredient item : layers) {
      if (!distinctItems.contains(item)) {
        distinctItems.add(item);
      }
    }
    return distinctItems;
  }

  public List<Ingredient> getLayers() {
    return this.layers;
  }

  public int getCalories() {
    return 100;
  }

  public void replace(Ingredient oldItem, Ingredient newItem) throws InvalidIngredientException, InvalidBurgerException {

    if (oldItem == null || newItem == null) {
      throw new InvalidIngredientException("Ingredientes não podem ser nulos");
    }

    if (!layers.contains(oldItem)) {
      throw new InvalidIngredientException("Ingrediente " + oldItem + " não encontrado no hambúrguer");
    }

    // Validação específica para hambúrgueres vegetarianos
    if (this instanceof VeggieBurger && !newItem.isVegetarian()) {
      throw new InvalidIngredientException(newItem + " não é permitido em hambúrgueres vegetarianos");
    }

    // Substitui todas as ocorrências
    Collections.replaceAll(layers, oldItem, newItem);

    // Verifica se a operação deixou o hambúrguer válido
    if (!isBurgerOK()) {
      // Reverte a operação se for inválida
      Collections.replaceAll(layers, newItem, oldItem);
      throw new InvalidBurgerException(
          "Substituição viola as regras do hambúrguer");
    }
  }

  public void remove() throws InvalidBurgerException {
    if (layers.size() <= 3) {
      throw new InvalidBurgerException("Não é possível remover mais camadas - hambúrguer deve ter pelo menos 2 ingredientes");
    }

    int middleIndex = layers.size() / 2;
    layers.remove(middleIndex);

    if (!isBurgerOK()) {
      throw new InvalidBurgerException("Remoção viola as regras do hambúrguer");
    }
  }

  public void remove(int index) throws InvalidBurgerException, IndexOutOfBoundsException {
    if (index < 1 || index > layers.size()) {
      throw new IndexOutOfBoundsException(
              "Índice inválido. Deve estar entre 1 e " + layers.size()
      );
    }

    if (layers.size() <= 2) {
      throw new InvalidBurgerException(
              "Não é possível remover mais camadas - hambúrguer deve ter pelo menos 2 ingredientes"
      );
    }

    // Ajuste para índice base 0
    int adjustedIndex = index - 1;
    Ingredient removed = layers.remove(adjustedIndex);

    // Remove também o espelho, exceto se for o elemento do meio
    if (adjustedIndex != layers.size() / 2) {
      int mirrorIndex = layers.size() - adjustedIndex;
      if (mirrorIndex >= 0 && mirrorIndex < layers.size() &&
              layers.get(mirrorIndex) == removed) {
        layers.remove(mirrorIndex);
      }
    }

    if (!isBurgerOK()) {
      // Reverte a operação se deixar o hambúrguer inválido
      layers.add(adjustedIndex, removed);
      throw new InvalidBurgerException(
              "Remoção violaria as regras do hambúrguer"
      );
    }
  }

  public int removeAll(Ingredient ingredient) throws InvalidBurgerException {
    if (!layers.contains(ingredient)) {
      return 0;
    }

    if (ingredient == Ingredient.BREAD) {
      throw new InvalidBurgerException(
              "Não é possível remover todas as camadas de pão - hambúrguer ficaria inválido"
      );
    }

    List<Integer> indexesToRemove = new ArrayList<>();
    for (int i = 0; i < layers.size(); i++) {
      if (layers.get(i) == ingredient) {
        indexesToRemove.add(i);
      }
    }

    // Remove em ordem reversa para evitar problemas de índice
    Collections.reverse(indexesToRemove);
    int count = 0;
    for (int index : indexesToRemove) {
      layers.remove(index);
      count++;
    }

    if (!isBurgerOK()) {
      throw new InvalidBurgerException(
              "Remoção violaria as regras do hambúrguer"
      );
    }

    return count;
  }
  // Outros métodos (remove, etc.) serão implementados aqui.
}