import java.time.LocalDate;
import java.util.*;
public class MaintenanceManager implements java.io.Serializable {
    private static final long serialVersionUID=1L;
    private final ArrayList<MaintenanceRecord> records=new ArrayList<>();
    public MaintenanceRecord scheduleMaintenance(Equipment eq,LocalDate date,int days,User technician,String description,String status){
        if(!new UserPermissions().canManageInventory(technician)||eq==null||eq.getStatus()==EquipmentStatus.BORROWED)throw new IllegalStateException("Maintenance not permitted");
        if(records.stream().anyMatch(r->r.getEquipmentId().equalsIgnoreCase(eq.getId())&&r.getStatus().equals("In Progress")))throw new IllegalStateException("Maintenance already in progress");
        MaintenanceRecord r=new MaintenanceRecord(eq.getId(),date,days,technician.getFullName(),description,status);
        records.add(r); if(status.equals("In Progress"))eq.setStatus(EquipmentStatus.UNDER_MAINTENANCE);return r;
    }
    public boolean completeMaintenance(Equipment eq,User technician){if(!new UserPermissions().canManageInventory(technician)||eq==null||eq.getStatus()!=EquipmentStatus.UNDER_MAINTENANCE)return false;for(MaintenanceRecord r:records)if(r.getEquipmentId().equalsIgnoreCase(eq.getId())&&r.getStatus().equals("In Progress")){r.markCompleted();eq.setStatus(EquipmentStatus.AVAILABLE);return true;}return false;}
    public List<MaintenanceRecord> viewMaintenanceHistory(String id){return records.stream().filter(r->r.getEquipmentId().equalsIgnoreCase(id)).toList();}
    public List<MaintenanceRecord> getAllRecords(){return List.copyOf(records);}
}
