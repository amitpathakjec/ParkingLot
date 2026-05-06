package dtos;

import models.VehicleTypes;

public class IssueRequestDto {
    private String licensePlate;
    private VehicleTypes vehicleType;
    private int operatorId;
    private int entry_gateId;
    private int parkingLotId;
//    private Date entryTime; -> good practice is to generate while issuing ticket.


    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public int getParkingLotId() {
        return parkingLotId;
    }

    public void setParkingLotId(int parkingLotId) {
        this.parkingLotId = parkingLotId;
    }

    public int getOperatorId() {
        return operatorId;
    }

    public void setOperatorId(int operatorId) {
        this.operatorId = operatorId;
    }

    public int getEntry_gateId() {
        return entry_gateId;
    }

    public void setEntry_gateId(int entry_gateId) {
        this.entry_gateId = entry_gateId;
    }

    public VehicleTypes getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleTypes vehicleType) {
        this.vehicleType = vehicleType;
    }
}
