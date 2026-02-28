package vehiclerental;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;
import vehiclerental.model.*;
import vehiclerental.model.enums.*;
import vehiclerental.service.*;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static AuthService authService = new AuthService();
    private static VehicleService vehicleService = new VehicleService();
    private static RentalService rentalService = new RentalService();
    private static User currentUser = null;

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   WELCOME TO VEHICLE RENTAL SYSTEM       ");
        System.out.println("==========================================");

        boolean running = true;
        while (running) {
            if (currentUser == null) {
                guestMenu();
            } else {
                switch (currentUser.getRole()) {
                    case ADMIN -> adminMenu();
                    case STAFF -> staffMenu();
                    case CUSTOMER -> customerMenu();
                }
            }
        }
    }

    private static void guestMenu() {
        System.out.println("\nMAIN MENU:");
        System.out.println("1. Login");
        System.out.println("2. Register as Customer");
        System.out.println("3. Exit");
        System.out.print("Select an option: ");

        String choice = scanner.nextLine();
        switch (choice) {
            case "1" -> login();
            case "2" -> register();
            case "3" -> System.exit(0);
            default -> System.out.println("Invalid option.");
        }
    }

    private static void login() {
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        currentUser = authService.login(email, password);
        if (currentUser != null) {
            currentUser.login();
        } else {
            System.out.println("Invalid credentials.");
        }
    }

    private static void register() {
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        authService.registerUser(name, email, password, Role.CUSTOMER);
        System.out.println("Registration successful. Please login.");
    }

    private static void logout() {
        if (currentUser != null) {
            currentUser.logout();
            currentUser = null;
        }
    }

    private static void adminMenu() {
        System.out.println("\n--- ADMIN MENU ---");
        System.out.println("1. Add Vehicle");
        System.out.println("2. View All Vehicles");
        System.out.println("3. Update Vehicle");
        System.out.println("4. Delete Vehicle");
        System.out.println("5. View All Rentals");
        System.out.println("6. Logout");
        System.out.print("Choice: ");

        String choice = scanner.nextLine();
        switch (choice) {
            case "1" -> addVehicle();
            case "2" -> viewAllVehicles();
            case "3" -> updateVehicle();
            case "4" -> deleteVehicle();
            case "5" -> viewAllRentals();
            case "6" -> logout();
            default -> System.out.println("Invalid choice.");
        }
    }

    private static void addVehicle() {
        System.out.print("Brand: ");
        String b = scanner.nextLine();
        System.out.print("Model: ");
        String m = scanner.nextLine();
        System.out.print("Type (SUV/Sedan/Bike): ");
        String t = scanner.nextLine();
        System.out.print("Price per Day: ");
        double p = Double.parseDouble(scanner.nextLine());
        vehicleService.addVehicle(b, m, t, p);
    }

    private static void viewAllVehicles() {
        List<Vehicle> list = vehicleService.getAllVehicles();
        if (list.isEmpty())
            System.out.println("No vehicles.");
        else
            list.forEach(Vehicle::displayVehicle);
    }

    private static void updateVehicle() {
        System.out.print("Enter Vehicle ID to update status: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.println("1. AVAILABLE 2. RENTED 3. MAINTENANCE");
        int st = Integer.parseInt(scanner.nextLine());
        VehicleStatus status = switch (st) {
            case 2 -> VehicleStatus.RENTED;
            case 3 -> VehicleStatus.MAINTENANCE;
            default -> VehicleStatus.AVAILABLE;
        };
        vehicleService.updateVehicleStatus(id, status);
        System.out.println("Status updated.");
    }

    private static void deleteVehicle() {
        System.out.print("Enter Vehicle ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());
        vehicleService.deleteVehicle(id);
        System.out.println("Vehicle deleted.");
    }

    private static void viewAllRentals() {
        List<Rental> rentals = rentalService.getAllRentals();
        if (rentals.isEmpty())
            System.out.println("No rentals.");
        else
            rentals.forEach(r -> System.out.println("Rental ID: " + r.getRentalId() + " | Vehicle: "
                    + r.getVehicle().getBrand() + " | Customer: " + r.getCustomer().getName() + " | Status: "
                    + r.getStatus() + " | Total: " + r.getTotalCost()));
    }

    private static void staffMenu() {
        System.out.println("\n--- STAFF MENU ---");
        System.out.println("1. View All Rentals");
        System.out.println("2. Close Rental");
        System.out.println("3. Logout");
        System.out.print("Choice: ");

        String choice = scanner.nextLine();
        switch (choice) {
            case "1" -> viewAllRentals();
            case "2" -> closeRental();
            case "3" -> logout();
            default -> System.out.println("Invalid choice.");
        }
    }

    private static void closeRental() {
        System.out.print("Enter Rental ID to close: ");
        int id = Integer.parseInt(scanner.nextLine());
        rentalService.closeRental(id);
    }

    private static void customerMenu() {
        System.out.println("\n--- CUSTOMER MENU ---");
        System.out.println("1. View Available Vehicles");
        System.out.println("2. Book Vehicle");
        System.out.println("3. View My Rentals");
        System.out.println("4. Update Profile");
        System.out.println("5. Logout");
        System.out.print("Choice: ");

        String choice = scanner.nextLine();
        switch (choice) {
            case "1" -> viewAvailableVehicles();
            case "2" -> bookVehicle();
            case "3" -> viewMyRentals();
            case "4" -> updateMyProfile();
            case "5" -> logout();
            default -> System.out.println("Invalid choice.");
        }
    }

    private static void viewAvailableVehicles() {
        List<Vehicle> list = vehicleService.getAvailableVehicles();
        if (list.isEmpty())
            System.out.println("No vehicles available.");
        else
            list.forEach(Vehicle::displayVehicle);
    }

    private static void bookVehicle() {
        try {
            System.out.print("Enter Vehicle ID to book: ");
            int id = Integer.parseInt(scanner.nextLine());
            Vehicle v = vehicleService.searchVehicleById(id);
            if (v == null || v.getStatus() != VehicleStatus.AVAILABLE) {
                System.out.println("Vehicle unavailable.");
                return;
            }

            System.out.print("Enter Start Date (YYYY-MM-DD): ");
            LocalDate start = LocalDate.parse(scanner.nextLine());
            System.out.print("Enter End Date (YYYY-MM-DD): ");
            LocalDate end = LocalDate.parse(scanner.nextLine());

            Rental rental = rentalService.createRental((Customer) currentUser, v, start, end);
            if (rental != null) {
                System.out.println("Rental created! Total Cost: " + rental.getTotalCost());
                System.out.println("Processing Payment...");
                Payment payment = new Payment(100, rental.getTotalCost(), PaymentMethod.CARD);
                payment.processPayment();
            }
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format.");
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }

    private static void viewMyRentals() {
        List<Rental> list = rentalService.getCustomerRentals(currentUser.getUserId());
        if (list.isEmpty())
            System.out.println("No rentals found.");
        else
            list.forEach(r -> System.out.println("Rental ID: " + r.getRentalId() + " | Vehicle: "
                    + r.getVehicle().getBrand() + " | Date: " + r.getStartDate() + " to " + r.getEndDate()
                    + " | Status: " + r.getStatus() + " | Cost: " + r.getTotalCost()));
    }

    private static void updateMyProfile() {
        System.out.print("New Name: ");
        String n = scanner.nextLine();
        System.out.print("New Email: ");
        String e = scanner.nextLine();
        System.out.print("New Password: ");
        String p = scanner.nextLine();
        currentUser.updateProfile(n, e, p);
    }
}
