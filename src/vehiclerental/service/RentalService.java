package vehiclerental.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import vehiclerental.model.Customer;
import vehiclerental.model.Rental;
import vehiclerental.model.Vehicle;
import vehiclerental.model.enums.RentalStatus;
import vehiclerental.model.enums.VehicleStatus;

public class RentalService {
    private List<Rental> rentals = new ArrayList<>();
    private static int rentalCounter = 1;

    public Rental createRental(Customer customer, Vehicle vehicle, LocalDate startDate, LocalDate endDate) {
        if (!vehicle.checkAvailability()) {
            System.out.println("Error: Vehicle is not available.");
            return null;
        }

        Rental rental = new Rental(rentalCounter++, customer, vehicle, startDate, endDate);
        rentals.add(rental);
        vehicle.setStatus(VehicleStatus.RENTED);
        return rental;
    }

    public void closeRental(int rentalId) {
        Rental rental = rentals.stream()
                .filter(r -> r.getRentalId() == rentalId)
                .findFirst()
                .orElse(null);

        if (rental != null && rental.getStatus() == RentalStatus.ACTIVE) {
            rental.setStatus(RentalStatus.COMPLETED);
            rental.getVehicle().setStatus(VehicleStatus.AVAILABLE);
            System.out.println("Rental " + rentalId + " closed successfully.");
        } else {
            System.out.println("Rental not found or already closed.");
        }
    }

    public List<Rental> getAllRentals() {
        return rentals;
    }

    public List<Rental> getCustomerRentals(int customerId) {
        return rentals.stream()
                .filter(r -> r.getCustomer().getUserId() == customerId)
                .collect(Collectors.toList());
    }
}
