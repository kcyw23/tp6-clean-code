import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
@Getter
public class Order {
    private List<Item> items;
    private Customer customer;
    private boolean needsShipping;

    private static final double FREE_SHIPPING_THRESHOLD = 100;
    private static final double REDUCED_SHIPPING_THRESHOLD = 50;
    private static final double DEFAULT_SHIPPING_FEE = 10;
    private static final double REDUCED_SHIPPING_FEE = 5;
    private static final double TAX_RATE = 1.20;

    private double calculateSubtotal() {
        return items.stream()
                .mapToDouble(Item::getSubtotal)
                .sum();
    }

    private double calculateTotalAfterDiscount() {
        return calculateSubtotal() * customer.getDiscountRate();
    }

    private double calculateTotalAfterShippingFee() {
        double amount = calculateTotalAfterDiscount();
        if (!needsShipping || amount >= FREE_SHIPPING_THRESHOLD) {
            return amount;
        }
        if (amount >= REDUCED_SHIPPING_THRESHOLD) {
            return amount + REDUCED_SHIPPING_FEE;
        }
        return amount + DEFAULT_SHIPPING_FEE;
    }

    public double calculateTotal() {
        return calculateTotalAfterShippingFee() * TAX_RATE;
    }

    public String getCustomerName() {
        return customer.getName();
    }

    public String formatItems() {
        return items.stream()
                .filter(Item::hasQuantity)
                .map(Item::getReceiptLine)
                .collect(Collectors.joining("\n"));
    }
}
