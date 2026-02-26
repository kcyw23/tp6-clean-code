import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderProcessorTest {

    private OrderProcessor processor = new OrderProcessor();

    @Test
    void simpleOrder_noDiscountNoShipping() {
        List<Item> items = List.of(new Item("Book", 2, 10));

        // 2 * 10 = 20, then 20% tax = 24
        double total = processor.processOrder(items, "Alice", CustomerType.STANDARD, false);
        assertEquals(24.0, total, 0.01);
    }

    @Test
    void orderWithBronzeDiscount() {
        List<Item> items = List.of(new Item("Book", 10, 10));

        // 100 * 0.95 * 1.20 = 114
        double total = processor.processOrder(items, "Bob", CustomerType.BRONZE, false);
        assertEquals(114.0, total, 0.01);
    }

    @Test
    void orderWithGoldDiscount() {
        List<Item> items = List.of(new Item("Book", 10, 10));

        // 100 * 0.85 * 1.20 = 102
        double total = processor.processOrder(items, "Charlie", CustomerType.GOLD, false);
        assertEquals(102.0, total, 0.01);
    }

    @Test
    void orderWithShipping_smallAmount() {
        List<Item> items = List.of(new Item("Pen", 3, 5));

        // 15 + 10 (shipping) = 25 * 1.20 = 30
        double total = processor.processOrder(items, "Diana", CustomerType.STANDARD, true);
        assertEquals(30.0, total, 0.01);
    }

    @Test
    void orderWithShipping_mediumAmount() {
        List<Item> items = List.of(new Item("Book", 6, 10));

        // 60 + 5 (shipping) = 65 * 1.20 = 78
        double total = processor.processOrder(items, "Eve", CustomerType.STANDARD, true);
        assertEquals(78.0, total, 0.01);
    }

    @Test
    void orderWithFreeShipping() {
        List<Item> items = List.of(new Item("Laptop", 1, 500));

        // 500 * 1.20 = 600 (free shipping because > 100)
        double total = processor.processOrder(items, "Frank", CustomerType.STANDARD, true);
        assertEquals(600.0, total, 0.01);
    }

    @Test
    void orderWithMultipleItems() {
        List<Item> items = List.of(
                new Item("Book", 2, 10),
                new Item("Pen", 5, 2),
                new Item("Notebook", 3, 5));

        // (2*10 + 5*2 + 3*5) = 20 + 10 + 15 = 45 * 1.20 = 54
        double total = processor.processOrder(items, "Grace", CustomerType.STANDARD, false);
        assertEquals(54.0, total, 0.01);
    }

    @Test
    void orderWithZeroQuantity_ignored() {
        List<Item> items = List.of(
                new Item("Book", 2, 10),
                new Item("Pen", 0, 5));

        // 2*10 = 20 * 1.20 = 24 (pen ignored)
        double total = processor.processOrder(items, "Henry", CustomerType.STANDARD, false);
        assertEquals(24.0, total, 0.01);
    }
}