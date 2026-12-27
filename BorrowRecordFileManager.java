import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class BorrowRecordFileManager {

    public static void saveRecords(ArrayList<BorrowRecord> records, String fileName) {
        try (PrintWriter writer = new PrintWriter(new File(fileName))) {
            for (BorrowRecord rec : records) {
                String userId = (rec.getUser() != null) ? rec.getUser().getUserId() : "";
                writer.println(String.join("|",
                        safe(rec.getRecordId()),
                        safe(userId),
                        safe(rec.getEquipmentId()),
                        safe(rec.getBorrowDate()),
                        safe(rec.getReturnDate()),
                        String.valueOf(rec.isReturned())));
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error saving borrow records: " + e.getMessage());
        }
    }

    public static ArrayList<BorrowRecord> loadRecords(String fileName, UserManager userManager) {
        ArrayList<BorrowRecord> loaded = new ArrayList<>();
        File file = new File(fileName);
        if (!file.exists()) {
            return loaded;
        }

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split("\\|", -1);
                if (parts.length < 6) {
                    continue;
                }
                String recordId = parts[0];
                User user = userManager.searchUser(parts[1]);
                String equipmentId = parts[2];
                String borrowDate = parts[3];
                String returnDate = parts[4];
                boolean returned = Boolean.parseBoolean(parts[5]);

                if (user != null) {
                    BorrowRecord record = new BorrowRecord( user, equipmentId, borrowDate,recordId);
                    if (returned) {
                        record.markReturned(returnDate);
                    }
                    loaded.add(record);
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error loading borrow records: " + e.getMessage());
        }
        return loaded;
    }

    private static String safe(String s) {
        return s == null ? "" : s.replace("|", "/");
    }
}
/**shusdg;vyavyudfh**/
