public class OrderProcessor {
    public static final int BRONZE = 1;
    public static final int SILVER = 2;
    public static final int GOLD = 3;

    public static final double BRONZE_DISCOUNT = 0.95;
    public static final double SILVER_DISCOUNT = 0.90;
    public static final double GOLD_DISCOUNT = 0.85;

    public static final double FREE_SHIPPING_THRESHOLD = 100;
    public static final double REDUCED_SHIPPING_THRESHOLD = 50;
    public static final double DEFAULT_SHIPPING_FEE = 10;
    public static final double REDUCED_SHIPPING_FEE = 5;

    public static final double TAX_RATE = 1.20;

    public double processOrder(String[] items, int[] quantities, double[] prices, String customerName, int type, boolean needsShipping) {
        double total = 0;
        // Calculate total
        for (int i = 0; i < items.length; i++) {
            if (quantities[i] > 0) {
                double subtotal = quantities[i] * prices[i];
                total = total + subtotal;
            }
        }

        // Apply discount
        if (type == BRONZE) {
            total = total * BRONZE_DISCOUNT;
        } else if (type == SILVER) {
            total = total * SILVER_DISCOUNT;
        } else if (type == GOLD) {
            total = total * GOLD_DISCOUNT;
        }

        // Shipping
        if (needsShipping) {
            if (total < REDUCED_SHIPPING_THRESHOLD) {
                total = total + DEFAULT_SHIPPING_FEE;
            } else if (total < FREE_SHIPPING_THRESHOLD) {
                total = total + REDUCED_SHIPPING_FEE;
            }
        }

        // Tax
        total = total * TAX_RATE;

        // Print receipt
        System.out.println("=== RECEIPT ===");
        System.out.println("Customer: " + customerName);
        for (int i = 0; i < items.length; i++) {
            if (quantities[i] > 0) {
                System.out.println(items[i] + " x" + quantities[i] + " = " + (quantities[i] * prices[i]));
            }
        }
        System.out.println("TOTAL: " + total);
        System.out.println("===============");

        return total;
    }
}