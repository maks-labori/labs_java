import org.example.*;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;


public class GoodTest {
    @Test
    void testEqualsAndHashCodeSuccess() {
        Good good1 = new Good("Периферия", "Logitech", "Мышь M330", 1890);
        Good good2 = new Good("Разное", "Logitech", "Мышь M330", 5000);
        assertEquals(good1, good2);
        assertEquals(good1.hashCode(), good2.hashCode());
    }

    @Test
    void testEqualsDifferentSupplierOrTitle() {
        Good good1 = new Good("Периферия", "Logitech", "Мышь M330", 1890);
        Good good2 = new Good("Периферия", "Razer", "Мышь M330", 1890);
        Good good3 = new Good("Периферия", "Logitech", "Клавиатура K380", 1890);
        assertNotEquals(good1, good2);
        assertNotEquals(good1, good3);
    }

    @Test
    void testToStringFormat() {
        Good good = new Good("Периферия", "Logitech", "Мышь M330", 1890);
        assertEquals("Logitech - Мышь M330", good.toString());
    }

    @Test
    void testPriceComparator() {
        GoodPriceComparator comparator = new GoodPriceComparator();
        Good cheap = new Good("А", "Б", "В", 500);
        Good expensive = new Good("А", "Б", "В", 1500);
        assertTrue(comparator.compare(cheap, expensive) < 0);
        assertTrue(comparator.compare(expensive, cheap) > 0);
    }

    @Test
    void testChainComparatorOrdering() {
        Comparator<Good> fullComparator = new GoodPriceComparator().thenComparing(new GoodSupplierComparator()).thenComparing(new GoodTitleComparator());

        Good g1 = new Good("А", "Logitech", "Мышь", 1000);
        Good g2 = new Good("А", "Ugreen", "Кабель", 1000);
        Good g3 = new Good("А", "Ugreen", "Хаб", 1000);

        assertTrue(fullComparator.compare(g1, g2) < 0);
        assertTrue(fullComparator.compare(g2, g3) < 0);
    }

    @Test
    void testSetDeduplication() {
        List<Good> list = Arrays.asList(
                new Good("Периферия", "Logitech", "Мышь M330", 1890),
                new Good("Разное", "Logitech", "Мышь M330", 2000)
        );
        Set<Good> set = new LinkedHashSet<>(list);
        assertEquals(1, set.size());
    }

    @Test
    void testUnmodifiableListThrowsException() {
        List<Good> list = new ArrayList<>();
        list.add(new Good("А", "Б", "В", 100));
        List<Good> unmodList = Collections.unmodifiableList(list);
        assertThrows(UnsupportedOperationException.class, () -> unmodList.add(new Good("X", "Y", "Z", 200))
        );
    }

    @Test
    void testRemoveIfCondition() {
        List<Good> list = new ArrayList<>(Arrays.asList(
                new Good("А", "Б", "В", 500),
                new Good("А", "Б", "Г", 1500)
        ));
        list.removeIf(good -> good.getPrice() < 1000);
        assertEquals(1, list.size());
        assertEquals(1500, list.get(0).getPrice());
    }
}
