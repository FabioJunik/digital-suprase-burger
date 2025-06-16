import org.junit.jupiter.api.Test;
import com.dsburger.reversation.Reservation;
import static org.junit.jupiter.api.Assertions.*;

public class ReservationTest {

  @Test
  public void testReservationCreation() {
    String code = "R01";
    int people = 4;

    Reservation reservation = new Reservation(code, people);

    assertNotNull(reservation);
    assertEquals(code, reservation.getCode());
    assertEquals(people, reservation.getPeople());
  }
}
