public class StatusManager implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    public boolean markAsBorrowed(Equipment eq) {
        if (eq == null || eq.getStatus()!=EquipmentStatus.AVAILABLE) return false;
        eq.setStatus(EquipmentStatus.BORROWED); return true;
    }
    public boolean markAsAvailable(Equipment eq) {
        if (eq == null || eq.getStatus()!=EquipmentStatus.BORROWED) return false;
        eq.setStatus(EquipmentStatus.AVAILABLE); return true;
    }
    public boolean updateStatus(User actor, Equipment eq, EquipmentStatus status) {
        if (!new UserPermissions().canManageInventory(actor) || eq==null || status==null) return false;
        if (eq.getStatus()==EquipmentStatus.BORROWED || status==EquipmentStatus.BORROWED) return false;
        eq.setStatus(status); return true;
    }
    public boolean updateStatus(User actor, Equipment eq, String status) {
        try { return updateStatus(actor,eq,EquipmentStatus.valueOf(status.trim().toUpperCase(java.util.Locale.ROOT).replace(' ', '_'))); }
        catch (IllegalArgumentException | NullPointerException e) { return false; }
    }
}
 
