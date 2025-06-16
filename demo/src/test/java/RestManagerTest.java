import com.dsburger.burger.Burger;
import com.dsburger.burger.SimpleBurger;
import com.dsburger.reversation.Board;
import com.dsburger.reversation.RestManager;
import com.dsburger.beverage.Beverage;
import com.dsburger.beverage.Juice;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RestManagerTest {

  @Test
  public void testAddAndServeBurger() {
    RestManager manager = new RestManager(15, 10);
    Burger burger1 = new SimpleBurger();
    Burger burger2 = new SimpleBurger();

    manager.addBurger(burger1);
    manager.addBurger(burger2);

    assertEquals(2, manager.getBurgers().size());

    Burger served = manager.serveBurger();
    assertEquals("SimpleBurger", served.getName());

    assertEquals(1, manager.getBurgers().size());
  }

  @Test
  public void testServeBurgerWhenEmpty() {
    RestManager manager = new RestManager(15, 10);
    assertNull(manager.serveBurger());
  }

  @Test
  public void testAddAndServeBeverage() {
    RestManager manager = new RestManager(15, 10);
    Beverage juice = new Juice();

    manager.addBeverage(juice);

    Beverage served = manager.serveBeverage();
    assertEquals("Juice", served.getName());
  }

  @Test
  public void testServeBeverageWhenEmpty() {
    RestManager manager = new RestManager(15, 10);
    assertNull(manager.serveBeverage());
  }

  @Test
  public void testGetBoard() {
    RestManager manager = new RestManager(12, 6);
    Board board = manager.getBoard();
    assertNotNull(board);

    var res = board.addReservationHorizontal(4);
    assertNotNull(res);
  }
}
