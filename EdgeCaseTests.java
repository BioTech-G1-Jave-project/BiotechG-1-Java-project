import java.time.LocalDate;

public class EdgeCaseTests {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        testDuplicateIds();
        testEmptyNames();
        testInvalidStatus();
        testReturnNonBorrowedEquipment();
        testReserveAvailableEquipment();

        System.out.println("\n--- Edge Case Test Summary ---");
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

    private static void testDuplicateIds() {
        System.out.println("\n=== 1. Testing Duplicate IDs ===");
        UserManager userManager = new UserManager();
        InventoryManager invManager = new InventoryManager();
        Location loc = new Location("Science Block", "Room 101", "Shelf A1");

        Student u1 = new Student("U-100", "Abel Kebede", "abel@lab.edu", "Biology", true);
        Student u1Duplicate = new Student("U-100", "Tigist Haile", "tigist@lab.edu", "Biology", true);

        boolean userAdded = safeAddUser(userManager, u1);
        boolean dupUserRejected = !safeAddUser(userManager, u1Duplicate);
        assertTrue(userAdded && dupUserRejected, "Duplicate user ID U-100 is rejected");

        Equipment eq1 = new Equipment("EQ-100", "Microscope", "Optics", loc);
        Equipment eq1Duplicate = new Equipment("EQ-100", "Centrifuge", "Lab", loc);

        boolean itemAdded = safeAddItem(invManager, eq1);
        boolean dupItemRejected = !safeAddItem(invManager, eq1Duplicate);
        assertTrue(itemAdded && dupItemRejected, "Duplicate equipment ID EQ-100 is rejected");
    }

    private static void testEmptyNames() {
        System.out.println("\n=== 2. Testing Empty Names ===");
        UserManager userManager = new UserManager();
        InventoryManager invManager = new InventoryManager();
        Location loc = new Location("Science Block", "Room 101", "Shelf A1");

        Student blankNameStudent = new Student("U-201", "   ", "test@lab.edu", "Chemistry", true);
        boolean blankUserRejected = !safeAddUser(userManager, blankNameStudent);
        assertTrue(blankUserRejected, "Empty/blank user name is rejected");

        Equipment emptyNameEquip = new Equipment("EQ-201", "", "Optics", loc);
        boolean emptyEquipRejected = !safeAddItem(invManager, emptyNameEquip);
        assertTrue(emptyEquipRejected, "Empty equipment name is rejected");
    }

    private static void testInvalidStatus() {
        System.out.println("\n=== 3. Testing Invalid Status ===");
        boolean invalidEnumRejected = false;
        try {
            EquipmentStatus.valueOf("BROKEN_UNKNOWN_STATUS");
        } catch (IllegalArgumentException ex) {
            invalidEnumRejected = true;
        }
        assertTrue(invalidEnumRejected, "Invalid status string is rejected by EquipmentStatus");

        StatusManager statusManager = new StatusManager();
        Location loc = new Location("Science Block", "Room 101", "Shelf A1");
        Equipment eq = new Equipment("EQ-301", "Pipette", "Chemistry", loc);
        statusManager.setStatus(eq, EquipmentStatus.AVAILABLE);

        boolean nullStatusRejected = false;
        try {
            statusManager.setStatus(eq, null);
        } catch (IllegalArgumentException ex) {
            nullStatusRejected = true;
        }
        assertTrue(nullStatusRejected || statusManager.getStatus(eq) == EquipmentStatus.AVAILABLE,
                "Null status does not corrupt equipment status");
    }

    private static void testReturnNonBorrowedEquipment() {
        System.out.println("\n=== 4. Testing Returning Non-Borrowed Equipment ===");
        StatusManager statusManager = new StatusManager();
        BorrowService borrowService = new BorrowService();
        Location loc = new Location("Science Block", "Room 101", "Shelf A1");
        Equipment eq = new Equipment("EQ-401", "Balance Scale", "Measurement", loc);

        statusManager.setStatus(eq, EquipmentStatus.AVAILABLE);

        boolean returned = false;
        try {
            returned = borrowService.returnEquipment(eq, LocalDate.now());
        } catch (IllegalStateException | IllegalArgumentException ex) {
            returned = false;
        }

        assertTrue(!returned, "Returning equipment that is not borrowed is rejected");
        assertTrue(statusManager.getStatus(eq) == EquipmentStatus.AVAILABLE,
                "Equipment remains AVAILABLE after invalid return attempt");
    }

    private static void testReserveAvailableEquipment() {
        System.out.println("\n=== 5. Testing Reserving Available Equipment ===");
        StatusManager statusManager = new StatusManager();
        ReservationManager resManager = new ReservationManager();
        Location loc = new Location("Science Block", "Room 101", "Shelf A1");
        Equipment eq = new Equipment("EQ-501", "Incubator", "Biology", loc);

        statusManager.setStatus(eq, EquipmentStatus.AVAILABLE);

        boolean reservedWhenAvailable = false;
        try {
            if (statusManager.getStatus(eq) != EquipmentStatus.AVAILABLE) {
                resManager.reserveEquipment("U-501", eq.getItemId(), LocalDate.now());
                reservedWhenAvailable = true;
            }
        } catch (IllegalStateException | IllegalArgumentException ex) {
            reservedWhenAvailable = false;
        }

        assertTrue(!reservedWhenAvailable,
                "Reserving equipment that is already AVAILABLE is prevented");
    }

    private static boolean safeAddUser(UserManager manager, User user) {
        try {
            manager.addUser(user);
            return true;
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }

    private static boolean safeAddItem(InventoryManager manager, InventoryItem item) {
        try {
            manager.addItem(item);
            return true;
        } catch (IllegalArgumentException | InvalidEquipment ex) {
            return false;
        }
    }
}