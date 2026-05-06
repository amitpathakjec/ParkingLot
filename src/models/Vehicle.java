package models;

public class Vehicle extends BaseModel {
    private int id;
    private String licensePlate;
    private VehicleTypes vehicleType;
//    private String ownerName;

    public Vehicle(){
        super();
    }

    public Vehicle(String licensePlate, VehicleTypes vehicleType) {
        this.licensePlate = licensePlate;
        this.vehicleType = vehicleType;
//        this.ownerName = ownerName;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public VehicleTypes getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleTypes vehicleType) {
        this.vehicleType = vehicleType;
    }

//    public String getOwnerName() {
//        return ownerName;
//    }
//
//    public void setOwnerName(String ownerName) {
//        this.ownerName = ownerName;
//    }
}
