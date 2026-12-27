public class Technician extends User {
    private static final long serialVersionUID = 1L;
    public Technician(String userId, String fullName, String email, String department, boolean active) {
        super(userId, fullName, email, department, active);
    }
}
