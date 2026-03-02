public class OrderProcessor {
    public double processOrder(Order order) {
        double total = order.calculateTotal();
        printReceipt(order, total);
        return total;
    }

    private static void printReceipt(Order order, double total) {
        System.out.printf("""
                        === RECEIPT ===
                        Customer: %s
                        %s
                        TOTAL: %.2f
                        ===============
                        """,
                order.getCustomerName(),
                order.formatItems(),
                total);
    }
}