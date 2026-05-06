package services;

import models.*;
import respositories.*;

import java.util.Optional;

public class TicketService implements implTicketService {
    private final GateRepository gateRepository;
    private final VehicleRepository vehicleRepository;
    private final ParkingLotRepository parkingLotRepository;
    private final TicketRepository ticketRepository;


    public TicketService(GateRepository gateRepository,
                         VehicleRepository vehicleRepository,
                         ParkingLotRepository parkingLotRepository,
                         TicketRepository ticketRepository) {
        this.gateRepository = gateRepository;
        this.vehicleRepository = vehicleRepository;
        this.parkingLotRepository = parkingLotRepository;
        this.ticketRepository = ticketRepository;
    }


    @Override
    public Ticket issueTicket(String licensePlate,
                              int entryGateId,
                              int operatorId,
                              VehicleTypes vehicleType,
                              int parkingLotId) {


//        1. Obtain the entry gate
        Optional<Gate> gateOptional = gateRepository.findById(entryGateId);
        if (gateOptional.isEmpty()) {
            throw new RuntimeException("Gate not found");
        }

        Gate gate = gateOptional.get();
        gate.getOperator().setId(operatorId);

//        2. Validate and save the vehicle
        Optional<Vehicle> vehicleOptional = vehicleRepository.findByLisencePlate(licensePlate);
        Vehicle vehicle = null;
        if (vehicleOptional.isEmpty()) {
            vehicleRepository.save(licensePlate, vehicleType);
        } else {
            vehicle = vehicleOptional.get();
        }

//        3. Assign slot
        Optional<ParkingLot> parkingLotOptional = parkingLotRepository.findById(parkingLotId);
        if (parkingLotOptional.isEmpty()) {
            throw new RuntimeException("ParkingLot not found");
        }
        ParkingLot parkingLot = parkingLotOptional.get();
        ParkingSlot parkingSlot = parkingLot.getSlotAllocationStrategy().allocateParkingSlot(vehicleType, parkingLot);


//        4. Return the ticket
        Ticket ticket = new Ticket();
        ticket.setVehicle(vehicle);
        ticket.setParkingSlot(parkingSlot);
        ticket.setEntryGate(gate);

        ticketRepository.save(ticket);
        return ticket;
    }
}
