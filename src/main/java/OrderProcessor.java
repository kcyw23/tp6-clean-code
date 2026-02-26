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
        double subtotal = calculateSubtotal(quantities, prices);
        double afterDiscount = applyDiscount(type, subtotal);
        double afterShipping = addShippingFee(needsShipping, afterDiscount);
        double total = applyTax(afterShipping);

        printReceipt(items, quantities, prices, customerName, total);

        return total;
    }

    private static void printReceipt(String[] items, int[] quantities, double[] prices, String customerName, double total) {
        System.out.println("=== RECEIPT ===");
        System.out.println("Customer: " + customerName);
        for (int i = 0; i < items.length; i++) {
            if (quantities[i] > 0) {
                System.out.println(items[i] + " x" + quantities[i] + " = " + (quantities[i] * prices[i]));
            }
        }
        System.out.println("TOTAL: " + total);
        System.out.println("===============");
    }

    private static double applyTax(double amount) {
        return amount * TAX_RATE;
    }

    private static double addShippingFee(boolean needsShipping, double amount) {
        if (!needsShipping || amount >= FREE_SHIPPING_THRESHOLD) {
            return amount;
        }
        if (amount >= REDUCED_SHIPPING_THRESHOLD) {
            return amount + REDUCED_SHIPPING_FEE;
        }
        return amount + DEFAULT_SHIPPING_FEE;
    }

    private static double applyDiscount(int type, double amount) {
        if (type == BRONZE) {
            return amount * BRONZE_DISCOUNT;
        } else if (type == SILVER) {
            return amount * SILVER_DISCOUNT;
        } else if (type == GOLD) {
            return amount * GOLD_DISCOUNT;
        }
        return amount;
    }

    private static double calculateSubtotal(int[] quantities, double[] prices) {
        double subtotal = 0;
        for (int i = 0; i < quantities.length; i++) {
            if (quantities[i] > 0) {
                subtotal = subtotal + quantities[i] * prices[i];
            }
        }
        return subtotal;
    }
}