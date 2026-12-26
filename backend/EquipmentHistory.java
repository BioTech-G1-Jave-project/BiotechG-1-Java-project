import java.io.Serializable;

public class EquipmentHistory implements Serializable {

    private static final long serialVersionUID = 1L;

    private String equipmentId;
    private String activity;
    private String date;
    private String description;
    private String userId;

    public EquipmentHistory(String equipmentId, String activity,
                            String date, String description,
                            String userId) {

        this.equipmentId = equipmentId;
        this.activity = activity;
        this.date = date;
        this.description = description;
        this.userId = userId;
    }

    public String getEquipmentId() {
        return equipmentId;
    }

    public String getActivity() {
        return activity;
    }

    public String getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public String getUserId() {
        return userId;
    }

    public void displayHistory() {
        System.out.println("Equipment ID: " + equipmentId);
        System.out.println("Activity: " + activity);
        System.out.println("Date: " + date);
        System.out.println("Description: " + description);
        System.out.println("User ID: " + userId);
        System.out.println("-----------------------------");
    }
}
