package letsdo;
import java.util.ArrayList;// because it allows us to store different types of users like student, faculty,lab technician

// 
public class UserManager {
	private ArrayList<User> users = new ArrayList<>(); // used for creating an empty list

	//  User user receives a user object as an argument.
	public void addUser(User user) {
		//users.add(user);// stores that object in our arrayList.
	//	System.out.println("User added successfully!");
		if (user == null) {
			System.out.println("Invalid user!");
			return;
		}
		if (user.getUserId()== null || user.getUserId().trim().isEmpty() ) {
			System.out.println("User Id cannot be empty!");
			return;
		}
		if(user.getFullName() == null || user.getFullName().trim().isEmpty()) {
			System.out.println("User name cannot be empty!");
			return;
		}if (searchUser(user.getUserId()) != null) {
		    System.out.println("User ID already exists!");
		    return;
		}

		users.add(user);// stores that object in our arrayList.
		System.out.println("User added successfully!");
	}
	
	// If there is no users and to display all users 
	public void  viewUsers() {
		if(users.isEmpty()) {
			System.out.println("No users registered yet.");
			return;
		}
		for(User user : users) {
			user.printInfo();
		}	
	}
	//Search user by ID
	public User searchUser(String userid) {
		for (User user : users) {
			if (user.getUserId().equalsIgnoreCase(userid)) { //equalsingoreCase compares the class name with the role entered
				return user;
			}
		}
		return null;
	}
	public User searchByName(String name) {
		for (User user : users) {
			if (user.getFullName().equalsIgnoreCase(name)) {
				return user;
			}
		}
		return null;
	}
    // 
    public void searchByRole(String role) {
        boolean found = false;
        for (User user : users) {
            if (user.getClass().getSimpleName().equalsIgnoreCase(role.trim())) {
                user.printInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No users found with role: " + role);
        }
    }

    // 
    public ArrayList<User> getUsers() {
        return users;
    }

		

	}

