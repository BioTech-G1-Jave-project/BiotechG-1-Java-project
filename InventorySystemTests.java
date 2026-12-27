import java.time.LocalDate;
import java.nio.file.*;
public class InventorySystemTests {
    private static int passed;
    static void check(boolean ok,String name){if(!ok)throw new AssertionError(name);passed++;System.out.println("PASS: "+name);}
    interface Action{void run() throws Exception;}
    static void rejects(Action action,String name)throws Exception{try{action.run();}catch(IllegalArgumentException|IllegalStateException|InvalidUserException|InvalidEquipmentException e){check(true,name);return;}throw new AssertionError(name);}
    public static void main(String[] args)throws Exception{
        BackendState s=new BackendState(); LocalDate date=LocalDate.of(2026,12,1);
        User a=new Student("U1","Abel","abel@lab.edu","Biology",true,"ST1",2,true);
        User b=new Student("U2","Sara","sara@lab.edu","Biology",true,"ST2",2,true);
        User tech=new Technician("T1","Tech","tech@lab.edu","Lab",true);
        User blocked=new Students("U3","No clearance","no@lab.edu","Lab",true,"ST3",1,false);
        for(User u:new User[]{a,b,tech,blocked})s.users.addUser(u);
        check(s.users.searchUser("u1")==a,"Case insensitive user lookup");
        rejects(()->s.users.addUser(a),"Duplicate user rejected");
        check(!new UserPermissions().canBorrow(blocked),"Safety clearance required");
        check(!new UserPermissions().canManageInventory(a),"Student cannot manage inventory");
        check(new UserPermissions().canManageInventory(tech),"Technician permission");
        Equipment eq=SampleData.createSampleEquipment().get(0);s.inventory.addEquipment(eq);
        rejects(()->s.inventory.addEquipment(eq),"Duplicate equipment rejected");
        rejects(()->new Location(4,1,1),"Invalid location rejected");
        rejects(()->new Equipment("EQ-0002"," ","Optics","","M","M","",new Location(1,1,1),true,EquipmentStatus.AVAILABLE),"Blank equipment name rejected");
        check(s.inventory.searchByName("MICRO").size()==1,"Equipment search");
        check(s.inventory.searchByCategory("imaging").size()==1,"Category search");
        Consumable c=new Consumable("CON-001","Gloves","Safety",new Location(1,1,1),5,10);
        check(s.inventory.addConsumable(c),"Add consumable");check(!s.inventory.addConsumable(c),"Duplicate consumable rejected");
        check(new LowStockAlertSystem().generateAlerts(s.inventory.getAllConsumables()).size()==1,"Low stock alert");
        check(!s.borrow("U3",eq.getId(),date),"Uncleared student denied");
        rejects(()->s.reservations.reserveEquipment(b,eq,date),"Available equipment cannot be reserved");
        check(s.borrow("U1",eq.getId(),date),"Borrow available equipment");
        check(eq.getStatus()==EquipmentStatus.BORROWED,"Borrow status");
        check(!s.borrow("U2",eq.getId(),date),"Double borrowing denied");
        s.reservations.reserveEquipment(b,eq,date);s.reservations.reserveEquipment(a,eq,date);
        check(s.reservations.getNextInQueue(eq.getId()).getUserId().equals("U2"),"FIFO reservation");
        rejects(()->s.reservations.reserveEquipment(b,eq,date),"Duplicate reservation denied");
        check(!s.returnEquipment("U2",eq.getId(),date),"Wrong borrower cannot return");
        rejects(()->s.returnEquipment("U1",eq.getId(),date.minusDays(1)),"Invalid return date denied");
        check(s.returnEquipment("U1",eq.getId(),date),"Return equipment");
        check(eq.isAvailableForStudents(),"Student access flag preserved");
        check(!s.borrow("U1",eq.getId(),date),"Reservation priority enforced");
        check(s.borrow("U2",eq.getId(),date),"First reservation can borrow");
        check(s.reservations.cancelReservation(eq.getId(),"U1"),"Cancel reservation");
        check(s.returnEquipment("U2",eq.getId(),date),"Second return");
        check(!s.returnEquipment("U2",eq.getId(),date),"Repeated return denied");
        check(!new StatusManager().updateStatus(a,eq,EquipmentStatus.OUT_OF_SERVICE),"Unauthorized status change denied");
        check(!new StatusManager().updateStatus(tech,eq,"nonsense"),"Invalid status denied");
        MaintenanceRecord m=s.maintenance.scheduleMaintenance(eq,date,30,tech,"Cleaning","In Progress");
        check(m.getNextDueDate().equals(date.plusDays(30)),"Maintenance due date");
        check(!s.borrow("U1",eq.getId(),date),"Maintenance blocks borrowing");
        check(s.maintenance.completeMaintenance(eq,tech),"Maintenance completion");
        check(eq.getStatus()==EquipmentStatus.AVAILABLE,"Maintenance status restored");
        Path dir=Files.createTempDirectory("lab-test");Path file=dir.resolve("state.dat");
        try{s.save(file);BackendState loaded=BackendState.load(file);
            check(loaded.users.getUsers().size()==4,"User persistence");
            check(loaded.inventory.searchById(eq.getId()).getMaintenanceRequirements().size()==1,"Inventory metadata persistence");
            check(loaded.inventory.getAllConsumables().get(0).getQuantity()==5,"Consumable persistence");
            check(loaded.records.getAllRecords().size()==2,"Borrow history persistence");
            check(loaded.maintenance.getAllRecords().size()==1,"Maintenance persistence");
            check(loaded.history.getHistoryList().size()==4,"Equipment history persistence");
        }finally{Files.deleteIfExists(file);Files.deleteIfExists(dir);}
        System.out.println("Passed: "+passed+"; Failed: 0");
    }
}
