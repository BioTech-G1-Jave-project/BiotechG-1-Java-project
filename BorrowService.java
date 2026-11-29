package sitlab;

import java.util.ArrayList;

public class BorrowService {
    private BorrowEligibilityChecker checker;
    private StatusManager statusManager;

    public BorrowService(BorrowEligibilityChecker checker, StatusManager statusManager) {
        this.checker = checker;
        this.statusManager = statusManager;
    }

    public BorrowRecord borrowEquipment(String userId, String equipmentId, String borrowDate,
                                        ArrayList<User> users,
                                        ArrayList<Equipment> inventory,
                                        ArrayList<BorrowRecord> records) {

        // Step 1: Check eligibility rules (Day 7 - Team A)
        if (!checker.canBorrow(userId, equipmentId, users, inventory)) {
            return null;
        }

        // Step 2: Get the matching User and Equipment objects
        User user = checker.findUserById(users, userId);
        Equipment eq = checker.findEquipmentById(inventory, equipmentId);

        // Step 3: Change status from "Available" to "Borrowed" (Day 8 - Team B)
        statusManager.markAsBorrowed(eq);

        // Step 4: Create a BorrowRecord receipt and add it to the list (Day 6 - Team A)
        String recordId = "BR-" + (records.size() + 1);
        BorrowRecord record = new BorrowRecord(recordId, user, eq, borrowDate);
        records.add(record);

        System.out.println("Borrow successful: " + record);
        return record;
    }
}
