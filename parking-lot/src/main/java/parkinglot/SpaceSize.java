package parkinglot;

public enum SpaceSize {
    BIKE(1),
    COMPACT(2),
    LARGE(3);

    private final int rank;

    SpaceSize(int rank) {
        this.rank = rank;
    }

    public boolean canFit(VehicleType vehicleType) {
        return rank >= vehicleType.getRequiredSpaceRank();
    }
}
