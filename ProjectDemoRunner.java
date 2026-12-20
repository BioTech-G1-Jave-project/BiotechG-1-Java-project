import java.time.LocalDate;
import java.util.List;

public class ProjectDemoRunner {

    public static void main(String[] args) {
        UserManager userManager = new UserManager();
        InventoryManager inventoryManager = new InventoryManager();
        StatusManager statusManager = new StatusManager();
        BorrowService borrowService = new BorrowService();
        ReservationManager reservationManager = new ReservationManager();
        MaintenanceManager maintenanceManager = new MaintenanceManager();
        LowStockAlertSystem alertSystem = new LowStockAlertSystem();
        UserPermissions permissions = new UserPermissions();

        List<User> users = DemoDataLoader.createSampleUsers();
        List<Equipment> equipmentList = DemoDataLoader.createSampleEquipment();
        List<Consumable> consumables = DemoDataLoader.createSampleConsumables();

        for (User u : users) {
            userManager.addUser(u);
        }
        for (Equipment eq : equipmentList) {
            inventoryManager.addItem(eq);
            statusManager.setStatus(eq, EquipmentStatus.AVAILABLE);
        }
        for (Consumable c : consumables) {
            inventoryManager.addItem(c);
        }

        System.out.println("Loaded " + users.size() + " users, "
                + equipmentList.size() + " equipment items, and "
                + consumables.size() + " consumables.");

        runScenario1AddEquipment(inventoryManager, statusManager, permissions, users.get(12));
        runScenario2BorrowEquipment(borrowService, statusManager, permissions, users.get(0), equipmentList.get(0));
        runScenario3ReserveEquipment(reservationManager, statusManager, users.get(1), equipmentList.get(0));
        runScenario4MaintenanceTracking(maintenanceManager, statusManager, equipmentList.get(1), users.get(13));
        runScenario5GenerateReport(userManager, inventoryManager, statusManager, maintenanceManager, alertSystem, consumables);
    }

    private static void runScenario1AddEquipment(InventoryManager invManager, StatusManager statusManager,
                                                 UserPermissions permissions, User technician) {
        System.out.println("\n=== Scenario 1: Add Equipment ===");
        if (!permissions.canManageInventory(technician)) {
            System.out.println("Access denied for user: " + technician.getFullName());
            return;
        }
        Location loc = new Location("Science Block", "Room 106", "Shelf D2");
        Equipment newEq = new Equipment("EQ-26", "Digital Calorimeter", "Thermodynamics", loc);
        invManager.addItem(newEq);
        statusManager.setStatus(newEq, EquipmentStatus.AVAILABLE);
        System.out.println("Added new equipment: " + newEq.getItemId() + " - " + newEq.getItemName()
                + " | Status: " + statusManager.getStatus(newEq));
    }

    private static void runScenario2BorrowEquipment(BorrowService borrowService, StatusManager statusManager,
                                                    UserPermissions permissions, User borrower, Equipment eq) {
        System.out.println("\n=== Scenario 2: Borrow Equipment ===");
        if (!permissions.canBorrow(borrower)) {
            System.out.println("User not permitted to borrow.");
            return;
        }
        boolean success = borrowService.borrowEquipment(borrower, eq, LocalDate.now());
        if (success) {
            statusManager.setStatus(eq, EquipmentStatus.BORROWED);
        }
        System.out.println("Borrow result for " + borrower.getFullName() + " on " + eq.getItemName()
                + ": " + success + " | Current Status: " + statusManager.getStatus(eq));
    }

    private static void runScenario3ReserveEquipment(ReservationManager resManager, StatusManager statusManager,
                                                     User student, Equipment eq) {
        System.out.println("\n=== Scenario 3: Reserve Equipment ===");
        System.out.println("Checking status of " + eq.getItemName() + ": " + statusManager.getStatus(eq));
        if (statusManager.getStatus(eq) != EquipmentStatus.AVAILABLE) {
            ReservationRecord rec = resManager.reserveEquipment(student.getUserId(), eq.getItemId(), LocalDate.now());
            System.out.println("Reserved successfully -> " + rec);
            System.out.println("Waiting list size for " + eq.getItemId() + ": "
                    + resManager.viewWaitingList(eq.getItemId()).size());
        } else {
            System.out.println("Equipment is already available; no reservation needed.");
        }
    }

    private static void runScenario4MaintenanceTracking(MaintenanceManager maintManager, StatusManager statusManager,
                                                       Equipment eq, User tech) {
        System.out.println("\n=== Scenario 4: Maintenance Tracking ===");
        MaintenanceRecord rec = maintManager.scheduleMaintenance(
                eq.getItemId(),
                LocalDate.now(),
                45,
                tech.getFullName(),
                "Rotor inspection and calibration",
                "In Progress"
        );
        statusManager.setStatus(eq, EquipmentStatus.UNDER_MAINTENANCE);
        System.out.println("Scheduled -> " + rec);
        System.out.println("Updated Status -> " + statusManager.getStatus(eq));
        System.out.println("Maintenance History Count for " + eq.getItemId() + ": "
                + maintManager.viewMaintenanceHistory(eq.getItemId()).size());
    }

    private static void runScenario5GenerateReport(UserManager userManager, InventoryManager invManager,
                                                   StatusManager statusManager, MaintenanceManager maintManager,
                                                   LowStockAlertSystem alertSystem, List<Consumable> consumables) {
        System.out.println("\n=== Scenario 5: Generate Summary Report ===");
        int availableCount = 0;
        int borrowedCount = 0;
        int maintenanceCount = 0;

        for (Equipment eq : DemoDataLoader.createSampleEquipment()) {
            EquipmentStatus st = statusManager.getStatus(eq);
            if (st == EquipmentStatus.AVAILABLE) availableCount++;
            else if (st == EquipmentStatus.BORROWED) borrowedCount++;
            else if (st == EquipmentStatus.UNDER_MAINTENANCE) maintenanceCount++;
        }

        System.out.println("Total Equipment: " + DemoDataLoader.createSampleEquipment().size()
                + " | Available: " + availableCount
                + " | Borrowed: " + borrowedCount
                + " | Under Maintenance: " + maintenanceCount);
        System.out.println("Total Maintenance Records: " + maintManager.getAllRecords().size());
        alertSystem.printAlerts(consumables);
    }
}
