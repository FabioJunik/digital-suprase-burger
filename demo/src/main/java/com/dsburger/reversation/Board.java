package com.dsburger.reversation;

import java.awt.*;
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

  public int getWidth() {
    return width;
  }

  public int getLength() {
    return length;
  }

  private void validateDimensions(int length, int width) {
    if (length < 10 || length > 25 || width < 5 || width > 20) {
      throw new ReservationException("Dimensões inválidas: comprimento (10-25), largura (5-20)");
    }
  }

  public Reservation addReservation(int people) {
    int tablesNeeded = (int) Math.ceil(people / 2.0);

    for (int row = 0; row < length; row++) {
      for (int col = 0; col <= width - tablesNeeded; col++) {
        if (isSpaceAvailable(row, col, tablesNeeded)) {
          List<Point> occupiedPositions = reserveSpace(row, col, tablesNeeded);
          String code = "R" + String.format("%02d", reservationCounter++);
          Reservation reservation = new Reservation(code, people);
          reservation.setPositions(occupiedPositions);
          reservations.add(reservation);
          return reservation;
        }
      }
    }
    return null;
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

  public boolean cancelReservation(String code) {
    Reservation toCancel = null;
    for (Reservation res : reservations) {
      if (res.getCode().equals(code)) {
        toCancel = res;
        break;
      }
    }

    if (toCancel == null) {
      return false;
    }

    freeReservationSpace(toCancel);
    reservations.remove(toCancel);
    return true;
  }


  public List<Reservation> getReservations() {
    return new ArrayList<>(reservations);
  }

  public boolean isTableOccupied(int row, int col) {
    return tableMap[row][col];
  }

  private List<Point> reserveSpace(int row, int startCol, int tablesNeeded) {
    List<Point> occupied = new ArrayList<>();

    // 1. Reserva as mesas principais (horizontal)
    for (int col = startCol; col < startCol + tablesNeeded; col++) {
      tableMap[row][col] = true;
      occupied.add(new Point(row, col));
    }

    // 2. Reserva espaços de circulação em TODOS os lados
    int left = startCol - 1;
    int right = startCol + tablesNeeded;
    int top = row - 1;
    int bottom = row + 1;

    // Laterais (esquerda e direita)
    if (left >= 0) {
      tableMap[row][left] = true;
      occupied.add(new Point(row, left));
    }
    if (right < width) {
      tableMap[row][right] = true;
      occupied.add(new Point(row, right));
    }

    // Acima e abaixo (incluindo diagonais)
    for (int col = Math.max(0, left); col <= Math.min(width - 1, right); col++) {
      if (top >= 0 && !tableMap[top][col]) {
        tableMap[top][col] = true;
        occupied.add(new Point(top, col));
      }
      if (bottom < length && !tableMap[bottom][col]) {
        tableMap[bottom][col] = true;
        occupied.add(new Point(bottom, col));
      }
    }

    return occupied;
  }

  private void freeReservationSpace(Reservation reservation) {
    for (Point position : reservation.getPositions()) {
      if (tableMap[position.x][position.y]) {
        // Verifica se nenhuma outra reserva está usando esta posição
        boolean usedByOther = false;
        for (Reservation otherRes : reservations) {
          if (otherRes != reservation &&
                  otherRes.getPositions().contains(position)) {
            usedByOther = true;
            break;
          }
        }

        if (!usedByOther) {
          tableMap[position.x][position.y] = false;
        }
      }
    }
  }

  private boolean isSpaceAvailable(int row, int startCol, int tablesNeeded) {
    int left = startCol - 1;
    int right = startCol + tablesNeeded;

    // Verifica mesas principais e área de circulação
    for (int col = Math.max(0, left); col <= Math.min(width - 1, right); col++) {
      // Linha atual
      if (col >= startCol && col < startCol + tablesNeeded && tableMap[row][col]) {
        return false;
      }

      // Linha acima
      if (row > 0 && tableMap[row-1][col]) return false;

      // Linha abaixo
      if (row < length - 1 && tableMap[row+1][col]) return false;
    }

    return true;
  }

  public String getReservationCode(int row, int col) {
    if (row < 0 || row >= length || col < 0 || col >= width) {
      return null;
    }

    for (Reservation res : reservations) {
      for (Point pos : res.getPositions()) {
        if (pos.x == row && pos.y == col) {
          return res.getCode();
        }
      }
    }

    return null;
  }

  public void clearAllReservations() {
    for (int row = 0; row < length; row++) {
      for (int col = 0; col < width; col++) {
        tableMap[row][col] = false;
      }
    }

    reservations.clear();

    reservationCounter = 1;
  }

  public boolean isMainTable(int row, int col) {
    for (Reservation res : reservations) {
      Point firstTable = res.getPositions().get(0);
      int tables = (int) Math.ceil(res.getPeople() / 2.0);

      // Verifica se é uma mesa principal (não é circulação)
      if (row == firstTable.x &&
              col >= firstTable.y &&
              col < firstTable.y + tables) {
        return true;
      }
    }
    return false;
  }

  public boolean isWalkway(int row, int col) {
    return tableMap[row][col] && !isMainTable(row, col);
  }
}