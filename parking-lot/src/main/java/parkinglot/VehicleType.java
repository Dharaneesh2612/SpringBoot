package parkinglot;

import java.math.BigDecimal;

public enum VehicleType {
    BIKE(new BigDecimal("20.00"), 1),
    CAR(new BigDecimal("50.00"), 2),
    TRUCK(new BigDecimal("100.00"), 3);

    private final BigDecimal hourlyRate;
    private final int requiredSpaceRank;

    VehicleType(BigDecimal hourlyRate, int requiredSpaceRank) {
        this.hourlyRate = hourlyRate;
        this.requiredSpaceRank = requiredSpaceRank;
    }

    public BigDecimal getHourlyRate() {
        return hourlyRate;
    }

    public int getRequiredSpaceRank() {
        return requiredSpaceRank;
    }
}
