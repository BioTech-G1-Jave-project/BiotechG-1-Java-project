import java.io.Serializable;

public class BorrowRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    private String recordId;
    private User user;
    private String equipmentId;
    private String borrowDate;
    private String returnDate;
    private boolean returned;

    public BorrowRecord(User user, String equipmentId,
                        String borrowDate, String recordId) {

        this.user = user;
        this.equipmentId = equipmentId;
        this.borrowDate = borrowDate;
        this.recordId = recordId;
        this.returnDate = "Not Returned";
        this.returned = false;
    }

    public String getRecordId() {
        return recordId;
    }

    public User getUser() {
        return user;
    }

    public String getEquipmentId() {
        return equipmentId;
    }

    public String getBorrowDate() {
        return borrowDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public boolean isReturned() {
        return returned;
    }

    public void markReturned(String returnDate) {
        this.returnDate = returnDate;
        this.returned = true;
    }

    public void printRecord() {
        System.out.println("Record ID: " + recordId);
        System.out.println("User: " + user.getFullName());
        System.out.println("Equipment ID: " + equipmentId);
        System.out.println("Borrow Date: " + borrowDate);
        System.out.println("Return Date: " + returnDate);
        System.out.println("Returned: " + returned);
    }
}
