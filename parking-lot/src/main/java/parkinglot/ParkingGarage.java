package parkinglot;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public final class ParkingGarage {
    private final List<ParkingSpace> spaces;
    private final Map<String, ParkingSpace> spaceByTicket = new HashMap<String, ParkingSpace>();
    private final Map<String, ParkingTicket> activeTickets = new LinkedHashMap<String, ParkingTicket>();
    private final List<ParkingTicket> completedTickets = new ArrayList<ParkingTicket>();
    private int nextTicketNumber = 1;

    public ParkingGarage(Collection<ParkingSpace> spaces) {
        Objects.requireNonNull(spaces, "Parking spaces are required.");
        if (spaces.isEmpty()) {
            throw new IllegalArgumentException("Garage must contain at least one parking space.");
        }

        Set<String> identifiers = new HashSet<String>();
        List<ParkingSpace> orderedSpaces = new ArrayList<ParkingSpace>(spaces);
        for (ParkingSpace space : orderedSpaces) {
            Objects.requireNonNull(space, "Parking space cannot be null.");
            String identifier = space.getFloor() + ":" + space.getNumber();
            if (!identifiers.add(identifier)) {
                throw new IllegalArgumentException("Duplicate parking space: " + identifier);
            }
        }

        orderedSpaces.sort(Comparator
                .comparingInt((ParkingSpace space) -> space.getSize().ordinal())
                .thenComparingInt(ParkingSpace::getFloor)
                .thenComparing(ParkingSpace::getNumber));
        this.spaces = orderedSpaces;
    }

    public synchronized ParkingTicket park(Vehicle vehicle, LocalDateTime entryTime) {
        Objects.requireNonNull(vehicle, "Vehicle is required.");
        Objects.requireNonNull(entryTime, "Entry time is required.");
        for (ParkingTicket ticket : activeTickets.values()) {
            if (ticket.getVehicle().getRegistration().equals(vehicle.getRegistration())) {
                throw new IllegalStateException("This vehicle already has an active parking ticket.");
            }
        }

        ParkingSpace selected = null;
        for (ParkingSpace space : spaces) {
            if (space.isAvailable() && space.canFit(vehicle.getType())) {
                selected = space;
                break;
            }
        }
        if (selected == null) {
            throw new IllegalStateException("No suitable parking space is available.");
        }

        String ticketId = String.format("PK-%06d", nextTicketNumber++);
        selected.assign(vehicle, ticketId);
        ParkingTicket ticket = new ParkingTicket(ticketId, vehicle, selected, entryTime);
        activeTickets.put(ticketId, ticket);
        spaceByTicket.put(ticketId, selected);
        return ticket;
    }

    public synchronized ParkingTicket checkout(String ticketId, LocalDateTime exitTime) {
        if (ticketId == null || ticketId.trim().isEmpty()) {
            throw new IllegalArgumentException("Ticket ID cannot be blank.");
        }
        Objects.requireNonNull(exitTime, "Exit time is required.");
        ParkingTicket active = activeTickets.get(ticketId.trim());
        if (active == null) {
            throw new IllegalArgumentException("No active ticket found with ID " + ticketId + ".");
        }
        if (exitTime.isBefore(active.getEntryTime())) {
            throw new IllegalArgumentException("Exit time cannot be earlier than entry time.");
        }

        long seconds = Duration.between(active.getEntryTime(), exitTime).getSeconds();
        long billedHours = Math.max(1L, (seconds + 3599L) / 3600L);
        BigDecimal fee = active.getVehicle().getType().getHourlyRate()
                .multiply(BigDecimal.valueOf(billedHours));
        ParkingTicket closed = active.complete(exitTime, fee);
        ParkingSpace space = spaceByTicket.get(ticketId.trim());
        space.clear(ticketId.trim());
        activeTickets.remove(ticketId.trim());
        spaceByTicket.remove(ticketId.trim());
        completedTickets.add(closed);
        return closed;
    }

    public synchronized List<ParkingTicket> getActiveTickets() {
        return new ArrayList<ParkingTicket>(activeTickets.values());
    }

    public synchronized List<ParkingTicket> getCompletedTickets() {
        return new ArrayList<ParkingTicket>(completedTickets);
    }

    public synchronized String getAvailabilitySummary() {
        Map<Integer, int[]> floors = new LinkedHashMap<Integer, int[]>();
        for (ParkingSpace space : spaces) {
            int[] counts = floors.get(space.getFloor());
            if (counts == null) {
                counts = new int[2];
                floors.put(space.getFloor(), counts);
            }
            counts[0]++;
            if (space.isAvailable()) {
                counts[1]++;
            }
        }

        StringBuilder summary = new StringBuilder();
        for (Map.Entry<Integer, int[]> floor : floors.entrySet()) {
            if (summary.length() > 0) {
                summary.append(System.lineSeparator());
            }
            summary.append("Floor ").append(floor.getKey())
                    .append(": ").append(floor.getValue()[1]).append(" of ")
                    .append(floor.getValue()[0]).append(" spaces available");
        }
        return summary.toString();
    }
}
