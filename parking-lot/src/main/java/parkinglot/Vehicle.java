package parkinglot;

import java.util.Locale;
import java.util.Objects;

public final class Vehicle {
    private final String registration;
    private final VehicleType type;

    public Vehicle(String registration, VehicleType type) {
        if (registration == null || registration.trim().isEmpty()) {
            throw new IllegalArgumentException("Vehicle registration cannot be blank.");
        }
        this.registration = registration.trim().replaceAll("\\s+", "").toUpperCase(Locale.ROOT);
        this.type = Objects.requireNonNull(type, "Vehicle type is required.");
    }

    public String getRegistration() {
        return registration;
    }

    public VehicleType getType() {
        return type;
    }
}
