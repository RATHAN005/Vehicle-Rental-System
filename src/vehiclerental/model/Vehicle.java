package vehiclerental.model;

import vehiclerental.model.enums.VehicleStatus;

public class Vehicle {
    private int vehicleId;
    private String brand;
    private String model;
    private String type;
    private double pricePerDay;
    private VehicleStatus status;

    public Vehicle(int vehicleId, String brand, String model, String type, double pricePerDay) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.type = type;
        this.pricePerDay = pricePerDay;
        this.status = VehicleStatus.AVAILABLE;
    }

    public boolean checkAvailability() {
        return status == VehicleStatus.AVAILABLE;
    }

    public void displayVehicle() {
        System.out.printf("ID: %d | %s %s (%s) | Price: %.2f/day | Status: %s\n",
                vehicleId, brand, model, type, pricePerDay, status);
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public void setPricePerDay(double pricePerDay) {
        this.pricePerDay = pricePerDay;
    }

    public VehicleStatus getStatus() {
        return status;
    }

    public void setStatus(VehicleStatus status) {
        this.status = status;
    }
}
