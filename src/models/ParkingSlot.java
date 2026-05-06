package models;

public class ParkingSlot extends BaseModel {
    private int id;
    private String parkingSlotNumber;
    private VehicleTypes vehicleType;
    private ParkingSlotStatus parkingSlotStatus;

    public ParkingSlot() {
    }

    public ParkingSlot(String parkingSlotNumber, VehicleTypes vehicleType, ParkingSlotStatus parkingSlotStatus) {
        this.parkingSlotNumber = parkingSlotNumber;
        this.vehicleType = vehicleType;
        this.parkingSlotStatus = parkingSlotStatus;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
    }

    public String getParkingSlotNumber() {
        return parkingSlotNumber;
    }

    public void setParkingSlotNumber(String parkingSlotNumber) {
        this.parkingSlotNumber = parkingSlotNumber;
    }

    public VehicleTypes getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleTypes vehicleType) {
        this.vehicleType = vehicleType;
    }

    public ParkingSlotStatus getParkingSlotStatus() {
        return parkingSlotStatus;
    }

    public void setParkingSlotStatus(ParkingSlotStatus parkingSlotStatus) {
        this.parkingSlotStatus = parkingSlotStatus;
    }
}
