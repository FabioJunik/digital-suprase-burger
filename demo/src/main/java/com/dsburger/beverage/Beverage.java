package com.dsburger.beverage;

public abstract class Beverage {
  protected String name;
  protected int volume; // em centilitros (cl)

  public Beverage(String name, int volume) {
    this.name = name;
    this.volume = volume;
  }

  public String getName() {
    return name;
  }

  public int getVolume() {
    return volume;
  }

  public String getFlavor() {
    return "";
  }

  public abstract String toString();
}