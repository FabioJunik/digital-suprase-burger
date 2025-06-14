package com.dsburger.reversation;

import java.time.LocalDateTime;

public class Reservation {
  private String code; // Ex: "R01"
  private LocalDateTime creationTime;
  private int people;

  public Reservation(String code, int people) {
    this.code = code;
    this.people = people;
    this.creationTime = LocalDateTime.now();
  }

  public String getCode() {
    return code;
  }

  public int getPeople() {
    return people;
  }
}