import java.util.List;

public class OrderProcessor {
    public static final double FREE_SHIPPING_THRESHOLD = 100;
    public static final double REDUCED_SHIPPING_THRESHOLD = 50;
    public static final double DEFAULT_SHIPPING_FEE = 10;
    public static final double REDUCED_SHIPPING_FEE = 5;

    public static final double TAX_RATE = 1.20;

    public double processOrder(List<Item> items, String customerName, CustomerType customerType, boolean needsShipping) {
        double subtotal = calculateSubtotal(items);
        double afterDiscount = applyDiscount(customerType, subtotal);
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

    private static double applyDiscount(CustomerType customerType, double amount) {
        return amount * customerType.getDiscountRate();
    }

    private static double calculateSubtotal(List<Item> items) {
        return items.stream()
                .mapToDouble(Item::getSubtotal)
                .sum();
    }
}