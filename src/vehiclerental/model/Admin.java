package vehiclerental.model;

import vehiclerental.model.enums.Role;

public class Admin extends User {
    public Admin(int userId, String name, String email, String password) {
        super(userId, name, email, password, Role.ADMIN);
    }

    @Override
    public void login() {
        System.out.println("Admin " + getName() + " logged in.");
    }

    @Override
    public void logout() {
        System.out.println("Admin " + getName() + " logged out.");
    }

    @Override
    public void updateProfile(String name, String email, String password) {
        setName(name);
        setEmail(email);
        setPassword(password);
        System.out.println("Admin profile updated successfully.");
    }
}
