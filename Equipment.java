import java.util.ArrayList;

public class Equipment extends InventoryItem {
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
        this.manufacturer = manufacturer;
        this.model = model;
        this.purchaseDate = purchaseDate;
        this.availableForStudents = availableForStudents;
        this.status = status;
        this.maintenanceRequirements = new ArrayList<MaintenanceRequirement>();
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(String purchaseDate) {
        this.purchaseDate = purchaseDate;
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

    public void setStatus(EquipmentStatus status) {
        this.status = status;
    }

    public ArrayList<MaintenanceRequirement> getMaintenanceRequirements() {
        return maintenanceRequirements;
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
