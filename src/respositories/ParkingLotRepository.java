package respositories;

import models.ParkingLot;

import java.util.Optional;
import java.util.TreeMap;
import java.util.Map;

public class ParkingLotRepository {
    Map<Integer, ParkingLot> parkingLots;
    private static int counter;

    public ParkingLotRepository() {
        parkingLots = new TreeMap<>();
        ParkingLot dummyParkingLot = new ParkingLot("CP Delhi", 1000);
        counter = 1;
    }

    public Optional<ParkingLot> findById(int id) {
        return Optional.ofNullable(parkingLots.get(id));
    }



}
