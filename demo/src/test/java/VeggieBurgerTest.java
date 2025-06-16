import org.junit.jupiter.api.Test;

import com.dsburger.burger.Ingredient;
import com.dsburger.burger.VeggieBurger;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class VeggieBurgerTest {

  @Test
  void testVeggieBurgerStructure() {
    VeggieBurger burger = new VeggieBurger();
    List<Ingredient> items = burger.getItems();

    assertEquals(3, items.size());
    assertEquals(Ingredient.BREAD, items.get(0));
    assertEquals(Ingredient.TOFU, items.get(1));
    assertEquals(Ingredient.BREAD, items.get(2));
  }

  @Test
  void testIsBurgerOK() {
    VeggieBurger burger = new VeggieBurger();
    assertTrue(burger.isBurgerOK());
  }

  @Test
  void testCanAddIngredient() {
    VeggieBurger burger = new VeggieBurger();

    assertTrue(burger.canAddIngredient(Ingredient.TOFU));
    assertFalse(burger.canAddIngredient(Ingredient.MEAT));
  }

  @Test
  void testAddVegetarianIngredient() {
    VeggieBurger burger = new VeggieBurger();
    burger.add(Ingredient.TOMATO);

    List<Ingredient> items = burger.getItems();
    assertEquals(5, items.size());
    assertEquals(Ingredient.TOMATO, items.get(2));
  }

  @Test
  void testAddNonVegetarianIngredientNotAdded() {
    VeggieBurger burger = new VeggieBurger();
    burger.add(Ingredient.MEAT);

    List<Ingredient> items = burger.getItems();
    assertEquals(3, items.size());
    assertFalse(items.contains(Ingredient.MEAT));
  }
}
