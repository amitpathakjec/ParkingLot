package respositories;

import models.Vehicle;
import models.VehicleTypes;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;

public class VehicleRepository {
    Map<String, Vehicle> vehicles;
    private static  int counter;

    public VehicleRepository() {
        vehicles = new TreeMap<>();
        counter = 1;
//        Vehicle dummyVehicle = new Vehicle("DL1001", VehicleTypes.FOUR_WHEELER, "MR.owner");
    }
    public Optional<Vehicle> findByLisencePlate(String lisencePlate){
        return Optional.ofNullable(vehicles.get(lisencePlate));
    }

    public Vehicle save(String lisencePlate, VehicleTypes vehicleTypes){
        Vehicle vehicle = new Vehicle(lisencePlate, vehicleTypes);
        vehicle.setId(counter++);
        vehicles.put(lisencePlate, vehicle);
        return vehicle;
    }
}
