import java.time.LocalDate;
public class BorrowService {
    private final BorrowManager manager;
    public BorrowService(BorrowManager manager){this.manager=manager;}
    public boolean borrowEquipment(String userId,String equipmentId,LocalDate date){return manager.borrowEquipment(userId,equipmentId,date.toString());}
    public boolean returnEquipment(String userId,String equipmentId,LocalDate date){return manager.returnEquipment(userId,equipmentId,date.toString());}
}
