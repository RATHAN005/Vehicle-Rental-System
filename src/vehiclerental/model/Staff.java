package vehiclerental.model;

import vehiclerental.model.enums.Role;

public class Staff extends User {
    public Staff(int userId, String name, String email, String password) {
        super(userId, name, email, password, Role.STAFF);
    }

    @Override
    public void login() {
        System.out.println("Staff " + getName() + " logged in.");
    }

    @Override
    public void logout() {
        System.out.println("Staff " + getName() + " logged out.");
    }

    @Override
    public void updateProfile(String name, String email, String password) {
        setName(name);
        setEmail(email);
        setPassword(password);
        System.out.println("Staff profile updated successfully.");
    }
}
