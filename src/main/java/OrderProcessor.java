public class OrderProcessor {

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
        if (type == 1) {
            total = total * 0.95;
        } else if (type == 2) {
            total = total * 0.90;
        } else if (type == 3) {
            total = total * 0.85;
        }

        // Shipping
        if (needsShipping) {
            if (total < 50) {
                total = total + 10;
            } else if (total < 100) {
                total = total + 5;
            }
        }

        // Tax
        total = total * 1.20;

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