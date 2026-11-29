import java.util.ArrayList;

public class SampleData {
    public static ArrayList<Equipment> createSampleEquipment() {
        ArrayList<Equipment> list = new ArrayList<Equipment>();

        Equipment microscope = new Equipment("EQ-0001", "Compound Microscope", "Imaging",
                "Binocular compound microscope for slides", "Olympus", "CX23",
                "2022-03-15", new Location(1, 1, 2), true,
                EquipmentStatus.AVAILABLE);
        microscope.addMaintenanceRequirement(new MaintenanceRequirement(
                "Clean lenses and check light source", 180,
                "2026-09-01", "2027-02-28", "Use lens paper only"));
        list.add(microscope);

        Equipment computer = new Equipment("EQ-0002", "Desktop Computer", "Computing",
                "Workstation for data analysis", "Dell", "OptiPlex 7090",
                "2021-09-10", new Location(2, 1, 1), true,
                EquipmentStatus.AVAILABLE);
        computer.addMaintenanceRequirement(new MaintenanceRequirement(
                "Install software updates and clean dust", 90,
                "2026-10-15", "2027-01-13", "Back up data first"));
        list.add(computer);

        Equipment centrifuge = new Equipment("EQ-0003", "High-Speed Centrifuge", "Sample Preparation",
                "Benchtop centrifuge for small tubes", "Eppendorf", "5424",
                "2020-06-20", new Location(1, 2, 3), false,
                EquipmentStatus.CALIBRATION_REQUIRED);
        centrifuge.addMaintenanceRequirement(new MaintenanceRequirement(
                "Calibrate rotor speed", 365,
                "2025-11-20", "2026-11-20", "Calibration must be done by a technician"));
        centrifuge.addMaintenanceRequirement(new MaintenanceRequirement(
                "Inspect rotor for cracks", 90,
                "2026-08-30", "2026-11-28", "Stop using the rotor if any crack is found"));
        list.add(centrifuge);

        Equipment refrigerator = new Equipment("EQ-0004", "Laboratory Refrigerator", "Storage",
                "Refrigerator for reagents and samples", "Thermo Fisher", "TSX",
                "2019-01-12", new Location(3, 1, 4), false,
                EquipmentStatus.AVAILABLE);
        refrigerator.addMaintenanceRequirement(new MaintenanceRequirement(
                "Check temperature and clean door seals", 30,
                "2026-11-01", "2026-12-01", "Keep between 2 and 8 degrees C"));
        list.add(refrigerator);

        Equipment balance = new Equipment("EQ-0005", "Analytical Balance", "Measurement",
                "Precision balance, 0.1 mg resolution", "Mettler Toledo", "ME204",
                "2023-02-08", new Location(1, 1, 1), true,
                EquipmentStatus.BORROWED);
        list.add(balance);

        return list;
    }

    public static ArrayList<Consumable> createSampleConsumables() {
        ArrayList<Consumable> list = new ArrayList<Consumable>();

        list.add(new Consumable("CON-0001", "Nitrile Gloves", "Protective Equipment",
                "Disposable powder-free gloves, size M", 500, "pieces",
                "2028-05-31", 100, new Location(1, 1, 1)));

        list.add(new Consumable("CON-0002", "Ethanol 70%", "Chemicals",
                "Disinfectant solution", 12, "bottles (1 L)",
                "2027-03-01", 5, new Location(2, 2, 2)));

        list.add(new Consumable("CON-0003", "Test Tubes 15 mL", "Glassware",
                "Borosilicate glass test tubes", 200, "pieces",
                null, 50, new Location(3, 1, 2)));

        return list;
    }
}
