package parkinglot;

import java.util.Objects;

public final class ParkingSpace {
    private final int floor;
    private final String number;
    private final SpaceSize size;
    private String ticketId;
    private Vehicle vehicle;

    public ParkingSpace(int floor, String number, SpaceSize size) {
        if (floor < 1) {
            throw new IllegalArgumentException("Floor number must be positive.");
        }
        if (number == null || number.trim().isEmpty()) {
            throw new IllegalArgumentException("Space number cannot be blank.");
        }
        this.floor = floor;
        this.number = number.trim();
        this.size = Objects.requireNonNull(size, "Space size is required.");
    }

    public int getFloor() {
        return floor;
    }

    public String getNumber() {
        return number;
    }

    public SpaceSize getSize() {
        return size;
    }

    public boolean isAvailable() {
        return vehicle == null;
    }

    public boolean canFit(VehicleType type) {
        return size.canFit(type);
    }

    void assign(Vehicle assignedVehicle, String assignedTicketId) {
        if (!isAvailable() || !canFit(assignedVehicle.getType())) {
            throw new IllegalStateException("Space is occupied or too small for this vehicle.");
        }
        vehicle = assignedVehicle;
        ticketId = assignedTicketId;
    }

    void clear(String expectedTicketId) {
        if (isAvailable() || !ticketId.equals(expectedTicketId)) {
            throw new IllegalStateException("Space is not assigned to this ticket.");
        }
        vehicle = null;
        ticketId = null;
    }
}
