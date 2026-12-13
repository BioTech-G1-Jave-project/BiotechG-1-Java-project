import java.util.ArrayList;
import java.io.*;
import java.util.HashMap;


public class UserManager {
    private final ArrayList<User> users = new ArrayList<>();
    private final HashMap<String, User> userMap = new HashMap<>();

    public boolean addUser(User user) {
        if (user == null) {
            System.out.println("Invalid user: record is null.");
            return false;
        }
        if (isBlank(user.getUserId())) {
            System.out.println("User ID cannot be empty.");
            return false;
        }
        if (isBlank(user.getFullName())) {
            System.out.println("User name cannot be empty.");
            return false;
        }
        if (searchUser(user.getUserId()) != null) {
            System.out.println("User ID already exists: " + user.getUserId());
            return false;
        }

       users.add(user);

    String key = user.getUserId().trim().toUpperCase();
      userMap.put(key, user);

    System.out.println("User added successfully: " + user.getFullName());
     return true;
    }
    public void viewUsers() {
        if (users.isEmpty()) {
            System.out.println("No users registered yet.");
            return;
        }
        for (User user : users) {
            user.printInfo();
        }
    }

   public User searchUser(String userId) {
    if (isBlank(userId)) {
        return null;
    }

    String key = userId.trim().toUpperCase();

    return userMap.get(key);
}
public boolean userIdExists(String userId) {
    if (isBlank(userId)) {
        return false;
    }

    String key = userId.trim().toUpperCase();

    return userMap.containsKey(key);
}
    public User searchByName(String name) {
        if (isBlank(name)) {
            return null;
        }
        String target = name.trim();
        for (User user : users) {
            if (user.getFullName() != null && user.getFullName().trim().equalsIgnoreCase(target)) {
                return user;
            }
        }
        return null;
    }

    public void searchByRole(String role) {
        if (isBlank(role)) {
            System.out.println("Role cannot be empty.");
            return;
        }
        String target = role.trim();
        boolean found = false;
        for (User user : users) {
            if (user.getClass().getSimpleName().equalsIgnoreCase(target)) {
                user.printInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No users found with role: " + role);
        }
    }

    public ArrayList<User> getUsers() {
        return users;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
    public void saveUsers() {

        try (ObjectOutputStream output =
                new ObjectOutputStream(new FileOutputStream("users.dat"))) {

            output.writeObject(users);

            System.out.println("Users saved successfully!");

        } catch (IOException e) {

            System.out.println("Error saving users: " + e.getMessage());

        }
    }
    @SuppressWarnings("unchecked")
    public void loadUsers() {

        File file = new File("users.dat");

        if (!file.exists()) {
            System.out.println("No saved users found.");
            return;
        }

        try (ObjectInputStream input =
                new ObjectInputStream(new FileInputStream(file))) {

            ArrayList<User> savedUsers =
                    (ArrayList<User>) input.readObject();

           users.clear();
           userMap.clear();

for (User user : savedUsers) {
    if (user != null && !isBlank(user.getUserId())) {
        String key = user.getUserId().trim().toUpperCase();

        if (!userMap.containsKey(key)) {
            users.add(user);
            userMap.put(key, user);
        }
    }
}

            System.out.println("Users loaded successfully!");

        } catch (IOException | ClassNotFoundException e) {

            System.out.println("Error loading users: " + e.getMessage());

        }
    }

public boolean activateUser(String userId) {
    User user = searchUser(userId);

    if (user == null) {
        System.out.println("User not found.");
        return false;
    }

    user.setActive(true);
    System.out.println("User activated successfully.");
    return true;
}

public boolean deactivateUser(String userId) {
    User user = searchUser(userId);

    if (user == null) {
        System.out.println("User not found.");
        return false;
    }

    user.setActive(false);
    System.out.println("User deactivated successfully.");
    return true;
}

public boolean updateUser(
        String userId,
        String newName,
        String newEmail,
        String newDepartment) {

    User user = searchUser(userId);

    if (user == null) {
        System.out.println("User not found.");
        return false;
    }

    if (newName == null || newName.trim().isEmpty()
            || newEmail == null || newEmail.trim().isEmpty()
            || newDepartment == null || newDepartment.trim().isEmpty()) {

        System.out.println("User information cannot be empty.");
        return false;
    }

    user.setFullName(newName);
    user.setEmail(newEmail);
    user.setDepartment(newDepartment);

    System.out.println("User information updated successfully.");
    return true;
}

}
