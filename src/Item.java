import java.math.BigDecimal;

public record Item(String name, BigDecimal price) {
    public Item{
        if (name==null || name.isEmpty()){
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if (price == null || price.equals(BigDecimal.ZERO)){
            throw new IllegalArgumentException("Price cannot be zero");
        }

    }
}
