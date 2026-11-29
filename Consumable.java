public class Consumable extends InventoryItem {
    private int quantity;
    private String unit;
    private String expirationDate;
    private int reorderLevel;

    public Consumable(String id, String name, String category, String description,
                      int quantity, String unit, String expirationDate,
                      int reorderLevel, Location location) {
        super(id, name, category, description, location);
        this.quantity = quantity;
        this.unit = unit;
        this.expirationDate = expirationDate;
        this.reorderLevel = reorderLevel;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(String expirationDate) {
        this.expirationDate = expirationDate;
    }

    public int getReorderLevel() {
        return reorderLevel;
    }

    public void setReorderLevel(int reorderLevel) {
        this.reorderLevel = reorderLevel;
    }

    @Override
    public void displayInfo() {
        System.out.println("=== CONSUMABLE ===");
        displayCommonInfo();
        System.out.println("Quantity             : " + quantity + " " + unit);
        if (expirationDate == null) {
            System.out.println("Expiration date      : No expiration");
        } else {
            System.out.println("Expiration date      : " + expirationDate);
        }
        System.out.println("Reorder level        : " + reorderLevel);
        System.out.println();
    }
}
