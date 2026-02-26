import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderProcessorTest {

    private OrderProcessor processor = new OrderProcessor();

    @Test
    void simpleOrder_noDiscountNoShipping() {
        String[] items = {"Book"};
        int[] quantities = {2};
        double[] prices = {10.0};

        // 2 * 10 = 20, then 20% tax = 24
        double total = processor.processOrder(items, quantities, prices, "Alice", 0, false);
        assertEquals(24.0, total, 0.01);
    }

    @Test
    void orderWithBronzeDiscount() {
        String[] items = {"Book"};
        int[] quantities = {10};
        double[] prices = {10.0};

        // 100 * 0.95 * 1.20 = 114
        double total = processor.processOrder(items, quantities, prices, "Bob", 1, false);
        assertEquals(114.0, total, 0.01);
    }

    @Test
    void orderWithGoldDiscount() {
        String[] items = {"Book"};
        int[] quantities = {10};
        double[] prices = {10.0};

        // 100 * 0.85 * 1.20 = 102
        double total = processor.processOrder(items, quantities, prices, "Charlie", 3, false);
        assertEquals(102.0, total, 0.01);
    }

    @Test
    void orderWithShipping_smallAmount() {
        String[] items = {"Pen"};
        int[] quantities = {3};
        double[] prices = {5.0};

        // 15 + 10 (shipping) = 25 * 1.20 = 30
        double total = processor.processOrder(items, quantities, prices, "Diana", 0, true);
        assertEquals(30.0, total, 0.01);
    }

    @Test
    void orderWithShipping_mediumAmount() {
        String[] items = {"Book"};
        int[] quantities = {6};
        double[] prices = {10.0};

        // 60 + 5 (shipping) = 65 * 1.20 = 78
        double total = processor.processOrder(items, quantities, prices, "Eve", 0, true);
        assertEquals(78.0, total, 0.01);
    }

    @Test
    void orderWithFreeShipping() {
        String[] items = {"Laptop"};
        int[] quantities = {1};
        double[] prices = {500.0};

        // 500 * 1.20 = 600 (free shipping because > 100)
        double total = processor.processOrder(items, quantities, prices, "Frank", 0, true);
        assertEquals(600.0, total, 0.01);
    }

    @Test
    void orderWithMultipleItems() {
        String[] items = {"Book", "Pen", "Notebook"};
        int[] quantities = {2, 5, 3};
        double[] prices = {10.0, 2.0, 5.0};

        // (2*10 + 5*2 + 3*5) = 20 + 10 + 15 = 45 * 1.20 = 54
        double total = processor.processOrder(items, quantities, prices, "Grace", 0, false);
        assertEquals(54.0, total, 0.01);
    }

    @Test
    void orderWithZeroQuantity_ignored() {
        String[] items = {"Book", "Pen"};
        int[] quantities = {2, 0};
        double[] prices = {10.0, 5.0};

        // 2*10 = 20 * 1.20 = 24 (pen ignored)
        double total = processor.processOrder(items, quantities, prices, "Henry", 0, false);
        assertEquals(24.0, total, 0.01);
    }
}