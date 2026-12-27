import java.util.ArrayList;
public class BorrowManager { 
    private final UserManager users; private final InventoryManager inventory; private final BorrowRecordManager records;
    public BorrowManager(UserManager users,InventoryManager inventory,StatusManager status){this(users,inventory,new BorrowRecordManager());}
    public BorrowManager(UserManager users,InventoryManager inventory,BorrowRecordManager records){this.users=users;this.inventory=inventory;this.records=records;}
    public ArrayList<BorrowRecord> getRecords(){return records.getAllRecords();}
    public boolean borrowEquipment(String userId,String equipmentId,String date){
        try{return records.borrowEquipment(users.searchUser(userId),equipmentId,inventory,date,"BR-"+java.util.UUID.randomUUID());}
        catch(EquipmentUnavailableException e){return false;}
    }
    public boolean returnEquipment(String userId,String equipmentId,String date){
        for(BorrowRecord r:getRecords())if(!r.isReturned()&&r.getUser().getUserId().equalsIgnoreCase(userId)&&r.getEquipmentId().equalsIgnoreCase(equipmentId))return records.returnEquipment(r.getRecordId(),inventory,date);
        return false;
    }
}
