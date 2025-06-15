import com.dsburger.exceptions.InvalidBurgerException;
import org.junit.jupiter.api.Test;

import com.dsburger.burger.BigBurger;
import com.dsburger.burger.Ingredient;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BigBurgerTest {

  @Test
  void testValidBigBurger() {
    List<Ingredient> ingredients = List.of(
        Ingredient.MEAT, Ingredient.TOMATO, Ingredient.CHEESE, Ingredient.TOMATO, Ingredient.MEAT);
    BigBurger burger = new BigBurger(ingredients);

    assertTrue(burger.isBurgerOK());
  }

  @Test
  void testInvalidBigBurgerDueToNoSymmetry() {
    List<Ingredient> ingredients = List.of(
        Ingredient.MEAT, Ingredient.TOMATO, Ingredient.CHEESE, Ingredient.MEAT, Ingredient.TOMATO);
    assertThrows(InvalidBurgerException .class, () -> new BigBurger(ingredients));
  }

  @Test
  void testInvalidBigBurgerDueToConsecutiveDuplicates() {
    List<Ingredient> ingredients = List.of(
        Ingredient.CHEESE, Ingredient.CHEESE, Ingredient.MEAT, Ingredient.CHEESE, Ingredient.CHEESE);
    assertThrows(InvalidBurgerException .class, () -> new BigBurger(ingredients));
  }

  @Test
  void testAddAnyIngredient() {
    List<Ingredient> ingredients = List.of(Ingredient.TOFU);
    BigBurger burger = new BigBurger(ingredients);

    burger.add(Ingredient.MEAT);
    List<Ingredient> items = burger.getItems();

    assertTrue(items.contains(Ingredient.MEAT));
    assertEquals(5, items.size());
  }

  @Test
  void testCanAddAnyIngredient() {
    BigBurger burger = new BigBurger(List.of(Ingredient.TOFU));
    assertTrue(burger.canAddIngredient(Ingredient.CHEESE));
    assertTrue(burger.canAddIngredient(Ingredient.MEAT));
  }
}
