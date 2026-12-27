import java.util.List;
public class BorrowingEligibility {
    private final UserManager users;
    private final InventoryManager inventory;
    public BorrowingEligibility(UserManager users, InventoryManager inventory) { this.users=users; this.inventory=inventory; }
    public User findUser(String id) { return users.searchUser(id); }
    public Equipment findEquipment(String id) { return inventory.searchById(id); }
    public boolean isEligibleToBorrow(String userId,String equipmentId) { return isEligible(findUser(userId),findEquipment(equipmentId)); }
    public static boolean isEligible(User user,Equipment eq) {
        return new UserPermissions().canBorrow(user) && eq!=null && eq.getStatus()==EquipmentStatus.AVAILABLE
            && (!(user instanceof Students) || eq.isAvailableForStudents());
    }
}
