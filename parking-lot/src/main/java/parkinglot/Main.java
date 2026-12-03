package parkinglot;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        ParkingGarage garage = createDemoGarage();
        System.out.println("Parking Garage Console");
        printHelp();

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("> ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] parts = line.split("\\s+");
            try {
                if ("quit".equalsIgnoreCase(parts[0]) || "q".equalsIgnoreCase(parts[0])) {
                    break;
                } else if ("help".equalsIgnoreCase(parts[0])) {
                    printHelp();
                } else if ("status".equalsIgnoreCase(parts[0])) {
                    System.out.println(garage.getAvailabilitySummary());
                } else if ("tickets".equalsIgnoreCase(parts[0])) {
                    printActiveTickets(garage);
                } else if ("park".equalsIgnoreCase(parts[0]) && parts.length == 3) {
                    VehicleType type = VehicleType.valueOf(parts[1].toUpperCase());
                    ParkingTicket ticket = garage.park(
                            new Vehicle(parts[2], type), LocalDateTime.now());
                    System.out.println("Parked. Ticket " + ticket.getId()
                            + " | Floor " + ticket.getFloor()
                            + " | Space " + ticket.getSpaceNumber());
                } else if ("exit".equalsIgnoreCase(parts[0]) && parts.length == 2) {
                    ParkingTicket ticket = garage.checkout(parts[1], LocalDateTime.now());
                    System.out.println("Ticket closed. Amount due: Rs. " + ticket.getFee());
                } else {
                    System.out.println("Invalid command. Enter 'help' to see available commands.");
                }
            } catch (IllegalArgumentException | IllegalStateException exception) {
                System.out.println("Unable to process command: " + exception.getMessage());
            }
        }
        System.out.println("Goodbye.");
    }

    private static ParkingGarage createDemoGarage() {
        List<ParkingSpace> spaces = new ArrayList<ParkingSpace>();
        spaces.add(new ParkingSpace(1, "B-01", SpaceSize.BIKE));
        spaces.add(new ParkingSpace(1, "C-01", SpaceSize.COMPACT));
        spaces.add(new ParkingSpace(1, "L-01", SpaceSize.LARGE));
        spaces.add(new ParkingSpace(2, "B-01", SpaceSize.BIKE));
        spaces.add(new ParkingSpace(2, "C-01", SpaceSize.COMPACT));
        spaces.add(new ParkingSpace(2, "L-01", SpaceSize.LARGE));
        return new ParkingGarage(spaces);
    }

    private static void printActiveTickets(ParkingGarage garage) {
        List<ParkingTicket> tickets = garage.getActiveTickets();
        if (tickets.isEmpty()) {
            System.out.println("No active tickets.");
            return;
        }
        for (ParkingTicket ticket : tickets) {
            System.out.println(ticket.getId() + " | " + ticket.getVehicle().getRegistration()
                    + " | " + ticket.getVehicle().getType() + " | Floor "
                    + ticket.getFloor() + " | Space " + ticket.getSpaceNumber());
        }
    }

    private static void printHelp() {
        System.out.println("Commands:");
        System.out.println("  park <BIKE|CAR|TRUCK> <registration>");
        System.out.println("  exit <ticket-id>");
        System.out.println("  status");
        System.out.println("  tickets");
        System.out.println("  help");
        System.out.println("  quit");
    }
}
