import org.example.*;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

public class RestaurantTest {

    @Test
    void testHotDishPrice() {
        Dish steak = new HotDish("Стейк", 300, "65 °C");
        assertEquals(530.0, steak.calcPrice());
    }

    @Test
    void testDrinkPrice() {
        Dish mors = new Drink("Морс", 400, "400 мл");
        assertEquals(100.0, mors.calcPrice());
    }

    @Test
    void testDessertPrice() {
        Dish cheesecake = new Dessert("Чизкейк", 150, "");
        assertEquals(375.0, cheesecake.calcPrice());
    }

    @Test
    void testHotDishPackagePrice() {
        Packable steak = new HotDish("Стейк", 300, "65 °C");
        assertEquals(115.0, steak.calcPricePackage());
    }

    @Test
    void testCutleryPackagePrice() {
        Packable cutlerySet = new Cutlery(3);
        assertEquals(45.0, cutlerySet.calcPricePackage());
    }

    @Test
    void testDishesSortingOrder() {
        Dish steak = new HotDish("Стейк", 300, "65 °C");
        Dish mors = new Drink("Морс", 400, "400 мл");
        Dish cheesecake = new Dessert("Чизкейк", 150, "");

        Dish[] menu = {steak, mors, cheesecake};
        Arrays.sort(menu);

        assertEquals("Морс", menu[0].getName());
        assertEquals("Чизкейк", menu[1].getName());
        assertEquals("Стейк", menu[2].getName());
    }

    @Test
    void testTotalPackageSum() {
        Packable[] items = {
                new HotDish("Стейк", 300, ""),
                new Drink("Морс", 400, ""),
                new Cutlery(3)
        };
        double total = 0;
        for (Packable item : items) {
            total += item.calcPricePackage();
        }
        assertEquals(185.0, total);
    }

    @Test
    void testDessertPackagingRestriction() {
        Dish cheesecake = new Dessert("Чизкейк", 150, "");
        assertFalse(cheesecake instanceof Packable);
    }
}

