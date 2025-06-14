package com.dsburger.reversation;

import java.util.ArrayList;
import java.util.List;

public class Board {
  private int length;
  private int width;
  private boolean[][] tableMap; // true = ocupada, false = livre
  private List<Reservation> reservations = new ArrayList<>();
  private int reservationCounter = 1;

  public Board(int length, int width) {
    validateDimensions(length, width);
    this.length = length;
    this.width = width;
    this.tableMap = new boolean[length][width];
  }

  private void validateDimensions(int length, int width) {
    if (length < 10 || length > 25 || width < 5 || width > 20) {
      throw new ReservationException("Dimensões inválidas: comprimento (10-25), largura (5-20)");
    }
  }

  public Reservation addReservationHorizontal(int people) {
    int tablesNeeded = (int) Math.ceil(people / 2.0); // Cada mesa = 2 pessoas
    for (int row = 0; row < length; row++) {
      for (int col = 0; col <= width - tablesNeeded; col++) {
        if (isSpaceFree(row, col, tablesNeeded, true)) {
          reserveTables(row, col, tablesNeeded, true);
          String code = "R" + String.format("%02d", reservationCounter++);
          Reservation res = new Reservation(code, people);
          reservations.add(res);
          return res;
        }
      }
    }
    return null; // Sem espaço disponível
  }

  private boolean isSpaceFree(int row, int col, int tablesNeeded, boolean horizontal) {
    // Verifica se há mesas contíguas livres + espaço ao redor
    for (int i = 0; i < tablesNeeded; i++) {
      int currentRow = horizontal ? row : row + i;
      int currentCol = horizontal ? col + i : col;
      if (currentRow >= length || currentCol >= width || tableMap[currentRow][currentCol]) {
        return false;
      }
    }
    return true;
  }

  private void reserveTables(int row, int col, int tablesNeeded, boolean horizontal) {
    for (int i = 0; i < tablesNeeded; i++) {
      int currentRow = horizontal ? row : row + i;
      int currentCol = horizontal ? col + i : col;
      tableMap[currentRow][currentCol] = true;
    }
  }

  public void cancelReservation(String code) {
    reservations.removeIf(res -> res.getCode().equals(code));
  }

  public List<Reservation> getReservations() {
    return new ArrayList<>(reservations);
  }
}