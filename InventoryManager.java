import java.util.ArrayList;
import java.util.HashMap;
public class InventoryManager {
    private ArrayList<Equipment> equipmentList = new ArrayList<Equipment>();
    private ArrayList<Consumable> consumableList = new ArrayList<Consumable>();
    private HashMap<String, Equipment> equipmentMap = new HashMap<>();

   public void addEquipment(Equipment equipment)
        throws InvalidEquipmentException {

    if (equipment == null) {
        throw new InvalidEquipmentException("Equipment cannot be null.");
    }

    validateEquipment(equipment);

    equipmentList.add(equipment);

    equipmentMap.put(equipment.getEquipmentId(), equipment);

    System.out.println("Equipment added successfully.");
}

    public boolean addConsumable(Consumable consumable) {
        if (consumable == null) {
            System.out.println("  Reason: Consumable record is missing (null).");
            return false;
        }
        consumableList.add(consumable);
        return true;
    }

    public void displayAllEquipment() {
        System.out.println("---------- REGISTERED EQUIPMENT (" + equipmentList.size() + ") ----------");
        if (equipmentList.size() == 0) {
            System.out.println("No equipment registered yet.");
            System.out.println();
            return;
        }
        for (int i = 0; i < equipmentList.size(); i++) {
            equipmentList.get(i).displayInfo();
        }
    }

    public void displayAllConsumables() {
        System.out.println("---------- REGISTERED CONSUMABLES (" + consumableList.size() + ") ----------");
        if (consumableList.size() == 0) {
            System.out.println("No consumables registered yet.");
            System.out.println();
            return;
        }
        for (int i = 0; i < consumableList.size(); i++) {
            consumableList.get(i).displayInfo();
        }
    }

    public int getEquipmentCount() {
        return equipmentList.size();
    }

    public boolean equipmentIdExists(String id) {
        if (id == null) {
            return false;
        }
        for (int i = 0; i < equipmentList.size(); i++) {
            if (equipmentList.get(i).getId().equalsIgnoreCase(id.trim())) {
                return true;
            }
        }
        return false;
    }

    private String checkEquipment(Equipment equipment) {
        if (equipment == null) {
            return "Equipment record is missing (null).";
        }

        String id = equipment.getId();
        if (isBlank(id)) {
            return "Equipment ID is empty. Please use an ID such as EQ-0001.";
        }
        if (!hasValidIdFormat(id)) {
            return "Equipment ID '" + id
                    + "' has the wrong format. Use EQ- followed by 4 digits, for example EQ-0001.";
        }
        if (equipmentIdExists(id)) {
            return "Equipment ID '" + id
                    + "' already exists. Every equipment item needs a unique ID.";
        }
        if (isBlank(equipment.getName())) {
            return "Equipment name cannot be empty or blank (ID: " + id + ").";
        }
        if (isBlank(equipment.getCategory())) {
            return "Equipment category cannot be empty or blank (ID: " + id + ").";
        }
        if (equipment.getLocation() == null) {
            return "Equipment location is missing (ID: " + id + ").";
        }
        if (!equipment.getLocation().isValid()) {
            return "Equipment location is not valid (ID: " + id + "). Building must be 1 to "
                    + Location.MAX_BUILDINGS + "; floor and room must be 1 or higher.";
        }
        if (equipment.getStatus() == null) {
            return "Equipment status is missing (ID: " + id + ").";
        }
        return null;
    }

    private boolean hasValidIdFormat(String id) {
        if (id.length() != 7) {
            return false;
        }
        if (!id.startsWith("EQ-")) {
            return false;
        }

        for (int i = 3; i < 7; i++) {
            char c = id.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    private boolean isBlank(String text) {
        return text == null || text.trim().length() == 0;
    }

    public Equipment searchById(String id) {
        if (isBlank(id)) {
            return null;
        }
        String searchText = id.trim();
        for (int i = 0; i < equipmentList.size(); i++) {
            Equipment equipment = equipmentList.get(i);
            if (equipment.getId().equalsIgnoreCase(searchText)) {
                return equipment;
            }
        }
        return null;
    }

    public ArrayList<Equipment> searchByName(String text) {
        ArrayList<Equipment> results = new ArrayList<Equipment>();
        if (isBlank(text)) {
            return results;
        }
        String searchText = text.trim().toLowerCase();
        for (int i = 0; i < equipmentList.size(); i++) {
            Equipment equipment = equipmentList.get(i);
            if (equipment.getName().toLowerCase().contains(searchText)) {
                results.add(equipment);
            }
        }
        return results;
    }

    public ArrayList<Equipment> searchByCategory(String text) {
        ArrayList<Equipment> results = new ArrayList<Equipment>();
        if (isBlank(text)) {
            return results;
        }
        String searchText = text.trim().toLowerCase();
        for (int i = 0; i < equipmentList.size(); i++) {
            Equipment equipment = equipmentList.get(i);
            if (equipment.getCategory().toLowerCase().contains(searchText)) {
                results.add(equipment);
            }
        }
        return results;
    }

    public void displaySearchResults(String heading, ArrayList<Equipment> results) {
        System.out.println(">>> " + heading + " -> " + results.size() + " result(s)");
        if (results.size() == 0) {
            System.out.println("    No equipment found.");
            System.out.println();
            return;
        }
        for (int i = 0; i < results.size(); i++) {
            results.get(i).displayInfo();
        }
    }
}
