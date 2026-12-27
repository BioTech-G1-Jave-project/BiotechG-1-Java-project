import java.io.*;
import java.nio.file.*;
/** Single local application state. Save explicitly after successful operations. */
public class BackendState implements Serializable {
    private static final long serialVersionUID=1L;
    public final UserManager users=new UserManager();
    public final InventoryManager inventory=new InventoryManager();
    public final BorrowRecordManager records=new BorrowRecordManager();
    public final ReservationManager reservations=new ReservationManager();
    public final MaintenanceManager maintenance=new MaintenanceManager();
    public final EquipmentHistoryManager history=new EquipmentHistoryManager();
    // Nullable on older serialized state files; initialize lazily for upgrades.
    private java.util.LinkedHashMap<String,User> pendingRegistrations;
    public java.util.Map<String,User> pendingRegistrations(){
        if(pendingRegistrations==null)pendingRegistrations=new java.util.LinkedHashMap<>();
        return pendingRegistrations;
    }
    private java.util.LinkedHashMap<String,RecoveryRequest> recoveryRequests;
    public java.util.Map<String,RecoveryRequest> recoveryRequests(){
        if(recoveryRequests==null)recoveryRequests=new java.util.LinkedHashMap<>();
        return recoveryRequests;
    }
    public boolean borrow(String userId,String equipmentId,java.time.LocalDate date){
        ReservationRecord next=reservations.getNextInQueue(equipmentId);
        if(next!=null&&!next.getUserId().equalsIgnoreCase(userId))return false;
        if(!borrowing().borrowEquipment(userId,equipmentId,date.toString()))return false;
        if(next!=null)reservations.cancelReservation(equipmentId,userId);
        history.addHistory(new EquipmentHistory(equipmentId,"Borrowed",date.toString(),"Equipment checked out",userId));return true;
    }
    public boolean returnEquipment(String userId,String equipmentId,java.time.LocalDate date){
        if(!borrowing().returnEquipment(userId,equipmentId,date.toString()))return false;
        history.addHistory(new EquipmentHistory(equipmentId,"Returned",date.toString(),"Equipment returned",userId));return true;
    }
    public BorrowManager borrowing(){return new BorrowManager(users,inventory,records);}
    public void save(Path path) throws IOException {
        Path target=path.toAbsolutePath(); Files.createDirectories(target.getParent());
        Path temp=Files.createTempFile(target.getParent(),"lab-state-",".tmp");
        try {try(ObjectOutputStream out=new ObjectOutputStream(Files.newOutputStream(temp))){out.writeObject(this);}
            try{Files.move(temp,target,StandardCopyOption.ATOMIC_MOVE,StandardCopyOption.REPLACE_EXISTING);}catch(AtomicMoveNotSupportedException e){Files.move(temp,target,StandardCopyOption.REPLACE_EXISTING);}
        }finally{Files.deleteIfExists(temp);}
    }
    public static BackendState load(Path path) throws IOException,ClassNotFoundException {
        if(!Files.exists(path))return new BackendState();
        try(ObjectInputStream in=new ObjectInputStream(Files.newInputStream(path))){Object o=in.readObject();if(!(o instanceof BackendState s))throw new IOException("Invalid state file");return s;}
    }
}
