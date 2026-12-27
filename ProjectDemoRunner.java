import java.time.LocalDate;
public class ProjectDemoRunner {
    public static void main(String[] args) throws Exception {
        UserManager users=new UserManager(); InventoryManager inventory=new InventoryManager();
        for(User u:DemoDataLoader.createSampleUsers())users.addUser(u);
        for(Equipment e:DemoDataLoader.createSampleEquipment())inventory.addEquipment(e);
        for(Consumable c:DemoDataLoader.createSampleConsumables())if(!inventory.addConsumable(c))throw new IllegalStateException("Invalid demo supplies");
        BorrowManager borrow=new BorrowManager(users,inventory,new StatusManager());
        Equipment eq=inventory.searchById("EQ-0001"); LocalDate today=LocalDate.now();
        System.out.println("Borrow: "+borrow.borrowEquipment("USR-01",eq.getId(),today.toString()));
        ReservationManager queue=new ReservationManager(); System.out.println("Reservation: "+queue.reserveEquipment(users.searchUser("USR-02"),eq,today));
        MaintenanceManager maintenance=new MaintenanceManager();System.out.println(maintenance.scheduleMaintenance(inventory.searchById("EQ-0002"),today,45,users.searchUser("USR-13"),"Rotor inspection and calibration","In Progress"));
        System.out.println("Equipment count: "+inventory.getEquipmentCount());new LowStockAlertSystem().printAlerts(inventory.getAllConsumables());
    }
}
