import controllers.TicketController;
import dtos.IssueRequestDto;
import dtos.IssueResponseDto;
import dtos.ResponseStatus;
import models.VehicleTypes;
import respositories.GateRepository;
import respositories.ParkingLotRepository;
import respositories.TicketRepository;
import respositories.VehicleRepository;
import services.TicketService;
import services.implTicketService;

public class Client {
    public static void main(String[] args) {
        GateRepository gateRepository = new GateRepository();
        ParkingLotRepository parkingLotRepository = new ParkingLotRepository();
        TicketRepository ticketRepository = new TicketRepository();
        VehicleRepository vehicleRepository = new VehicleRepository();

        implTicketService ticketService = new TicketService(gateRepository,
                                                        vehicleRepository,
                                                        parkingLotRepository,
                                                        ticketRepository);

        TicketController ticketController = new TicketController((TicketService) ticketService);

        IssueRequestDto issueRequestDto = new IssueRequestDto();
        issueRequestDto.setEntry_gateId(1);
        issueRequestDto.setLicensePlate("DL-7856");
        issueRequestDto.setVehicleType(VehicleTypes.FOUR_WHEELER);
        issueRequestDto.setParkingLotId(1000);
        issueRequestDto.setOperatorId(101);

        IssueResponseDto response = ticketController.issueTicket(issueRequestDto);
        if(response.getStatus().equals(ResponseStatus.FAILURE)){
            System.out.println("Ticket generation failed");
            System.out.println(response.getFailureMessage());
        }else{
            System.out.println("Ticket generated successfully : " + response.getParkingSlotNumber());
        }



    }
}
