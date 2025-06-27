import org.junit.jupiter.api.Test;

import com.dsburger.burger.ExtraBurger;
import com.dsburger.burger.Ingredient;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ExtraBurgerTest {

  @Test
  void testDefaultStructure() {
    ExtraBurger burger = new ExtraBurger();
    List<Ingredient> items = burger.getItems();

    assertEquals(3, items.size());
    assertEquals(Ingredient.BREAD, items.get(0));
    assertEquals(Ingredient.MEAT, items.get(1));
    assertEquals(Ingredient.BREAD, items.get(2));
  }

  @Test
  void testAddIngredientDuplicated() {
    ExtraBurger burger = new ExtraBurger();
    burger.add(Ingredient.CHEESE);

    List<Ingredient> items = burger.getItems();
    assertEquals(7, items.size());

    assertEquals(Ingredient.CHEESE, items.get(1));
    assertEquals(Ingredient.CHEESE, items.get(2));
  }

  @Test
  void testIsBurgerOKWithProperDuplication() {
    ExtraBurger burger = new ExtraBurger();
    burger.add(Ingredient.CHEESE);
    burger.add(Ingredient.TOMATO);

    assertEquals(
            burger.getItems(),
            List.of(Ingredient.BREAD, Ingredient.CHEESE, Ingredient.CHEESE, Ingredient.TOMATO, Ingredient.TOMATO, Ingredient.MEAT,  Ingredient.TOMATO, Ingredient.TOMATO, Ingredient.CHEESE, Ingredient.CHEESE, Ingredient.BREAD));
    assertTrue(burger.isBurgerOK());
  }

  @Test
  void testCanAddIngredientAlwaysTrue() {
    ExtraBurger burger = new ExtraBurger();

    assertTrue(burger.canAddIngredient(Ingredient.TOFU));
    assertTrue(burger.canAddIngredient(Ingredient.MEAT));
  }
}
