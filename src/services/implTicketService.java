package services;

import models.Ticket;
import models.VehicleTypes;

public interface implTicketService {
    Ticket issueTicket(String licensePlate,
                              int entryGateId,
                              int operatorId,
                              VehicleTypes vehicleType,
                              int parkingLotId);
}
