import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Customer {
    private String name;
    private CustomerType type;

    public double getDiscountRate() {
        return type.getDiscountRate();
    }
}
