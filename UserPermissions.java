public class UserPermissions {

    public boolean canBorrow(User user) {
        if (user == null) { 
            return false;
        }

        if (user.isActive() == false) {
            return false;
        }

        if (user instanceof Students) {
            return ((Students) user).isLabSafetyCleared();
        } else if (user instanceof Faculty) {
            return true;
        } else {
            return false;
        }
    }

    public boolean canManageInventory(User user) {
        if (user == null) {
            return false;
        }

        if (user.isActive() == false) {
            return false;
        }

        if (user instanceof Technician) {
            return true;
        } else {
            return false;
        }
    }

    public boolean canViewReports(User user) {
        if (user == null) {
            return false;
        }

        if (user.isActive() == false) {
            return false;
        }

        if (user instanceof Faculty) {
            return true;
        } else {
            return false;
        }
    }
}
