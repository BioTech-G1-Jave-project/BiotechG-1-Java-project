import java.time.LocalDate;
public class MaintenanceRecord implements java.io.Serializable {
    private static final long serialVersionUID=1L;
    private final String equipmentId,technician,description; private final LocalDate lastDate,nextDueDate; private final int intervalDays; private String status;
    public MaintenanceRecord(String id,LocalDate date,int days,String technician,String description,String status){
        if(id==null||id.isBlank()||date==null||days<1||technician==null||technician.isBlank()||description==null||description.isBlank()||(!"Completed".equals(status)&&!"In Progress".equals(status)))throw new IllegalArgumentException("Invalid maintenance record");
        this.equipmentId=id;this.lastDate=date;this.intervalDays=days;this.nextDueDate=date.plusDays(days);this.technician=technician;this.description=description;this.status=status;
    }
    public String getEquipmentId(){return equipmentId;} public LocalDate getLastDate(){return lastDate;} public LocalDate getNextDueDate(){return nextDueDate;} public int getIntervalDays(){return intervalDays;} public String getTechnician(){return technician;} public String getDescription(){return description;} public String getStatus(){return status;}
    public void markCompleted(){status="Completed";}
    public String toString(){return equipmentId+" / "+description+" / "+status+" / next due "+nextDueDate;}
}
