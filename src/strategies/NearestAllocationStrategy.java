package strategies;

import models.*;

import java.util.logging.Level;

public class NearestAllocationStrategy implements SlotAllocationStrategy {

    @Override
    public ParkingSlot allocateParkingSlot(VehicleTypes vehicleTypes, ParkingLot parkingLot) {
        for(ParkingFloor parkingFloor : parkingLot.getParkingFloors()){
            for(ParkingSlot parkingSlot : parkingFloor.getParkingSlots()){
                if(parkingSlot.getVehicleType().equals(vehicleTypes) && parkingSlot.getParkingSlotStatus().equals(ParkingSlotStatus.AVAILABLE)){
                    parkingSlot.setParkingSlotStatus(ParkingSlotStatus.OCCUPIED);
                    return parkingSlot;
                }
            }
//            parkingFloor.setParkingFloorStatus(Status.FULL);
        }
        return null;
    }
}
