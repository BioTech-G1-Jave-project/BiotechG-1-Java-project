public abstract class InventoryItem implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private final String id;
    private String name;
    private String category;
    private String description;
    private Location location;

    public InventoryItem(String id, String name, String category,
                         String description, Location location) {
     if (id == null || id.trim().isEmpty()) {
    throw new IllegalArgumentException("Inventory item ID cannot be empty.");
}

this.id = id.trim();
     if (name == null || name.trim().isEmpty()) {
    throw new IllegalArgumentException("Inventory item name cannot be empty.");
}

this.name = name.trim();
     if (category == null || category.trim().isEmpty()) {
    throw new IllegalArgumentException("Inventory item category cannot be empty.");
}

 this.category = category.trim();
 this.description = (description == null) ? "" : description.trim();
    if (location == null) {
    throw new IllegalArgumentException("Inventory item location cannot be null.");
  }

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
    if (name == null || name.trim().isEmpty()) {
        throw new IllegalArgumentException("Inventory item name cannot be empty.");
    }

    this.name = name.trim();
    }
    public void setCategory(String category) {
    if (category == null || category.trim().isEmpty()) {
        throw new IllegalArgumentException("Inventory item category cannot be empty.");
    }

    this.category = category.trim();
  }
 //It simply prevent null and store an empty string instead
    public void setDescription(String description) {
    this.description = (description == null) ? "" : description.trim();
    }

  public void setLocation(Location location) {
    if (location == null) {
        throw new IllegalArgumentException("Inventory item location cannot be null.");
    }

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
