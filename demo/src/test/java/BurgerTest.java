import com.dsburger.burger.*;
import com.dsburger.exceptions.InvalidBurgerException;
import org.junit.jupiter.api.Test;

import com.dsburger.burger.Ingredient;
import com.dsburger.burger.SimpleBurger;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class BurgerTest {

  @Test
  void testSimpleBurgerStructure() {
    SimpleBurger burger = new SimpleBurger();
    List<Ingredient> items = burger.getItems();

    assertEquals(3, items.size());
    assertEquals(Ingredient.BREAD, items.get(0));
    assertEquals(Ingredient.MEAT, items.get(1));
    assertEquals(Ingredient.BREAD, items.get(2));
  }

  @Test
  void testIsBurgerOK() {
    SimpleBurger burger = new SimpleBurger();
    assertTrue(burger.isBurgerOK());
  }

  @Test
  void testGetName() {
    SimpleBurger burger = new SimpleBurger();
    assertEquals("SimpleBurger", burger.getName());
  }

  @Test
  void testAddThrowsException() {
    SimpleBurger burger = new SimpleBurger();
    assertThrows(InvalidBurgerException.class, () -> {
      burger.add(Ingredient.CHEESE);
    });
  }

  @Test
  void testRemoveItem() {
    Burger burger = new BigBurger(List.of(Ingredient.MEAT));

    burger.add(Ingredient.TOMATO);

    burger.remove(2);
    assertTrue(burger.isBurgerOK());
  }
}
