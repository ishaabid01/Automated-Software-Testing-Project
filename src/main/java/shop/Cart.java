
package shop;

import java.util.HashMap;
import java.util.Map;

public class Cart {

    private final Map<String, Double> catalogue = new HashMap<>();
    private final Map<String, Integer> items = new HashMap<>();

    private String couponCode = "";

    private static final int MAX_QUANTITY = 10;
    private static final double SHIPPING_FEE = 5.0;

    public Cart() {
        catalogue.put("Pen", 2.0);
        catalogue.put("Notebook", 5.0);
        catalogue.put("Backpack", 40.0);
        catalogue.put("Headphones", 60.0);
    }

    public void addItem(String product, int quantity) {

        if (quantity < 1) {
            throw new IllegalArgumentException(
                "Quantity must be at least 1"
            );
        }

        if (!catalogue.containsKey(product)) {
            throw new IllegalArgumentException(
                "Product not found: " + product
            );
        }

        int currentQuantity = items.getOrDefault(product, 0);

        if (currentQuantity + quantity > MAX_QUANTITY) {
            throw new IllegalArgumentException(
                "Maximum quantity allowed is 10"
            );
        }

        items.put(product, currentQuantity + quantity);
    }

    public void removeItem(String product) {
        items.remove(product);
    }

    public void applyCoupon(String code) {

        if (!code.equals("SAVE10") && !code.equals("SAVE20")) {
            throw new IllegalArgumentException("Invalid coupon code");
        }

        if (code.equals("SAVE20") && getSubtotal() < 100) {
            throw new IllegalArgumentException(
                "SAVE20 requires a subtotal of at least $100"
            );
        }

        couponCode = code;
    }

    public double getSubtotal() {

        double subtotal = 0;

        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            double price = catalogue.get(entry.getKey());
            subtotal += price * entry.getValue();
        }

        return subtotal;
    }

    public double getDiscount() {

        if (couponCode.equals("SAVE10")) {
            return getSubtotal() * 0.10;
        }

        if (couponCode.equals("SAVE20")) {
            return getSubtotal() * 0.20;
        }

        return 0;
    }

    public double getDiscountedSubtotal() {
        return getSubtotal() - getDiscount();
    }

    public double getShipping() {

        if (getDiscountedSubtotal() >= 50) {
            return 0;
        }

        return SHIPPING_FEE;
    }

    public double getTotal() {
        return getDiscountedSubtotal() + getShipping();
    }

    public int getQuantity(String product) {
        return items.getOrDefault(product, 0);
    }

    public void clear() {
        items.clear();
        couponCode = "";
    }
}
