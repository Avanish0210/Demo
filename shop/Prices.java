import java.util.Map;

/**
 * Looks up product prices.
 * Prices are whole rupees.
 * A label can mark a product as free.
 */
public class Prices {
    private final Map<String, Integer> prices;

    public Prices(Map<String, Integer> prices) {
        this.prices = prices;
    }

    public int priceOf(String product) {
        Integer price = prices.get(product);
        return price.intValue();
    }

    public boolean isFree(String label) {
        return label == "free";
    }
}
