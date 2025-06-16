package com.dsburger.beverage;

public class Juice extends Beverage {
  private static int juiceCount = 0; // Contador para a sequência Laranja-Laranja-Limão
  private String flavor; // "Laranja" ou "Limão"

  public Juice() {
    super("Juice", 33); // 33cl
    this.flavor = getNextFlavor();
  }

  private String getNextFlavor() {
    juiceCount++;
    return (juiceCount % 3 == 0) ? "Limão" : "Laranja"; // Sequência AAB
  }

  @Override
  public String toString() {
    return "Sumo de " + flavor + " natural.";
  }

  @Override
  public  String getFlavor() {
    return flavor;
  }
}