package vehiclerental.service;

import java.util.ArrayList;
import java.util.List;
import vehiclerental.model.User;
import vehiclerental.model.enums.Role;
import vehiclerental.model.Admin;
import vehiclerental.model.Staff;
import vehiclerental.model.Customer;

public class AuthService {
    private List<User> users = new ArrayList<>();
    private static int userCounter = 1;

    public AuthService() {

        users.add(new Admin(userCounter++, "Admin User", "admin@rent.com", "admin123"));
        users.add(new Staff(userCounter++, "Staff User", "staff@rent.com", "staff123"));
    }

    public User registerUser(String name, String email, String password, Role role) {
        if (validateCredentials(email)) {
            System.out.println("Error: Email already exists.");
            return null;
        }
        User newUser;
        if (role == Role.ADMIN)
            newUser = new Admin(userCounter++, name, email, password);
        else if (role == Role.STAFF)
            newUser = new Staff(userCounter++, name, email, password);
        else
            newUser = new Customer(userCounter++, name, email, password);

        users.add(newUser);
        return newUser;
    }

    public User login(String email, String password) {
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(email) && u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }

    public boolean validateCredentials(String email) {
        return users.stream().anyMatch(u -> u.getEmail().equalsIgnoreCase(email));
    }
}
