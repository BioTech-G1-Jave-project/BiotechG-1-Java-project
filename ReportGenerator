import java.util.ArrayList;

public class ReportGenerator {

    // EQUIPMENT INVENTORY REPORT
    public void generateEquipmentInventoryReport(InventoryManager inventoryManager) {
        System.out.println("\n========== EQUIPMENT INVENTORY REPORT ==========");

        if (inventoryManager == null) {
            System.out.println("Inventory manager is unavailable.");
            return;
        }

        ArrayList<Equipment> equipmentList = inventoryManager.getAllEquipment();

        if (equipmentList.isEmpty()) {
            System.out.println("No equipment records available.");
            return;
        }

        for (Equipment equipment : equipmentList) {
            System.out.println("--------------------------------");
            System.out.println("Equipment ID : " + equipment.getId());
            System.out.println("Name : " + equipment.getName());
            System.out.println("Category : " + equipment.getCategory());
            System.out.println("Manufacturer : " + equipment.getManufacturer());
            System.out.println("Model : " + equipment.getModel());
            System.out.println("Purchase Date: " + equipment.getPurchaseDate());
            System.out.println("Location : " + equipment.getLocation());
            System.out.println("Status : " + equipment.getStatus());
            System.out.println("Available to students: " + equipment.isAvailableForStudents());
        }

        System.out.println("--------------------------------");
        System.out.println("Total equipment: " + equipmentList.size());
        System.out.println("================================================\n");
    }

    // BORROWED EQUIPMENT REPORT
    public void generateBorrowedEquipmentReport(BorrowRecordManager borrowManager) {
        System.out.println("\n========== BORROWED EQUIPMENT REPORT ==========");

        if (borrowManager == null) {
            System.out.println("Borrow record manager is unavailable.");
            return;
        }

        ArrayList<BorrowRecord> records = borrowManager.getAllRecords();

        if (records.isEmpty()) {
            System.out.println("No borrowing records available.");
            return;
        }

        for (BorrowRecord record : records) {
            if (record == null) {
                continue;
            }

            System.out.println("--------------------------------");
            System.out.println("Record ID : " + record.getRecordId());

            if (record.getUser() != null) {
                System.out.println("Borrower : " + record.getUser().getFullName());
            } else {
                System.out.println("Borrower : Unknown");
            }

            System.out.println("Equipment ID: " + record.getEquipmentId());
            System.out.println("Borrow Date : " + record.getBorrowDate());
            System.out.println("Return Date : " + record.getReturnDate());

            if (record.isReturned()) {
                System.out.println("Status : Returned");
            } else {
                System.out.println("Status : Not Returned");
            }
        }

        System.out.println("--------------------------------");
        System.out.println("Total borrowing records: " + records.size());
        System.out.println("================================================\n");
    }

    // MAINTENANCE REPORT
    public void generateMaintenanceReport(InventoryManager inventoryManager) {
        System.out.println("\n========== MAINTENANCE REPORT ==========");

        if (inventoryManager == null) {
            System.out.println("Inventory manager is unavailable.");
            return;
        }

        ArrayList<Equipment> equipmentList = inventoryManager.getAllEquipment();
        int totalRequirements = 0;

        for (Equipment equipment : equipmentList) {
            ArrayList<MaintenanceRequirement> requirements = equipment.getMaintenanceRequirements();

            if (requirements.isEmpty()) {
                continue;
            }

            System.out.println("--------------------------------");
            System.out.println("Equipment ID: " + equipment.getId());
            System.out.println("Equipment Name: " + equipment.getName());

            for (MaintenanceRequirement requirement : requirements) {
                if (requirement == null) {
                    continue;
                }

                System.out.println("Maintenance Description: " + requirement.getDescription());
                System.out.println("Interval (days): " + requirement.getIntervalDays());
                System.out.println("Last Maintenance: " + requirement.getLastMaintenanceDate());
                System.out.println("Next Maintenance: " + requirement.getNextMaintenanceDate());
                System.out.println("Notes: " + requirement.getNotes());

                totalRequirements++;
            }
        }

        if (totalRequirements == 0) {
            System.out.println("No maintenance requirements registered.");
        }

        System.out.println("--------------------------------");
        System.out.println("Total maintenance requirements: " + totalRequirements);
        System.out.println("========================================\n");
    }

    // LOW-STOCK CONSUMABLES REPORT
    public void generateLowStockReport(InventoryManager inventoryManager) {
        System.out.println("\n========== LOW-STOCK CONSUMABLES REPORT ==========");

        if (inventoryManager == null) {
            System.out.println("Inventory manager is unavailable.");
            return;
        }

        ArrayList<Consumable> consumableList = inventoryManager.getAllConsumables();
        int lowStockCount = 0;

        for (Consumable consumable : consumableList) {
            if (consumable == null || !consumable.isLowStock()) {
                continue;
            }

            System.out.println("--------------------------------");
            System.out.println("Consumable ID: " + consumable.getId());
            System.out.println("Name: " + consumable.getName());
            System.out.println("Category: " + consumable.getCategory());
            System.out.println("Current Quantity: " + consumable.getQuantity());
            System.out.println("Minimum Threshold: " + consumable.getMinimumThreshold());

            lowStockCount++;
        }

        if (lowStockCount == 0) {
            System.out.println("No low-stock consumables found.");
        }

        System.out.println("--------------------------------");
        System.out.println("Total low-stock consumables: " + lowStockCount);
        System.out.println("===================================================\n");
    }
}
