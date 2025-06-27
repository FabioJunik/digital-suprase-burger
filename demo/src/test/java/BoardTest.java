import com.dsburger.reversation.ReservationException;
import org.junit.jupiter.api.Test;

import com.dsburger.reversation.Board;
import com.dsburger.reversation.Reservation;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.*;
import java.util.List;

public class BoardTest {

  @Test
  public void testValidBoardInitialization() {
    Board board = new Board(15, 10);
    assertNotNull(board);
  }

  @Test
  public void testInvalidBoardDimensions() {
    assertThrows(ReservationException.class, () -> new Board(9, 10));
    assertThrows(ReservationException.class, () -> new Board(26, 10));
    assertThrows(ReservationException.class, () -> new Board(15, 4));
    assertThrows(ReservationException.class, () -> new Board(15, 21));
  }

  @Test
  public void testAddReservationSuccess() {
    Board board = new Board(10, 10);
    Reservation reservation = board.addReservation(4);
    assertNotNull(reservation);
    assertEquals("R01", reservation.getCode());
    assertEquals(4, reservation.getPeople());

    List<Reservation> reservations = board.getReservations();
    assertEquals(1, reservations.size());
  }

  @Test
  public void testAddMultipleReservations() {
    Board board = new Board(10, 10);
    board.addReservation(4);
    board.addReservation(2);
    board.addReservation(1);

    List<Reservation> reservations = board.getReservations();
    assertEquals(3, reservations.size());
    assertEquals("R01", reservations.get(0).getCode());
    assertEquals("R03", reservations.get(2).getCode());
  }

  @Test
  public void testCancelReservation() {
    Board board = new Board(15, 10);
    Reservation res = board.addReservation(4); // 2 mesas

    assertNotNull(res);
    assertFalse(board.getReservations().isEmpty());
    assertTrue(board.cancelReservation(res.getCode()));
    assertTrue(board.getReservations().isEmpty());

    for (Point pos : res.getPositions()) {
      assertFalse(board.isTableOccupied(pos.x, pos.y));
    }
  }

  @Test
  public void testCancelNonexistentReservation() {
    Board board = new Board(15, 10);
    assertFalse(board.cancelReservation("R99"));
  }

  @Test
  public void testCancelDoesNotAffectOtherReservations() {
    Board board = new Board(15, 10);

    Reservation res1 = board.addReservation(4);
    Reservation res2 = board.addReservation(2);

    board.cancelReservation(res1.getCode());

    assertTrue(board.getReservations().contains(res2));
    for (Point pos : res2.getPositions()) {
      assertTrue(board.isTableOccupied(pos.x, pos.y));
    }
  }

  @Test
  public void testAddReservationWhenFull() {
    Board board = new Board(10, 10);
    board.addReservation(2);
    Reservation second = board.addReservation(21);
    assertNull(second);
  }

  @Test
  public void testClearAllReservations() {
    Board board = new Board(15, 10);

    // Adiciona várias reservas
    board.addReservation(4);
    board.addReservation(2);
    board.addReservation(6);

    // Verifica que há reservas
    assertFalse(board.getReservations().isEmpty());

    // Limpa todas
    board.clearAllReservations();

    assertTrue(board.getReservations().isEmpty());

    for (int row = 0; row < board.getLength(); row++) {
      for (int col = 0; col < board.getWidth(); col++) {
        assertFalse(board.isTableOccupied(row, col));
      }
    }
  }

  @Test
  public void testClearEmptyBoard() {
    Board board = new Board(15, 10);

    assertDoesNotThrow(board::clearAllReservations);
    assertTrue(board.getReservations().isEmpty());
  }
}
