package com.dsburger.beverage;

public class Soda extends Beverage {
  private String flavor; // "Laranja" ou "Limão"
  private boolean isDiet;

  public Soda(String flavor, boolean isDiet) {
    super("Soda", 50); // 50cl
    this.flavor = flavor;
    this.isDiet = isDiet;
  }

  public boolean isDiet() {
    return isDiet;
  }

  @Override
  public String toString() {
    return "Refrigerante de " + flavor + (isDiet ? " sem açúcar." : ".");
  }

  @Override
  public  String getFlavor() {
    return flavor;
  }
}