package com.dsburger.reversation;

import java.awt.*;
import java.util.List;
import java.time.LocalDateTime;

public class Reservation {
  private final String code;
  private final String clientName;
  private final int people;
  private final LocalDateTime creationTime;
  private List<Point> positions;

  public Reservation(String code, int people) {
    this(code, "Cliente " + code, people);
  }

  public Reservation(String code, String clientName, int people) {
    this.code = code;
    this.clientName = clientName;
    this.people = Math.max(1, people);
    this.creationTime = LocalDateTime.now();
  }

  // Getters
  public String getCode() { return code; }
  public int getPeople() { return people; }
  public String getClientName() { return clientName; }
  public LocalDateTime getCreationTime() { return creationTime; }

  public void setPositions(List<Point> positions) {
    this.positions = positions;
  }

  public List<Point> getPositions() {
    return positions;
  }

  @Override
  public String toString() {
    return String.format("%s | %s | %d pessoas | %s",
            code, clientName, people, creationTime);
  }
}