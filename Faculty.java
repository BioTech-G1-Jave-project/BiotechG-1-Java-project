public class Faculty extends User {
    private static final long serialVersionUID = 1L;
    public Faculty(String userId, String fullName, String email, String department, boolean active) {
        super(userId, fullName, email, department, active);
    }
}