package controllers;

import dtos.IssueRequestDto;
import dtos.IssueResponseDto;
import dtos.ResponseStatus;
import models.Ticket;
import services.TicketService;

public class TicketController {
    private TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    // why not simply pass entire object to service ?? -> difference between dtos and it's content
    // we unwrap everything her only at controller -> a good example of D in SOLID.
    public IssueResponseDto issueTicket(IssueRequestDto issueRequestDto) {
        IssueResponseDto issueResponseDto = new IssueResponseDto();

        try {
            Ticket ticket = ticketService.issueTicket(issueRequestDto.getLicensePlate(),
                    issueRequestDto.getEntry_gateId(),
                    issueRequestDto.getOperatorId(),
                    issueRequestDto.getVehicleType(),
                    issueRequestDto.getParkingLotId()
            );

            issueResponseDto.setStatus(ResponseStatus.SUCCESS);
            issueResponseDto.setParkingSlotNumber(ticket.getParkingSlot().getParkingSlotNumber());

        } catch (Exception e) {
            issueResponseDto.setStatus(ResponseStatus.FAILURE);
            issueResponseDto.setFailureMessage(e.getMessage());
        }

        return issueResponseDto;

    }
}
