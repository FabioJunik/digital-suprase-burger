import org.junit.jupiter.api.Test;
import com.dsburger.reversation.CircularList;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class CircularListTest {

  @Test
  public void testAddAndGetAll() {
    CircularList<String> list = new CircularList<>(3);
    list.add("Coke");
    list.add("Fanta");

    List<String> all = list.getAll();
    assertEquals(2, all.size());
    assertEquals("Coke", all.get(0));
    assertEquals("Fanta", all.get(1));
  }

  @Test
  public void testRemove() {
    CircularList<String> list = new CircularList<>(2);
    list.add("Sprite");
    list.add("Pepsi");

    String removed = list.remove();
    assertEquals("Sprite", removed);
    assertEquals(1, list.getAll().size());

    removed = list.remove();
    assertEquals("Pepsi", removed);

    assertNull(list.remove());
  }

  @Test
  public void testMaxSizeExceeded() {
    CircularList<String> list = new CircularList<>(2);
    list.add("7Up");
    list.add("Water");

    Exception exception = assertThrows(IllegalStateException.class, () -> {
      list.add("Juice");
    });

    assertEquals("Lista cheia!", exception.getMessage());
  }
}
