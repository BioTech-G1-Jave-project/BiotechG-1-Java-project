public abstract class InventoryItem {
    private final String id;
    private String name;
    private String category;
    private String description;
    private Location location;

    public InventoryItem(String id, String name, String category,
                         String description, Location location) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.description = description;
        this.location = location;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public Location getLocation() {
        return location;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public abstract void displayInfo();

    public void displayCommonInfo() {
        System.out.println("ID                   : " + id);
        System.out.println("Name                 : " + name);
        System.out.println("Category             : " + category);
        System.out.println("Description          : " + description);
        System.out.println("Location             : " + location);
    }
}
