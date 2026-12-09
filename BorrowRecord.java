import java.io.Serializable;

public class BorrowRecord implements Serializable {

    private static final long serialVersionUID = 1L;
	private User user;
	private String equipmentId;
	private String borrowDate;
	private String returnDate; 
	private boolean returned;
	public BorrowRecord(User user,String equipmentId,String borrowDate){
		this.borrowDate = borrowDate;
		this.equipmentId = equipmentId;
		this.user = user;
		this.returnDate = "Not Returned";
	    this.returned = false;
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
	return returnDate; }
public boolean isReturned() {
	
	return returned; }

public void markReturned(String returnDate) {
    this.returnDate = returnDate;
    this.returned = true;
}
public void printRecord() {
	System.out.println("User: " + user.getFullName());
	
	System.out.println("Equipment ID: " + equipmentId);
	
	System.out.println("Borrow Date: " + borrowDate);
	System.out.println("Return Date: " + returnDate);
	System.out.println("Returned: " + returned);
	
	
}
}
