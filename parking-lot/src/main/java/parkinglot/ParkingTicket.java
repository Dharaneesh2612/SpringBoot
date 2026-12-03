package parkinglot;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public final class ParkingTicket {
    private final String id;
    private final Vehicle vehicle;
    private final int floor;
    private final String spaceNumber;
    private final LocalDateTime entryTime;
    private final LocalDateTime exitTime;
    private final BigDecimal fee;

    ParkingTicket(String id, Vehicle vehicle, ParkingSpace space, LocalDateTime entryTime) {
        this(id, vehicle, space.getFloor(), space.getNumber(), entryTime, null, null);
    }

    private ParkingTicket(String id, Vehicle vehicle, int floor, String spaceNumber,
                          LocalDateTime entryTime, LocalDateTime exitTime, BigDecimal fee) {
        this.id = id;
        this.vehicle = vehicle;
        this.floor = floor;
        this.spaceNumber = spaceNumber;
        this.entryTime = entryTime;
        this.exitTime = exitTime;
        this.fee = fee;
    }

    ParkingTicket complete(LocalDateTime time, BigDecimal amount) {
        Objects.requireNonNull(time, "Exit time is required.");
        Objects.requireNonNull(amount, "Fee is required.");
        return new ParkingTicket(id, vehicle, floor, spaceNumber, entryTime, time, amount);
    }

    public String getId() {
        return id;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public int getFloor() {
        return floor;
    }

    public String getSpaceNumber() {
        return spaceNumber;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public BigDecimal getFee() {
        return fee;
    }

    public boolean isClosed() {
        return exitTime != null;
    }
}
