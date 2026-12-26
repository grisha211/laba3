package environment;

public enum RoomLocation {
    FLOOR,
    NEAR_BED,
    UNDER_BED,
    UNDER_TABLE,
    AT_DOOR,
    ON_BED;

    @Override
    public String toString() {
        return switch (this) {
            case FLOOR -> "на полу";
            case NEAR_BED -> "возле кровати";
            case UNDER_BED -> "под кроватью";
            case UNDER_TABLE -> "под столом";
            case AT_DOOR -> "возле двери";
            case ON_BED -> "на кровати";
        };
    }
}