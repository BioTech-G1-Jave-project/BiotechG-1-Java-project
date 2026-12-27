import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DemoDataLoader {

    public static List<User> createSampleUsers() {
        List<User> users = new ArrayList<>();

        users.add(new Student("USR-01", "Abel Kebede", "abel.k@lab.edu", "Biology", true, "ST-01", 1, true));
        users.add(new Student("USR-02", "Bethelhem Tadesse", "bethel.t@lab.edu", "Chemistry", true, "ST-02", 1, true));
        users.add(new Student("USR-03", "Dawit Mekonnen", "dawit.m@lab.edu", "Physics", true, "ST-03", 1, true));
        users.add(new Student("USR-04", "Selamawit Girma", "selam.g@lab.edu", "Biology", true, "ST-04", 1, true));
        users.add(new Student("USR-05", "Yonas Alemu", "yonas.a@lab.edu", "Electronics", true, "ST-05", 1, true));
        users.add(new Student("USR-06", "Hanna Bekele", "hanna.b@lab.edu", "Chemistry", true, "ST-06", 1, true));
        users.add(new Student("USR-07", "Nahom Tesfaye", "nahom.t@lab.edu", "Physics", false, "ST-07", 1, true));
        users.add(new Student("USR-08", "Meron Wolde", "meron.w@lab.edu", "Biology", true, "ST-08", 1, true));

        users.add(new Faculty("USR-09", "Dr. Kebede Haile", "khaile@lab.edu", "Biology", true));
        users.add(new Faculty("USR-10", "Dr. Rahel Solomon", "rsolomon@lab.edu", "Chemistry", true));
        users.add(new Faculty("USR-11", "Prof. Samuel Worku", "sworku@lab.edu", "Physics", true));
        users.add(new Faculty("USR-12", "Dr. Tigist Abebe", "tabebe@lab.edu", "Electronics", true));

        users.add(new Technician("USR-13", "Biniyam Assefa", "biniyam.a@lab.edu", "Lab Operations", true));
        users.add(new Technician("USR-14", "Mekdes Lemma", "mekdes.l@lab.edu", "Lab Operations", true));
        users.add(new Technician("USR-15", "Elias Degu", "elias.d@lab.edu", "Maintenance", true));

        return users;
    }

    public static List<Equipment> createSampleEquipment() {
        List<Equipment> equipmentList = new ArrayList<>();

        String[] names = {
            "Optical Microscope", "Digital Centrifuge", "Analytical Balance", "Hot Plate Stirrer",
            "Spectrophotometer", "Autoclave Sterilizer", "pH Meter", "Incubator Shaker",
            "Oscilloscope", "Function Generator", "DC Power Supply", "Multimeter Bench",
            "Fume Hood Blower", "Water Bath", "Vortex Mixer", "Magnetic Stirrer",
            "Micropipette Set", "Bunsen Burner Kit", "Refractometer", "Colorimeter",
            "Thermal Cycler", "Gel Electrophoresis Unit", "Vacuum Pump", "Soldering Station",
            "Stereo Microscope"
        };

        String[] categories = {
            "Microscopy", "Separation", "Measurement", "Heating",
            "Analysis", "Sterilization", "Chemistry", "Biology",
            "Electronics", "Electronics", "Electronics", "Electronics",
            "Safety", "Heating", "Mixing", "Mixing",
            "Liquid Handling", "Heating", "Optics", "Analysis",
            "Biotech", "Biotech", "Lab Gear", "Electronics",
            "Microscopy"
        };

        for (int i = 0; i < names.length; i++) {
            String id = String.format("EQ-%04d", i + 1);
            String room = "Room " + (101 + (i % 5));
            String shelf = "Shelf " + (char) ('A' + (i % 4)) + ((i % 3) + 1);
            Location loc = new Location(1, 1, 101 + i % 5);
            equipmentList.add(new Equipment(id, names[i], categories[i], "", "Unknown", "Unknown", "", loc, true, EquipmentStatus.AVAILABLE));
        }

        return equipmentList;
    }

    public static List<Consumable> createSampleConsumables() {
        List<Consumable> consumables = new ArrayList<>();
        Location loc = new Location(1, 1, 101);

        consumables.add(new Consumable("CON-001", "Laboratory Gloves", "Safety", loc, 4, 15));
        consumables.add(new Consumable("CON-002", "Glass Test Tubes", "Glassware", loc, 40, 20));
        consumables.add(new Consumable("CON-003", "Petri Dishes", "Biology", loc, 8, 12));
        consumables.add(new Consumable("CON-004", "Distilled Water Bottles", "Reagents", loc, 25, 10));

        return consumables;
    }

    public static List<BorrowRecord> createSampleBorrowRecords(List<User> users, List<Equipment> equipment) {
        List<BorrowRecord> records = new ArrayList<>();
        LocalDate baseDate = LocalDate.of(2026, 12, 1);

        for (int i = 0; i < 10; i++) {
            User borrower = users.get(i % 6);
            Equipment item = equipment.get(i);
            records.add(new BorrowRecord(borrower, item.getId(), baseDate.plusDays(i).toString(), "BR-DEMO-" + (i+1)));
        }

        return records;
    }
}
