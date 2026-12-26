package environment;

public record Position(Room room, RoomLocation location) {

    @Override
    public String toString() {
        return room + " (" + location + ")";
    }
}