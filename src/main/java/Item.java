import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Item {
    private String label;
    private int quantity;
    private double price;

    public double getSubtotal() {
        return quantity * price;
    }

    public boolean hasQuantity() {
        return quantity > 0;
    }

    public String getReceiptLine() {
        return label + " x" + quantity + " = " + getSubtotal();
    }
}
