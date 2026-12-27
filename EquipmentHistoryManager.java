
import java.util.ArrayList;
import java.io.*;

public class EquipmentHistoryManager implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    private ArrayList<EquipmentHistory> historyList =
            new ArrayList<>();

    /** Add a history record */
    public void addHistory(EquipmentHistory history) {

        if (history == null) {
            System.out.println("Invalid history record.");
            return;
        }

        historyList.add(history);
        System.out.println("Equipment history added successfully.");
    }

    /**  Display all history records */
    public void viewAllHistory() {

        if (historyList.isEmpty()) {
            System.out.println("No equipment history found.");
            return;
        }

        for (EquipmentHistory history : historyList) {
            history.displayHistory();
        }
    }

    // Search history by equipment ID
    public void searchHistoryByEquipment(String equipmentId) {

        boolean found = false;

        for (EquipmentHistory history : historyList) {

            if (history.getEquipmentId().equalsIgnoreCase(equipmentId)) {
                history.displayHistory();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No history found for this equipment.");
        }
    }

    // Get all history records
    public ArrayList<EquipmentHistory> getHistoryList() {
        return historyList;
    }

    // Save equipment history to a file
    public void saveHistory() {

        try (ObjectOutputStream output =
                new ObjectOutputStream(
                    new FileOutputStream("equipment_history.dat"))) {

            output.writeObject(historyList);

            System.out.println("Equipment history saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving history: " + e.getMessage());
        }
    }

    // Load equipment history from a file
    @SuppressWarnings("unchecked")
    public void loadHistory() {

        File file = new File("equipment_history.dat");

        if (!file.exists()) {
            System.out.println("No saved history found.");
            return;
        }

        try (ObjectInputStream input =
                new ObjectInputStream(
                    new FileInputStream(file))) {

            ArrayList<EquipmentHistory> savedHistory =
                    (ArrayList<EquipmentHistory>) input.readObject();

            historyList.clear();
            historyList.addAll(savedHistory);

            System.out.println("Equipment history loaded successfully.");

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading history: " + e.getMessage());
        }
    }

}
