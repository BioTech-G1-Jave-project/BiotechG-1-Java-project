public class Consumable extends InventoryItem {
    private int quantity;
    private int minimumThreshold;

    public Consumable(String itemId, String itemName, String category, Location location,
                      int quantity, int minimumThreshold) {
        super(itemId, itemName, category, location);
        this.quantity = quantity;
        this.minimumThreshold = minimumThreshold;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getMinimumThreshold() {
        return minimumThreshold;
    }

    public void setMinimumThreshold(int minimumThreshold) {
        this.minimumThreshold = minimumThreshold;
    }

    public boolean isLowStock() {
        return quantity <= minimumThreshold;
    }
}