import java.io.Serializable;

public class User implements Serializable {

    private static final long serialVersionUID = 1L; 
    private final String userId;
    private String fullName;
    private String email;
    private String department;
    private boolean active;

   public User(String userId, String fullName, String email,
            String department, boolean active) {

    if (userId == null || userId.trim().isEmpty()) {
        throw new IllegalArgumentException("User ID cannot be empty.");
    }

    if (fullName == null || fullName.trim().isEmpty()) {
        throw new IllegalArgumentException("Full name cannot be empty.");
    }

    this.userId = userId.trim();
    this.fullName = fullName.trim();
   if (email == null || email.trim().isEmpty()) {
    throw new IllegalArgumentException("Email cannot be empty.");
}

email = email.trim();

if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
    throw new IllegalArgumentException("Please enter a valid email address.");
}

this.email = email;
       if (department == null || department.trim().isEmpty()) {
    throw new IllegalArgumentException("Department cannot be empty.");
}

this.department = department.trim();
    this.active = active;
}
    public String getUserId() {
        return userId;
    }
    public String getFullName() {
        return fullName;
    }

   public void setFullName(String fullName) {
    if (fullName == null || fullName.trim().isEmpty()) {
        throw new IllegalArgumentException("Full name cannot be empty.");
    }

    this.fullName = fullName.trim();
}

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
    if (email == null || email.trim().isEmpty()) {
        throw new IllegalArgumentException("Email cannot be empty.");
    }

    email = email.trim();

    if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
        throw new IllegalArgumentException("Please enter a valid email address.");
    }

    this.email = email;
}
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
    if (department == null || department.trim().isEmpty()) {
        throw new IllegalArgumentException("Department cannot be empty.");
    }

    this.department = department.trim();
}
    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void printInfo() {
        System.out.println("ID: " + getUserId() + " | Name: " + getFullName()
                + " | Dept: " + getDepartment() + " | Active: " + isActive());
    }
}
