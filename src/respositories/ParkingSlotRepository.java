package respositories;

import models.ParkingSlot;
import models.ParkingSlotStatus;
import models.VehicleTypes;

import java.util.HashMap;
import java.util.Map;

public class ParkingSlotRepository {
    Map<Integer, ParkingSlot> parkingSlots;

    public ParkingSlotRepository() {
        parkingSlots = new HashMap<>();
        ParkingSlot dummyParkingSlot = new ParkingSlot("L1-19", VehicleTypes.FOUR_WHEELER, ParkingSlotStatus.AVAILABLE);
    }
}
