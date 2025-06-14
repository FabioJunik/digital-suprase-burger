package com.dsburger.reversation;

import java.util.ArrayList;
import java.util.List;
import com.dsburger.beverage.Beverage;
import com.dsburger.burger.Burger;

public class RestManager {
  private List<Burger> burgers = new ArrayList<>();
  private CircularList<Beverage> beverages;
  private Board board;

  public RestManager(int boardLength, int boardWidth) {
    this.board = new Board(boardLength, boardWidth);
    this.beverages = new CircularList<>(10); // Capacidade do tapete circular
  }

  public void addBurger(Burger burger) {
    burgers.add(burger);
  }

  public Burger serveBurger() {
    return burgers.isEmpty() ? null : burgers.remove(0);
  }

  public void addBeverage(Beverage beverage) {
    beverages.add(beverage);
  }

  public Beverage serveBeverage() {
    return beverages.remove();
  }

  // Getters
  public List<Burger> getBurgers() {
    return new ArrayList<>(burgers);
  }

  public Board getBoard() {
    return board;
  }
}