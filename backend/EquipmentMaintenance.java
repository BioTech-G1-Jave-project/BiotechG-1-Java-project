public class EquipmentMaintenance implements Maintainable {

    private String equipmentId;
    private String maintenanceDate;
    private String description;
    private boolean completed;

    public EquipmentMaintenance(String equipmentId,
                                String maintenanceDate,
                                String description) {
        this.equipmentId = equipmentId;
        this.maintenanceDate = maintenanceDate;
        this.description = description;
        this.completed = false;
    }

    @Override
    public void scheduleMaintenance() {
        System.out.println("Maintenance scheduled for equipment: " + equipmentId);
        System.out.println("Date: " + maintenanceDate);
        System.out.println("Description: " + description);
    }

    @Override
    public void markCompleted() {
        completed = true;
        System.out.println("Maintenance completed for: " + equipmentId);
    }

    public boolean isCompleted() {
        return completed;
    }
}



