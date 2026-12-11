import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class InventorySystemTests {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        testUserModule();
        testInventoryModule();
        testBorrowingModule();
        testReservationModule();
        testMaintenanceModule();

        System.out.println("\n--- Test Summary ---");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }

    private static void assertTrue(boolean condition, String testName) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + testName);
        } else {
            failed++;
            System.out.println("[FAIL] " + testName);
        }
    }

    private static void testUserModule() {
        System.out.println("\n=== Testing User Module ===");
        UserManager userManager = new UserManager();
        UserPermissions permissions = new UserPermissions();

        Student student = new Student("U1", "Abel Kebede", "abel@lab.edu", "Biology", true);
        Technician tech = new Technician("U2", "Sara Mekonnen", "sara@lab.edu", "Chemistry", true);

        userManager.addUser(student);
        userManager.addUser(tech);

        assertTrue(userManager.getUserById("U1") != null, "Student U1 is added and found by ID");
        assertTrue(!userManager.searchByName("Sara").isEmpty(), "Search by name finds technician Sara");
        assertTrue(permissions.canBorrow(student), "Active student can borrow");
        assertTrue(!permissions.canManageInventory(student), "Student cannot manage inventory");
        assertTrue(permissions.canManageInventory(tech), "Active technician can manage inventory");
    }

    private static void testInventoryModule() {
        System.out.println("\n=== Testing Inventory Module ===");
        InventoryManager invManager = new InventoryManager();
        LowStockAlertSystem alertSystem = new LowStockAlertSystem();

        Location labLoc = new Location("Science Block", "Room 102", "Shelf A1");
        Equipment microscope = new Equipment("EQ1", "Optical Microscope", "Microscopy", labLoc);
        Consumable gloves = new Consumable("C1", "Laboratory Gloves", "Safety", labLoc, 5, 10);

        invManager.addItem(microscope);
        invManager.addItem(gloves);

        assertTrue(invManager.getItemById("EQ1") != null, "Equipment EQ1 added and found by ID");
        assertTrue(!invManager.searchByCategory("Safety").isEmpty(), "Search by category finds Safety items");

        List<String> alerts = alertSystem.generateAlerts(Arrays.asList(gloves));
        assertTrue(alerts.size() == 1 && alerts.get(0).contains("Laboratory Gloves"),
                "Low stock alert generated for Laboratory Gloves");
    }

    private static void testBorrowingModule() {
        System.out.println("\n=== Testing Borrowing Module ===");
        StatusManager statusManager = new StatusManager();
        BorrowService borrowService = new BorrowService();

        Location labLoc = new Location("Science Block", "Room 102", "Shelf A1");
        Equipment centrifuge = new Equipment("EQ2", "Centrifuge", "Lab Gear", labLoc);
        statusManager.setStatus(centrifuge, EquipmentStatus.AVAILABLE);

        Student student = new Student("U3", "Dawit Tadesse", "dawit@lab.edu", "Physics", true);

        boolean borrowed = borrowService.borrowEquipment(student, centrifuge, LocalDate.now());
        assertTrue(borrowed, "Valid active user can borrow available equipment");
        assertTrue(statusManager.getStatus(centrifuge) == EquipmentStatus.BORROWED,
                "Equipment status changes to BORROWED after checkout");

        boolean returned = borrowService.returnEquipment(centrifuge, LocalDate.now());
        assertTrue(returned, "Borrowed equipment can be returned");
        assertTrue(statusManager.getStatus(centrifuge) == EquipmentStatus.AVAILABLE,
                "Equipment status changes back to AVAILABLE after return");
    }

    private static void testReservationModule() {
        System.out.println("\n=== Testing Reservation Module ===");
        ReservationManager resManager = new ReservationManager();

        ReservationRecord r1 = resManager.reserveEquipment("U1", "EQ2", LocalDate.now());
        ReservationRecord r2 = resManager.reserveEquipment("U3", "EQ2", LocalDate.now());

        List<ReservationRecord> queue = resManager.viewWaitingList("EQ2");
        assertTrue(queue.size() == 2, "Waiting list stores two reservations in order");
        assertTrue("U1".equals(resManager.getNextInQueue("EQ2").getUserId()),
                "FIFO queue keeps U1 first in line");

        boolean cancelled = resManager.cancelReservation("EQ2", "U1");
        assertTrue(cancelled, "Reservation for U1 can be cancelled");
        assertTrue("U3".equals(resManager.getNextInQueue("EQ2").getUserId()),
                "U3 moves to front after U1 cancels");
    }

    private static void testMaintenanceModule() {
        System.out.println("\n=== Testing Maintenance Module ===");
        MaintenanceManager maintManager = new MaintenanceManager();

        LocalDate lastDate = LocalDate.of(2026, 12, 1);
        MaintenanceRecord rec = maintManager.scheduleMaintenance(
                "EQ1", lastDate, 30, "Sara Mekonnen", "Lens cleaning and alignment", "Completed"
        );

        List<MaintenanceRecord> history = maintManager.viewMaintenanceHistory("EQ1");
        assertTrue(history.size() == 1, "Maintenance record is saved in history for EQ1");
        assertTrue(rec.getNextDueDate().equals(LocalDate.of(2026, 12, 31)),
                "Next maintenance due date is calculated correctly (+30 days)");
    }
}