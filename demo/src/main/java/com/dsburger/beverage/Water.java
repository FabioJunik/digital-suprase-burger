package com.dsburger.beverage;

public class Water extends Beverage {
  public Water() {
    super("Water", 100); // 100cl
  }

  @Override
  public String toString() {
    return "Água é vida. " + volume + "cl de natureza pura.";
  }
}