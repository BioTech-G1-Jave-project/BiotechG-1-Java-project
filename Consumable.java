public class Consumable extends InventoryItem {
    private static final long serialVersionUID = 1L;
    private int quantity;
    private int minimumThreshold;

    public Consumable(String itemId, String itemName, String category, Location location,
                      int quantity, int minimumThreshold) {
        super(itemId, itemName, category, "", location);
       if (quantity < 0) {
    throw new IllegalArgumentException("Quantity cannot be negative.");
}

if (minimumThreshold < 0) {
    throw new IllegalArgumentException("Minimum threshold cannot be negative.");
}

this.quantity = quantity;
this.minimumThreshold = minimumThreshold;
    }

    public int getQuantity() {
        return quantity;
    }

  public void setQuantity(int quantity) {
    if (quantity < 0) {
        throw new IllegalArgumentException("Quantity cannot be negative.");
    }

    this.quantity = quantity;
}
    public int getMinimumThreshold() {
        return minimumThreshold;
    }
// This ensures the minimum stock threshold is never negative.
  public void setMinimumThreshold(int minimumThreshold) {
    if (minimumThreshold < 0) {
        throw new IllegalArgumentException("Minimum threshold cannot be negative.");
    }

    this.minimumThreshold = minimumThreshold;
}

    public boolean isLowStock() {
        return quantity <= minimumThreshold;
    }
    @Override
public void displayInfo() {
    System.out.println("=== CONSUMABLE ===");

    displayCommonInfo();

    System.out.println("Quantity          : " + quantity);
    System.out.println("Minimum Threshold : " + minimumThreshold);

    if (isLowStock()) {
        System.out.println("Stock Status      : LOW STOCK");
    } else {
        System.out.println("Stock Status      : Sufficient");
    }

    System.out.println();
}
}
