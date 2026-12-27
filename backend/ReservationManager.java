import java.time.LocalDate;
import java.util.*;
public class ReservationManager implements java.io.Serializable {
    private static final long serialVersionUID=1L;
    private final Map<String,ArrayList<ReservationRecord>> queues=new HashMap<>();
    private static String key(String id){if(id==null||id.isBlank())throw new IllegalArgumentException("ID required");return id.trim().toUpperCase(Locale.ROOT);}
    public ReservationRecord reserveEquipment(User user,Equipment eq,LocalDate date){
        if(!new UserPermissions().canBorrow(user)||eq==null||eq.getStatus()==EquipmentStatus.AVAILABLE|| (user instanceof Students&&!eq.isAvailableForStudents()))throw new IllegalStateException("Reservation not permitted");
        String k=key(eq.getId()); String uid=key(user.getUserId()); Objects.requireNonNull(date);
        ArrayList<ReservationRecord> q=queues.computeIfAbsent(k,x->new ArrayList<>());
        if(q.stream().anyMatch(r->key(r.getUserId()).equals(uid)))throw new IllegalArgumentException("Already reserved");
        ReservationRecord r=new ReservationRecord(user.getUserId(),eq.getId(),date);q.add(r);return r;
    }
    public List<ReservationRecord> viewWaitingList(String equipmentId){return List.copyOf(queues.getOrDefault(key(equipmentId),new ArrayList<>()));}
    public ReservationRecord getNextInQueue(String id){List<ReservationRecord> q=viewWaitingList(id);return q.isEmpty()?null:q.get(0);}
    public boolean cancelReservation(String eq,String user){String uid=key(user);ArrayList<ReservationRecord> q=queues.get(key(eq));return q!=null&&q.removeIf(r->key(r.getUserId()).equals(uid));}
}
