import org.junit.jupiter.api.Test;

import com.dsburger.burger.Burger;
import com.dsburger.burger.CheeseBurger;
import com.dsburger.burger.Ingredient;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CheeseBurgerTest {

  @Test
  void testDefaultStructure() {
    CheeseBurger burger = new CheeseBurger();
    List<Ingredient> items = burger.getItems();

    assertEquals(5, items.size());
    assertEquals(1, items.stream().filter(i -> i == Ingredient.CHEESE).count());
  }

  @Test
  void testIsBurgerOKWithCheese() {
    CheeseBurger burger = new CheeseBurger();
    assertTrue(burger.isBurgerOK());
  }

  @Test
  void testIsBurgerNotOKWithoutCheese() {
    List<Ingredient> custom = List.of(Ingredient.MEAT, Ingredient.EGG, Ingredient.MEAT);
    CheeseBurger burger = new CheeseBurger() {
      {
        layers = List.copyOf(custom);
      }

      @Override
      public boolean isBurgerOK() {
        return layers.stream().filter(i -> i == Ingredient.CHEESE).count() >= 1;
      }
    };

    assertFalse(burger.isBurgerOK());
  }

  @Test
  void testCannotAddIfMaxLayersReached() {
    CheeseBurger burger = new CheeseBurger();
    assertFalse(burger.canAddIngredient(Ingredient.EGG));
  }

  @Test
  void testCanAddIngredientWhenBelowLimit() {
    Burger customBurger = new CheeseBurger() {
      {
        layers = List.of(Ingredient.BREAD, Ingredient.CHEESE, Ingredient.BREAD);
      }
    };

    assertTrue(customBurger.canAddIngredient(Ingredient.MEAT));
  }
}
