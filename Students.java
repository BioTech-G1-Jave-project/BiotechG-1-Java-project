public class Students extends User {
    private static final long serialVersionUID = 1L;
    private String studentNumber;
    private int yearOfStudy;
    private boolean labSafetyCleared;

    public Students(String userId, String fullName, String email, String department, boolean active,
                   String studentNumber, int yearOfStudy, boolean labSafetyCleared) {
        super(userId, fullName, email, department, active);
        this.studentNumber = studentNumber;
        this.yearOfStudy = yearOfStudy;
        this.labSafetyCleared = labSafetyCleared;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    public int getYearOfStudy() {
        return yearOfStudy;
    }

    public void setYearOfStudy(int yearOfStudy) {
        this.yearOfStudy = yearOfStudy;
    }

    public boolean isLabSafetyCleared() {
        return labSafetyCleared;
    }

    public void setLabSafetyCleared(boolean labSafetyCleared) {
        this.labSafetyCleared = labSafetyCleared;
    }
}
