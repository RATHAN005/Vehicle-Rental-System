package vehiclerental.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import vehiclerental.model.Vehicle;
import vehiclerental.model.enums.VehicleStatus;

public class VehicleService {
    private List<Vehicle> vehicles = new ArrayList<>();
    private static int vehicleCounter = 1;

    public void addVehicle(String brand, String model, String type, double pricePerDay) {
        vehicles.add(new Vehicle(vehicleCounter++, brand, model, type, pricePerDay));
        System.out.println("Vehicle added successfully.");
    }

    public List<Vehicle> getAvailableVehicles() {
        return vehicles.stream()
                .filter(v -> v.getStatus() == VehicleStatus.AVAILABLE)
                .collect(Collectors.toList());
    }

    public List<Vehicle> getAllVehicles() {
        return vehicles;
    }

    public Vehicle searchVehicleById(int id) {
        return vehicles.stream()
                .filter(v -> v.getVehicleId() == id)
                .findFirst()
                .orElse(null);
    }

    public void updateVehicleStatus(int id, VehicleStatus status) {
        Vehicle v = searchVehicleById(id);
        if (v != null)
            v.setStatus(status);
    }

    public void deleteVehicle(int id) {
        vehicles.removeIf(v -> v.getVehicleId() == id);
    }
}
