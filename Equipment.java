import java.util.ArrayList;

public class Equipment extends InventoryItem {
    private static final long serialVersionUID = 1L;
    private String manufacturer;
    private String model;
    private String purchaseDate;
    private boolean availableForStudents;
    private EquipmentStatus status;
    private ArrayList<MaintenanceRequirement> maintenanceRequirements;

    public Equipment(String id, String name, String category, String description,
                     String manufacturer, String model, String purchaseDate,
                     Location location, boolean availableForStudents,
                     EquipmentStatus status) {
        super(id, name, category, description, location);
      //This prevents equipment from being created without manufacturer information. 
        if (manufacturer == null || manufacturer.trim().isEmpty()) {
    throw new IllegalArgumentException("Manufacturer cannot be empty.");
}

this.manufacturer = manufacturer.trim();
 //This ensures every equipment record has a model.    
        if (model == null || model.trim().isEmpty()) {
    throw new IllegalArgumentException("Equipment model cannot be empty.");
}

this.model = model.trim();
//- If the date is null, it stores an empty string.
// If the date contains only spaces, it stores an empty string.       
this.purchaseDate = (purchaseDate == null || purchaseDate.trim().isEmpty())
        ? ""
        : purchaseDate.trim();
        this.availableForStudents = availableForStudents;
   //This prevents an equipment record from being created without a status.     
        if (status == null) {
    throw new IllegalArgumentException("Equipment status cannot be null.");
}

this.status = status;
        this.maintenanceRequirements = new ArrayList<MaintenanceRequirement>();
    }

    public String getManufacturer() {
        return manufacturer;
    }

   public void setManufacturer(String manufacturer) {
    if (manufacturer == null || manufacturer.trim().isEmpty()) {
        throw new IllegalArgumentException("Manufacturer cannot be empty.");
    }

    this.manufacturer = manufacturer.trim();
}

    public String getModel() {
        return model;
    }

  public void setModel(String model) {
    if (model == null || model.trim().isEmpty()) {
        throw new IllegalArgumentException("Equipment model cannot be empty.");
    }

    this.model = model.trim();
}

    public String getPurchaseDate() {
        return purchaseDate;
    }

   public void setPurchaseDate(String purchaseDate) {
    this.purchaseDate = (purchaseDate == null || purchaseDate.trim().isEmpty())
            ? ""
            : purchaseDate.trim();
}
    public boolean isAvailableForStudents() {
        return availableForStudents;
    }

    public void setAvailableForStudents(boolean availableForStudents) {
        this.availableForStudents = availableForStudents;
    }

    public EquipmentStatus getStatus() {
        return status;
    }
/** This keeps the status valid whenever equipment is updated.*/
   public void setStatus(EquipmentStatus status) {
    if (status == null) {
        throw new IllegalArgumentException("Equipment status cannot be null.");
    }

    this.status = status;
}
   public ArrayList<MaintenanceRequirement> getMaintenanceRequirements() {
    return new ArrayList<>(maintenanceRequirements);
}
    public boolean addMaintenanceRequirement(MaintenanceRequirement requirement) {
        if (requirement == null) {
            return false;
        }
        if (!requirement.isValid()) {
            return false;
        }
        maintenanceRequirements.add(requirement);
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println("=== EQUIPMENT ===");
        displayCommonInfo();
        System.out.println("Manufacturer         : " + manufacturer);
        System.out.println("Model                : " + model);
        System.out.println("Purchase date        : " + purchaseDate);
        System.out.println("Status               : " + status);
        if (availableForStudents) {
            System.out.println("Available to students: Yes");
        } else {
            System.out.println("Available to students: No");
        }
        if (maintenanceRequirements.size() == 0) {
            System.out.println("Maintenance          : none registered");
        } else {
            System.out.println("Maintenance requirements:");
            for (int i = 0; i < maintenanceRequirements.size(); i++) {
                maintenanceRequirements.get(i).displayInfo(i + 1);
            }
        }
        System.out.println();
    }
}
