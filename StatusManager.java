package sitlab;

public class StatusManager {

    // When borrowed: Available -> Borrowed
    public boolean markAsBorrowed(Equipment eq) {
        if (eq.getStatus().equalsIgnoreCase(EquipmentStatus.AVAILABLE)) {
            eq.setStatus(EquipmentStatus.BORROWED);
            return true;
        }
        System.out.println("Cannot borrow: item is currently " + eq.getStatus());
        return false;
    }

    // When returned: Borrowed -> Available
    public boolean markAsAvailable(Equipment eq) {
        if (eq.getStatus().equalsIgnoreCase(EquipmentStatus.BORROWED)) {
            eq.setStatus(EquipmentStatus.AVAILABLE);
            return true;
        }
        System.out.println("Cannot return: item is currently " + eq.getStatus());
        return false;
    }

    // Technician changes status (Under Maintenance, Calibration Required, Out of Service)
    public boolean updateStatus(User actor, Equipment eq, String newStatus) {
        if (!actor.canManageInventory()) {
            System.out.println("Access denied: Only Lab Technicians can change status.");
            return false;
        }
        if (!EquipmentStatus.isValid(newStatus)) {
            System.out.println("Invalid status: " + newStatus);
            return false;
        }
        eq.setStatus(newStatus);
        return true;
    }
}
