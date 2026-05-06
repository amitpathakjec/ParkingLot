package strategies;

import models.ParkingLot;
import models.ParkingSlot;
import models.VehicleTypes;

public interface SlotAllocationStrategy {
    ParkingSlot allocateParkingSlot(VehicleTypes vehicleTypes,  ParkingLot parkingLot);
}
