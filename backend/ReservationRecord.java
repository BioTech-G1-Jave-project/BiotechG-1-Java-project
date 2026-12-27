import java.time.LocalDate;
import java.io.Serializable;
public class ReservationRecord implements Serializable {
    private static final long serialVersionUID=1L;
    private final String userId,equipmentId; private final LocalDate date;
    public ReservationRecord(String userId,String equipmentId,LocalDate date){this.userId=userId;this.equipmentId=equipmentId;this.date=date;}
    public String getUserId(){return userId;} public String getEquipmentId(){return equipmentId;} public LocalDate getDate(){return date;}
    public String toString(){return userId+" / "+equipmentId+" / "+date;}
}
