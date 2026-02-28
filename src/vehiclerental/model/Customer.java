package vehiclerental.model;

import vehiclerental.model.enums.Role;

public class Customer extends User {
    public Customer(int userId, String name, String email, String password) {
        super(userId, name, email, password, Role.CUSTOMER);
    }

    @Override
    public void login() {
        System.out.println("Customer " + getName() + " logged in.");
    }

    @Override
    public void logout() {
        System.out.println("Customer " + getName() + " logged out.");
    }

    @Override
    public void updateProfile(String name, String email, String password) {
        setName(name);
        setEmail(email);
        setPassword(password);
        System.out.println("Customer profile updated successfully.");
    }

    public void viewProfile() {
        System.out.println("\n--- PROFILE ---");
        System.out.println("ID: " + getUserId());
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Role: " + getRole());
    }
}
