import java.io.Serializable;

public class User implements Serializable {

    private static final long serialVersionUID = 1L; 
    private String userId;
    private String fullName;
    private String email;
    private String department;
    private boolean active;

    public User(String userId, String fullName, String email, String department, boolean active) {
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.department = department;
        this.active = active;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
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
