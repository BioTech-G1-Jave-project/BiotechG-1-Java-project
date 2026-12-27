import java.util.ArrayList;
import java.util.HashMap;

public class InventoryManager implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
   private final ArrayList<Equipment> equipmentList = new ArrayList<>();
   private final ArrayList<Consumable> consumableList = new ArrayList<>();
   private final HashMap<String, Equipment> equipmentMap = new HashMap<>();

  public void addEquipment(Equipment equipment)
        throws InvalidEquipmentException {

    if (equipment == null) {
        throw new InvalidEquipmentException("Equipment cannot be null.");
    }

   String error = checkEquipment(equipment);

if (error != null) {
    throw new InvalidEquipmentException(error);
}

    equipmentList.add(equipment);

   equipmentMap.put(
    equipment.getId().trim().toUpperCase(),
    equipment
    );

    System.out.println("Equipment added successfully.");
}
    /** Rejects missing consumable records. Rejects empty IDs. Prevents duplicate IDs, even if the letter case differs. Adds the consumable only after validation.*/
  
    public boolean addConsumable(Consumable consumable) {
    if (consumable == null) {
        System.out.println("Reason: Consumable record is missing (null).");
        return false;
    }

    if (isBlank(consumable.getId())) {
        System.out.println("Reason: Consumable ID cannot be empty.");
        return false;
    }
       String id = consumable.getId().trim();

if (id.length() != 7 || !id.toUpperCase().startsWith("CON-")) {
    System.out.println("Reason: Consumable ID must use the format CON-001.");
    return false;
}

for (int i = 4; i < 7; i++) {
    if (!Character.isDigit(id.charAt(i))) {
        System.out.println("Reason: Consumable ID must use the format CON-001.");
        return false;
    }
}
        if (isBlank(consumable.getName())) {
    System.out.println("Reason: Consumable name cannot be empty.");
    return false;
}

if (isBlank(consumable.getCategory())) {
    System.out.println("Reason: Consumable category cannot be empty.");
    return false;
}
if (consumable.getLocation() == null) {
    System.out.println("Reason: Consumable location cannot be missing.");
    return false;
}

if (!consumable.getLocation().isValid()) {
    System.out.println("Reason: Consumable location is invalid.");
    return false;
}
        if (consumable.getQuantity() < 0) {
    System.out.println("Reason: Consumable quantity cannot be negative.");
    return false;
}

if (consumable.getMinimumThreshold() < 0) {
    System.out.println("Reason: Minimum threshold cannot be negative.");
    return false;
}
    for (Consumable existing : consumableList) {
    if (existing != null && existing.getId() != null &&
            existing.getId().trim().equalsIgnoreCase(consumable.getId().trim())) {
        System.out.println("Reason: Consumable ID already exists.");
        return false;
    }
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
    if (id == null || id.trim().isEmpty()) {
        return false;
    }

    return equipmentMap.containsKey(id.trim().toUpperCase());
}

    private String checkEquipment(Equipment equipment) {
        if (equipment == null) {
            return "Equipment record is missing (null).";
        }

        String id = equipment.getId();

   if (isBlank(id)) {
       return "Equipment ID is empty. Please use an ID such as EQ-0001.";
      }

      id = id.trim();
       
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
      if (!id.toUpperCase().startsWith("EQ-")) {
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
    if (id == null || id.trim().isEmpty()) {
        return null;
    }
    return equipmentMap.get(id.trim().toUpperCase());
}

  public ArrayList<Equipment> searchByName(String text) {
    ArrayList<Equipment> results = new ArrayList<>();

    if (isBlank(text)) {
        return results;
    }

    String searchText = text.trim().toLowerCase();

    for (int i = 0; i < equipmentList.size(); i++) {
        Equipment equipment = equipmentList.get(i);

        if (equipment.getName() != null &&
                equipment.getName().toLowerCase().contains(searchText)) {
            results.add(equipment);
        }
    }

    return results;
}
   public ArrayList<Equipment> searchByCategory(String text) {
    ArrayList<Equipment> results = new ArrayList<>();

    if (isBlank(text)) {
        return results;
    }

    String searchText = text.trim().toLowerCase();

    for (int i = 0; i < equipmentList.size(); i++) {
        Equipment equipment = equipmentList.get(i);

        if (equipment.getCategory() != null &&
                equipment.getCategory().toLowerCase().contains(searchText)) {
            results.add(equipment);
        }
    }

    return results;
}
  public void displaySearchResults(String heading, ArrayList<Equipment> results) {
    if (results == null) {
        System.out.println("Search results are unavailable.");
        return;
    }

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

// Returns a copy of all equipment records
public ArrayList<Equipment> getAllEquipment() {
    return new ArrayList<>(equipmentList);
}

// Returns a copy of all consumable records
public ArrayList<Consumable> getAllConsumables() {
    return new ArrayList<>(consumableList);
}

}
