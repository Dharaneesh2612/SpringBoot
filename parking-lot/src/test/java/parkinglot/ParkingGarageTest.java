package parkinglot;

import java.time.LocalDateTime;
import java.util.Arrays;

public final class ParkingGarageTest {
    private ParkingGarageTest() {
    }

    public static void main(String[] args) {
        ParkingGarage garage = new ParkingGarage(Arrays.asList(
                new ParkingSpace(1, "C1", SpaceSize.COMPACT),
                new ParkingSpace(1, "L1", SpaceSize.LARGE),
                new ParkingSpace(2, "B1", SpaceSize.BIKE)));
        LocalDateTime entry = LocalDateTime.of(2026, 12, 3, 10, 0);

        ParkingTicket bike = garage.park(new Vehicle(" ab 123 ", VehicleType.BIKE), entry);
        check("B1".equals(bike.getSpaceNumber()), "Bike should use the smallest available space.");
        check("AB123".equals(bike.getVehicle().getRegistration()), "Registration should be normalized.");

        expectFailure(new Runnable() {
            @Override
            public void run() {
                garage.park(new Vehicle("AB123", VehicleType.BIKE), entry);
            }
        }, "Duplicate active vehicle should be rejected.");

        ParkingTicket closed = garage.checkout(bike.getId(), entry.plusMinutes(61));
        check(closed.isClosed(), "Checkout should close the ticket.");
        check(closed.getFee().compareTo(new java.math.BigDecimal("40.00")) == 0,
                "61 minutes should be billed as two bike hours.");
        check(garage.getActiveTickets().isEmpty(), "Closed ticket should not remain active.");

        ParkingTicket truck = garage.park(new Vehicle("TRK9", VehicleType.TRUCK), entry);
        check("L1".equals(truck.getSpaceNumber()), "Truck should require a large space.");
        expectFailure(new Runnable() {
            @Override
            public void run() {
                garage.checkout(truck.getId(), entry.minusMinutes(1));
            }
        }, "Checkout before entry should be rejected.");
        check(garage.getActiveTickets().size() == 1,
                "Rejected checkout should leave the active ticket and space unchanged.");

        System.out.println("ParkingGarageTest passed.");
    }

    private static void expectFailure(Runnable action, String message) {
        try {
            action.run();
        } catch (IllegalArgumentException | IllegalStateException expected) {
            return;
        }
        throw new AssertionError(message);
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
