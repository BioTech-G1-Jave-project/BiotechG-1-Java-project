import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class BorrowManager {
    private final UserManager userManager;
    private final InventoryManager inventoryManager;
    private final BorrowRecordManager records;

    public BorrowManager(UserManager userManager,
                         InventoryManager inventoryManager,
                         StatusManager statusManager) {
        this(userManager, inventoryManager, new BorrowRecordManager());
    }

    public BorrowManager(UserManager userManager,
                         InventoryManager inventoryManager,
                         BorrowRecordManager records) {
        this.userManager = userManager;
        this.inventoryManager = inventoryManager;
        this.records = (records != null) ? records : new BorrowRecordManager();
    }

    public ArrayList<BorrowRecord> getRecords() {
        return records.getAllRecords();
    }

    public boolean borrowEquipment(String userId, String equipmentId, String borrowDate) {
        if (userId == null || equipmentId == null || borrowDate == null) {
            System.out.println("Borrow denied: User ID, equipment ID, and borrow date are required.");
            return false;
        }

        String cleanUserId = userId.trim();
        String cleanEquipmentId = equipmentId.trim();
        String cleanDate = borrowDate.trim();

        User user = userManager.searchUser(cleanUserId);
        if (user == null) {
            System.out.println("Borrow denied: User not found (" + cleanUserId + ").");
            return false;
        }
        if (!new UserPermissions().canBorrow(user)) {
            System.out.println("Borrow denied: " + user.getFullName() + " is not eligible to borrow.");
            return false;
        }

        Equipment eq = inventoryManager.searchById(cleanEquipmentId);
        if (eq == null) {
            System.out.println("Borrow denied: Equipment not found (" + cleanEquipmentId + ").");
            return false;
        }
        if (eq.getStatus() != EquipmentStatus.AVAILABLE) {
            System.out.println("Borrow denied: Equipment is currently " + eq.getStatus() + ".");
            return false;
        }
        if (!BorrowingEligibility.isEligible(user, eq)) {
            System.out.println("Borrow denied: " + user.getFullName() + " is not permitted to borrow " + eq.getId() + ".");
            return false;
        }

        String recordId = generateNextRecordId();
        try {
            boolean borrowed = records.borrowEquipment(user, eq.getId(), inventoryManager, cleanDate, recordId);
            if (!borrowed) {
                System.out.println("Borrow denied: Could not mark " + eq.getId() + " as borrowed.");
                return false;
            }
            System.out.println("Success: " + user.getFullName() + " borrowed " + eq.getId()
                    + " on " + cleanDate + " [" + recordId + "].");
            return true;
        } catch (EquipmentUnavailableException | DateTimeParseException | IllegalArgumentException e) {
            System.out.println("Borrow denied: " + e.getMessage());
            return false;
        }
    }

    public boolean returnEquipment(String userId, String equipmentId, String returnDate) {
        if (userId == null || equipmentId == null || returnDate == null) {
            System.out.println("Error: User ID, equipment ID, and return date are required.");
