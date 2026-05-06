package models;

import strategies.SlotAllocationStrategy;

import java.util.List;
import java.util.logging.Level;

public class ParkingLot extends BaseModel{
    private int id;
    private String address;
    private int capacity;


    // Slot allocation strategy belongs here: as it is for entire parking lot
    private SlotAllocationStrategy slotAllocationStrategy;

    public SlotAllocationStrategy getSlotAllocationStrategy() {
        return slotAllocationStrategy;
    }
    public void setSlotAllocationStrategy(SlotAllocationStrategy slotAllocationStrategy) {
        this.slotAllocationStrategy = slotAllocationStrategy;
    }

    public List<ParkingFloor> getParkingFloors() {
        return parkingFloors;
    }

    public void setParkingFloors(List<ParkingFloor> parkingFloors) {
        this.parkingFloors = parkingFloors;
    }

    private List<ParkingFloor> parkingFloors;
    private List<Gate> gates;
    private List<VehicleTypes> vehicleTypes;

    public ParkingLot() {
        super();
    }

    public ParkingLot(String address, int capacity) {
        this.address = address;
        this.capacity = capacity;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }



    public List<Gate> getGates() {
        return gates;
    }

    public void setGates(List<Gate> gates) {
        this.gates = gates;
    }

    public List<VehicleTypes> getVehicleTypes() {
        return vehicleTypes;
    }

    public void setVehicleTypes(List<VehicleTypes> vehicleTypes) {
        this.vehicleTypes = vehicleTypes;
    }
}
