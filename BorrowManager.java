package letsdo;
import java.util.ArrayList;


public class BorrowManager {
    private final ArrayList<BorrowRecord> records = new ArrayList<>();
    private final UserManager userManager;
    private final InventoryManager inventoryManager;
    private final StatusManager statusManager;

    public BorrowManager(UserManager userManager,
                         InventoryManager inventoryManager,
                         StatusManager statusManager) {
        this.userManager = userManager;
        this.inventoryManager = inventoryManager;
        this.statusManager = statusManager;
    }

    public ArrayList<BorrowRecord> getRecords() {
        return records;
    }

    public boolean borrowEquipment(String userId, String equipmentId, String borrowDate) {
        User user = userManager.searchUser(userId);
        if (user == null) {
            System.out.println("Borrow denied: User not found (" + userId + ").");
            return false;
        }
        if (!user.canBorrow()) {
            System.out.println("Borrow denied: " + user.getFullName() + " is not eligible to borrow.");
            return false;
        }

        Equipment eq = inventoryManager.searchById(equipmentId);
        if (eq == null) {
            System.out.println("Borrow denied: Equipment not found (" + equipmentId + ").");
            return false;
        }
        if (eq.getStatus() != EquipmentStatus.AVAILABLE) {
            System.out.println("Borrow denied: Equipment is currently " + eq.getStatus().getLabel() + ".");
            return false;
        }

        try {
            statusManager.markAsBorrowed(eq);
        } catch (InventoryException e) {
            System.out.println("Borrow denied: " + e.getMessage());
            return false;
        }

        String recordId = String.format("BR-%03d", records.size() + 1);
        BorrowRecord record = new BorrowRecord(recordId, user, equipmentId, borrowDate);
        records.add(record);
        System.out.println("Success: " + user.getFullName() + " borrowed " + equipmentId + " on " + borrowDate + " [" + recordId + "].");
        return true;
    }

    public boolean returnEquipment(String userId, String equipmentId, String returnDate) {
        for (BorrowRecord record : records) {
            if (!record.isReturned()
                    && record.getUser().getUserId().equalsIgnoreCase(userId.trim())
                    && record.getEquipmentId().equalsIgnoreCase(equipmentId.trim())) {

                Equipment eq = inventoryManager.searchById(equipmentId);
                if (eq != null) {
                    try {
                        statusManager.markAsAvailable(eq);
                    } catch (InventoryException e) {
                        System.out.println("Return warning: " + e.getMessage());
                        return false;
                    }
                }

                record.markReturned(returnDate);
                System.out.println("Returned: " + equipmentId + " by " + record.getUser().getFullName() + " on " + returnDate + ".");
                return true;
            }
        }
        System.out.println("Error: No active borrow record found for user " + userId + " and equipment " + equipmentId + ".");
        return false;
    }
}