package vehiclerental.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import vehiclerental.model.enums.RentalStatus;

public class Rental {
    private int rentalId;
    private Customer customer;
    private Vehicle vehicle;
    private LocalDate startDate;
    private LocalDate endDate;
    private double totalCost;
    private RentalStatus status;

    public Rental(int rentalId, Customer customer, Vehicle vehicle, LocalDate startDate, LocalDate endDate) {
        this.rentalId = rentalId;
        this.customer = customer;
        this.vehicle = vehicle;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = RentalStatus.ACTIVE;
        this.totalCost = calculateCost();
    }

    public double calculateCost() {
        long days = ChronoUnit.DAYS.between(startDate, endDate);
        if (days <= 0)
            days = 1;
        return days * vehicle.getPricePerDay();
    }

    public int getRentalId() {
        return rentalId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public RentalStatus getStatus() {
        return status;
    }

    public void setStatus(RentalStatus status) {
        this.status = status;
    }
}
