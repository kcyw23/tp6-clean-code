import java.util.List;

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

    public double processOrder(List<Item> items, String customerName, int type, boolean needsShipping) {
        double subtotal = calculateSubtotal(items);
        double afterDiscount = applyDiscount(type, subtotal);
        double afterShipping = addShippingFee(needsShipping, afterDiscount);
        double total = applyTax(afterShipping);

        printReceipt(items, customerName, total);

        return total;
    }

    private static void printReceipt(List<Item> items, String customerName, double total) {
        System.out.println("=== RECEIPT ===");
        System.out.println("Customer: " + customerName);
        items.stream()
                .filter(Item::hasQuantity)
                .forEach(line -> System.out.println(line.getLabel() + " x" + line.getQuantity() + " = " + line.getSubtotal()));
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

    private static double calculateSubtotal(List<Item> items) {
        return items.stream()
                .mapToDouble(Item::getSubtotal)
                .sum();
    }
}