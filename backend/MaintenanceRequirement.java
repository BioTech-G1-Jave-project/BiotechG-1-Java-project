public class MaintenanceRequirement implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private String description;
    private int intervalDays;
    private String lastMaintenanceDate;
    private String nextMaintenanceDate;
    private String notes;

    public MaintenanceRequirement(String description, int intervalDays,
                                  String lastMaintenanceDate,
                                  String nextMaintenanceDate, String notes) {
       if (description == null || description.trim().isEmpty()) {
    throw new IllegalArgumentException("Maintenance description cannot be empty.");
}

this.description = description.trim();
   //A maintenance interval must be at least one day. Zero and negative values are not valid.  
        if (intervalDays < 1) {
    throw new IllegalArgumentException("Maintenance interval must be at least 1 day.");
}

this.intervalDays = intervalDays;
        //This ensures that every maintenance record has a last maintenance date.
       if (lastMaintenanceDate == null || lastMaintenanceDate.trim().isEmpty()) {
    throw new IllegalArgumentException("Last maintenance date cannot be empty.");
}

this.lastMaintenanceDate = lastMaintenanceDate.trim();
 // To ensures that next maintenance date is provided.      
        if (nextMaintenanceDate == null || nextMaintenanceDate.trim().isEmpty()) {
    throw new IllegalArgumentException("Next maintenance date cannot be empty.");
}

this.nextMaintenanceDate = nextMaintenanceDate.trim();
        this.notes = (notes == null) ? "" : notes.trim();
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
//This ensures that the description cannot become invalid when someone updates it.
    public void setDescription(String description) {
    if (description == null || description.trim().isEmpty()) {
        throw new IllegalArgumentException("Maintenance description cannot be empty.");
    }

    this.description = description.trim();
   }
    //This prevents someone from setting the maintenance interval to zero or a negative number.
  public void setIntervalDays(int intervalDays) {
    if (intervalDays < 1) {
        throw new IllegalArgumentException("Maintenance interval must be at least 1 day.");
    }

    this.intervalDays = intervalDays;
   }
   public void setLastMaintenanceDate(String lastMaintenanceDate) {
    if (lastMaintenanceDate == null || lastMaintenanceDate.trim().isEmpty()) {
        throw new IllegalArgumentException("Last maintenance date cannot be empty.");
    }

    this.lastMaintenanceDate = lastMaintenanceDate.trim();
    }
   public void setNextMaintenanceDate(String nextMaintenanceDate) {
    if (nextMaintenanceDate == null || nextMaintenanceDate.trim().isEmpty()) {
        throw new IllegalArgumentException("Next maintenance date cannot be empty.");
    }

    this.nextMaintenanceDate = nextMaintenanceDate.trim();
   }
    //Notes are optional, so empty values are allowed.
    public void setNotes(String notes) {
    this.notes = (notes == null) ? "" : notes.trim();
}

  public boolean isValid() {
    return description != null && !description.trim().isEmpty()
            && intervalDays >= 1
            && lastMaintenanceDate != null && !lastMaintenanceDate.trim().isEmpty()
            && nextMaintenanceDate != null && !nextMaintenanceDate.trim().isEmpty();
}

    public void displayInfo(int number) {
        System.out.println("  " + number + ". " + description);
        System.out.println("     Interval         : every " + intervalDays + " days");
        System.out.println("     Last maintenance : " + lastMaintenanceDate);
        System.out.println("     Next maintenance : " + nextMaintenanceDate);
        System.out.println("     Notes            : " + notes);
    }
}
