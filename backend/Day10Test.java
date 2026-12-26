public class Day10Test {

	

    public static void main(String[] args) throws InvalidUserException {

        UserManager userManager = new UserManager();
        BorrowRecordManager recordManager = new BorrowRecordManager();

        // Create new a student object
        Student student = new Student(
            "U001",
            "Begna",
            "Begna@gmail.com",
            "Biotechnology",
            true,
            "ST001",
            2,
            true
        );

        // Add and save the student object
        userManager.addUser(student);
        userManager.saveUsers();

        // Create and save a borrowing record
        BorrowRecord record = new BorrowRecord(
            student,
            "EQ001",
            "2026-12-09",
            "BR001"
        );

        recordManager.addRecord(record);
        recordManager.saveRecords();

        System.out.println("\n--- Testing saved data ---");

        // Create new managers to simulate a program restart
        UserManager newUserManager = new UserManager();
        BorrowRecordManager newRecordManager = new BorrowRecordManager();

        newUserManager.loadUsers();
        newRecordManager.loadRecords();

        System.out.println("\n--- Loaded Users ---");
        newUserManager.viewUsers();

        System.out.println("\n--- Loaded Borrowing Records ---");
        newRecordManager.viewRecords();
    


	}

}
