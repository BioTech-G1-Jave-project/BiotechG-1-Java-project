
import java.util.ArrayList;
import java.util.function.Supplier;

public class Main {

    public static void main(String[] args) {

        InventoryManager manager = new InventoryManager();

        System.out.println("##### STEP 1: ADD SAMPLE DATA #####");

        ArrayList<Equipment> sampleEquipment =
                SampleData.createSampleEquipment();

        for (Equipment equipment : sampleEquipment) {
            tryToAdd(manager, () -> equipment,
                    "Add " + equipment.getId());
        }

        ArrayList<Consumable> sampleConsumables =
                SampleData.createSampleConsumables();

        for (Consumable consumable : sampleConsumables) {
            manager.addConsumable(consumable);
        }

        System.out.println();

        System.out.println("##### STEP 2: DISPLAY INVENTORY #####");

        manager.displayAllEquipment();
        manager.displayAllConsumables();

        System.out.println("##### STEP 3: VALIDATION TESTS #####");

        // Test duplicate equipment ID
        tryToAdd(manager,
                () -> new Equipment(
                        "EQ-0001",
                        "Another Microscope",
                        "Imaging",
                        "Same ID as the first microscope",
                        "Olympus",
                        "CX33",
                        "2024-01-05",
                        new Location(1, 1, 2),
                        true,
                        EquipmentStatus.AVAILABLE),
                "Duplicate ID (EQ-0001)");

        // Test blank equipment name
        tryToAdd(manager,
                () -> new Equipment(
                        "EQ-0006",
                        "   ",
                        "Heating",
                        "Name is only spaces",
                        "Memmert",
                        "WNB 14",
                        "2024-02-01",
                        new Location(2, 1, 3),
                        true,
                        EquipmentStatus.AVAILABLE),
                "Blank name");

        // Test incorrect equipment ID format
        tryToAdd(manager,
                () -> new Equipment(
                        "EQUIP-7",
                        "Vortex Mixer",
                        "Mixing",
                        "ID has the wrong format",
                        "IKA",
                        "MS 3",
                        "2024-03-01",
                        new Location(2, 1, 3),
                        true,
                        EquipmentStatus.AVAILABLE),
                "Wrong ID format");

        // Test missing location
        tryToAdd(manager,
                () -> new Equipment(
                        "EQ-0006",
                        "Water Bath",
                        "Heating",
                        "Location is missing",
                        "Memmert",
                        "WNB 14",
                        "2024-02-01",
                        null,
                        true,
                        EquipmentStatus.AVAILABLE),
                "Missing location");

        // Test invalid building number
        tryToAdd(manager,
                () -> new Equipment(
                        "EQ-0006",
                        "Water Bath",
                        "Heating",
                        "Building 4 does not exist",
                        "Memmert",
                        "WNB 14",
                        "2024-02-01",
                        new Location(4, 1, 3),
                        true,
                        EquipmentStatus.AVAILABLE),
                "Invalid building number (4)");

        // Test valid equipment record
        tryToAdd(manager,
                () -> new Equipment(
                        "EQ-0006",
                        "Water Bath",
                        "Heating",
                        "Thermostatic water bath",
                        "Memmert",
                        "WNB 14",
                        "2024-02-01",
                        new Location(2, 1, 3),
                        true,
                        EquipmentStatus.AVAILABLE),
                "Valid record EQ-0006");

        System.out.println("Equipment registered: "
                + manager.getEquipmentCount());

        System.out.println();

        System.out.println("##### STEP 4: SEARCH TESTS #####");

        Equipment found = manager.searchById("eq-0003");

        if (found == null) {
            System.out.println(
                    ">>> Search by ID 'eq-0003' -> not found");
        } else {
            System.out.println(
                    ">>> Search by ID 'eq-0003' -> found");
            found.displayInfo();
        }

        manager.displaySearchResults(
                "Search by name 'MICRO' (uppercase)",
                manager.searchByName("MICRO"));

        manager.displaySearchResults(
                "Search by category 'imaging' (lowercase)",
                manager.searchByCategory("imaging"));

        manager.displaySearchResults(
                "Search by name 'laser' (no match)",
                manager.searchByName("laser"));

        if (manager.searchById("EQ-9999") == null) {
            System.out.println(
                    ">>> Search by ID 'EQ-9999' -> not found");
        } else {
            System.out.println(
                    ">>> Search by ID 'EQ-9999' -> found");
        }
    }

    private static void tryToAdd(
            InventoryManager manager,
            Supplier<Equipment> equipmentSupplier,
            String testName) {

        System.out.println("Test: " + testName);

        try {
            Equipment equipment = equipmentSupplier.get();

            manager.addEquipment(equipment);

            System.out.println("  Result: ADDED successfully.");

        } catch (IllegalArgumentException |
                 InvalidEquipmentException e) {

            System.out.println("  Result: REJECTED.");
            System.out.println("  Reason: " + e.getMessage());
        }
    }
}
