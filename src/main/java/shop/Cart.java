package shop;

import java.util.LinkedHashMap;
import java.util.Map;

public class Cart {

    // Catalogue: har item ki price
    private static final Map<String, Integer> PRICES = Map.of(
        "Pen", 2,
        "Notebook", 5,
        "Backpack", 40,
        "Headphones", 60
    );

    // Cart ke andar items: naam -> quantity
    private final Map<String, Integer> items = new LinkedHashMap<>();
    private String appliedCode = null;

    // ---- Item add karna ----
    public void addItem(String name, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        if (!PRICES.containsKey(name)) {
            throw new IllegalArgumentException("Invalid item");
        }
        int newQty = items.getOrDefault(name, 0) + quantity;
        if (newQty > 10) {
            throw new IllegalArgumentException("Cannot have more than 10 of any item");
        }
        items.put(name, newQty);
    }

    // ---- Item nikalna ----
    public void removeItem(String name) {
        items.remove(name);
    }

    public int getQuantity(String name) {
        return items.getOrDefault(name, 0);
    }

    public boolean contains(String name) {
        return items.containsKey(name);
    }

    // ---- Subtotal (discount se pehle) ----
    public double subtotal() {
        double total = 0;
        for (Map.Entry<String, Integer> e : items.entrySet()) {
            total += PRICES.get(e.getKey()) * e.getValue();
        }
        return total;
    }

    // ---- Discount code lagana ----
    public void applyCode(String code) {
        if (!code.equals("SAVE10") && !code.equals("SAVE20")) {
            throw new IllegalArgumentException("Invalid code");
        }
        appliedCode = code;
    }

    // ---- Discount ke baad subtotal ----
    public double discountedSubtotal() {
        double sub = subtotal();
        if ("SAVE10".equals(appliedCode)) {
            return sub * 0.90;              // 10% off har haal mein
        }
        if ("SAVE20".equals(appliedCode) && sub >= 100) {
            return sub * 0.80;              // 20% off sirf jab $100+
        }
        return sub;                        // warna koi discount nahi
    }

    // ---- Shipping ----
    public double shipping() {
        return discountedSubtotal() >= 50 ? 0 : 5;  // $50+ par free
    }

    // ---- Final total ----
    public double total() {
        return discountedSubtotal() + shipping();
    }
}