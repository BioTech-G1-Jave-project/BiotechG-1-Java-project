public class MaintenanceRequirement {
    private String description;
    private int intervalDays;
    private String lastMaintenanceDate;
    private String nextMaintenanceDate;
    private String notes;

    public MaintenanceRequirement(String description, int intervalDays,
                                  String lastMaintenanceDate,
                                  String nextMaintenanceDate, String notes) {
        this.description = description;
        this.intervalDays = intervalDays;
        this.lastMaintenanceDate = lastMaintenanceDate;
        this.nextMaintenanceDate = nextMaintenanceDate;
        this.notes = notes;
    }

    public String getDescription() {
        return description;
    }

    public int getIntervalDays() {
        return intervalDays;
    }

    public String getLastMaintenanceDate() {
        return lastMaintenanceDate;
    }

    public String getNextMaintenanceDate() {
        return nextMaintenanceDate;
    }

    public String getNotes() {
        return notes;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setIntervalDays(int intervalDays) {
        this.intervalDays = intervalDays;
    }

    public void setLastMaintenanceDate(String lastMaintenanceDate) {
        this.lastMaintenanceDate = lastMaintenanceDate;
    }

    public void setNextMaintenanceDate(String nextMaintenanceDate) {
        this.nextMaintenanceDate = nextMaintenanceDate;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public boolean isValid() {
        if (description == null || description.trim().length() == 0) {
            return false;
        }
        if (intervalDays < 1) {
            return false;
        }
        if (lastMaintenanceDate == null || lastMaintenanceDate.trim().length() == 0) {
            return false;
        }
        if (nextMaintenanceDate == null || nextMaintenanceDate.trim().length() == 0) {
            return false;
        }
        return true;
    }

    public void displayInfo(int number) {
        System.out.println("  " + number + ". " + description);
        System.out.println("     Interval         : every " + intervalDays + " days");
        System.out.println("     Last maintenance : " + lastMaintenanceDate);
        System.out.println("     Next maintenance : " + nextMaintenanceDate);
        System.out.println("     Notes            : " + notes);
    }
}
