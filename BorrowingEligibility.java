import java.util.ArrayList;

public class BorrowingEligibility {
    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Equipment> equipmentList = new ArrayList<>();

    public User findUser(String userId) {
        for (User u : users) {
            if (u.getUserId().equalsIgnoreCase(userId)) {
                return u;
            }
        }
        return null;
    }

    public Equipment findEquipment(String equipmentId) {
        for (Equipment eq : equipmentList) {
            if (eq.getEquipmentId().equalsIgnoreCase(equipmentId)) {
                return eq;
            }
        }
        return null;
    }

    public boolean isEligibleToBorrow(String userId, String equipmentId) {
        User user = findUser(userId);
        if (user == null) {
            System.out.println("Not eligible: User does not exist.");
            return false;
        }

        if (!user.isActive()) {
            System.out.println("Not eligible: User is inactive.");
            return false;
        }

        if (user instanceof Student) {
            Student student = (Student) user;
            if (!student.isLabSafetyCleared()) {
                System.out.println("Not eligible: Student is not lab safety cleared.");
                return false;
            }
        }

        Equipment equipment = findEquipment(equipmentId);
        if (equipment == null) {
            System.out.println("Not eligible: Equipment does not exist.");
            return false;
        }

        if (!equipment.getAvailable()) {
            System.out.println("Not eligible: Equipment is not available.");
            return false;
        }

        return true;
    }
}