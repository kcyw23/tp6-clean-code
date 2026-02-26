import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum CustomerType {
    STANDARD(1.0),
    BRONZE(0.95),
    SILVER(0.90),
    GOLD(0.85);

    private final double discountRate;

}
