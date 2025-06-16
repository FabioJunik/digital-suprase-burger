import com.dsburger.reversation.ReservationException;
import org.junit.jupiter.api.Test;

import com.dsburger.reversation.Board;
import com.dsburger.reversation.Reservation;

import static org.junit.jupiter.api.Assertions.*;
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
    Reservation reservation = board.addReservationHorizontal(4);
    assertNotNull(reservation);
    assertEquals("R01", reservation.getCode());
    assertEquals(4, reservation.getPeople());

    List<Reservation> reservations = board.getReservations();
    assertEquals(1, reservations.size());
  }

  @Test
  public void testAddMultipleReservations() {
    Board board = new Board(10, 10);
    board.addReservationHorizontal(4);
    board.addReservationHorizontal(2);
    board.addReservationHorizontal(1);

    List<Reservation> reservations = board.getReservations();
    assertEquals(3, reservations.size());
    assertEquals("R01", reservations.get(0).getCode());
    assertEquals("R03", reservations.get(2).getCode());
  }

  @Test
  public void testCancelReservation() {
    Board board = new Board(10, 10);
    Reservation r = board.addReservationHorizontal(2); // R01
    assertNotNull(r);
    board.cancelReservation(r.getCode());

    List<Reservation> reservations = board.getReservations();
    assertEquals(0, reservations.size());
  }

  @Test
  public void testAddReservationWhenFull() {
    Board board = new Board(10, 10);
    board.addReservationHorizontal(2);
    Reservation second = board.addReservationHorizontal(21);
    assertNull(second);
  }
}
