import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderProcessorTest {

    private OrderProcessor processor = new OrderProcessor();

    @Test
    void simpleOrder_noDiscountNoShipping() {
        List<Item> items = List.of(new Item("Book", 2, 10));
        Customer customer = new Customer("Alice", CustomerType.STANDARD);

        // 2 * 10 = 20, then 20% tax = 24
        double total = processor.processOrder(new Order(items, customer, false));
        assertEquals(24.0, total, 0.01);
    }

    @Test
    void orderWithBronzeDiscount() {
        List<Item> items = List.of(new Item("Book", 10, 10));
        Customer customer = new Customer("Bob", CustomerType.BRONZE);

        // 100 * 0.95 * 1.20 = 114
        double total = processor.processOrder(new Order(items, customer, false));
        assertEquals(114.0, total, 0.01);
    }

    @Test
    void orderWithGoldDiscount() {
        List<Item> items = List.of(new Item("Book", 10, 10));
        Customer customer = new Customer("Charlie", CustomerType.GOLD);

        // 100 * 0.85 * 1.20 = 102
        double total = processor.processOrder(new Order(items, customer, false));
        assertEquals(102.0, total, 0.01);
    }

    @Test
    void orderWithShipping_smallAmount() {
        List<Item> items = List.of(new Item("Pen", 3, 5));
        Customer customer = new Customer("Diana", CustomerType.STANDARD);

        // 15 + 10 (shipping) = 25 * 1.20 = 30
        double total = processor.processOrder(new Order(items, customer, true));
        assertEquals(30.0, total, 0.01);
    }

    @Test
    void orderWithShipping_mediumAmount() {
        List<Item> items = List.of(new Item("Book", 6, 10));
        Customer customer = new Customer("Eve", CustomerType.STANDARD);

        // 60 + 5 (shipping) = 65 * 1.20 = 78
        double total = processor.processOrder(new Order(items, customer, true));
        assertEquals(78.0, total, 0.01);
    }

    @Test
    void orderWithFreeShipping() {
        List<Item> items = List.of(new Item("Laptop", 1, 500));
        Customer customer = new Customer("Frank", CustomerType.STANDARD);

        // 500 * 1.20 = 600 (free shipping because > 100)
        double total = processor.processOrder(new Order(items, customer, true));
        assertEquals(600.0, total, 0.01);
    }

    @Test
    void orderWithMultipleItems() {
        List<Item> items = List.of(
                new Item("Book", 2, 10),
                new Item("Pen", 5, 2),
                new Item("Notebook", 3, 5));
        Customer customer = new Customer("Grace", CustomerType.STANDARD);

        // (2*10 + 5*2 + 3*5) = 20 + 10 + 15 = 45 * 1.20 = 54
        double total = processor.processOrder(new Order(items, customer, false));
        assertEquals(54.0, total, 0.01);
    }

    @Test
    void orderWithZeroQuantity_ignored() {
        List<Item> items = List.of(
                new Item("Book", 2, 10),
                new Item("Pen", 0, 5));
        Customer customer = new Customer("Henry", CustomerType.STANDARD);

        // 2*10 = 20 * 1.20 = 24 (pen ignored)
        double total = processor.processOrder(new Order(items, customer, false));
        assertEquals(24.0, total, 0.01);
    }
}