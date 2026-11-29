package sitlab;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class InventoryFileManager {

    // Save every equipment item as one line: id,name,category,status,building,room,shelf
    public static void saveInventory(ArrayList<Equipment> inventory, String fileName) {
        PrintWriter writer = null;
        try {
            writer = new PrintWriter(fileName);
            for (Equipment eq : inventory) {
                Location loc = eq.getLocation();
                writer.println(eq.getEquipmentId() + ","
                        + eq.getName() + ","
                        + eq.getCategory() + ","
                        + eq.getStatus() + ","
                        + loc.getBuilding() + ","
                        + loc.getRoom() + ","
                        + loc.getShelf());
            }
            System.out.println("Inventory saved to " + fileName);
        } catch (FileNotFoundException e) {
            System.out.println("Could not save file: " + e.getMessage());
        } finally {
            if (writer != null) {
                writer.close(); // Always close the file
            }
        }
    }

    // Read inventory.txt and rebuild the ArrayList of Equipment
    public static ArrayList<Equipment> loadInventory(String fileName) {
        ArrayList<Equipment> inventory = new ArrayList<Equipment>();
        File file = new File(fileName);

        // First time running: file does not exist yet, so return an empty list
        if (!file.exists()) {
            return inventory;
        }

        Scanner reader = null;
        try {
            reader = new Scanner(file);
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] parts = line.split(","); // Break the line into 7 pieces

                if (parts.length == 7) {
                    Location loc = new Location(parts[4], parts[5], parts[6]);
                    Equipment eq = new Equipment(parts[0], parts[1], parts[2], loc);
                    eq.setStatus(parts[3]); // Restore the exact saved status
                    inventory.add(eq);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Could not load file: " + e.getMessage());
        } finally {
            if (reader != null) {
                reader.close(); // Always close the reader
            }
        }
        return inventory;
    }
}
