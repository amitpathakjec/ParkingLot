package models;

import java.util.List;

public class ParkingFloor extends BaseModel{
    private int id;
    private String level_number;
    private List<ParkingSlot> parkingSlots;

    public ParkingFloor() {
        super();
    }

    public ParkingFloor(String level_number, List<ParkingSlot> parkingSlots) {
        this.level_number = level_number;
        this.parkingSlots = parkingSlots;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
    }

    public String getLevel_number() {
        return level_number;
    }

    public void setLevel_number(String level_number) {
        this.level_number = level_number;
    }

    public List<ParkingSlot> getParkingSlots() {
        return parkingSlots;
    }

    public void setParkingSlots(List<ParkingSlot> parkingSlots) {
        this.parkingSlots = parkingSlots;
    }
}
