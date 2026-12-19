package devtalles.patrones.estructurales.f.flyweight.devtalles;

public class MapLocation {
    private Coordinates coordinates;
    private LocationIcon locationIcon;

    public MapLocation(Coordinates coordinates, LocationIcon locationIcon) {
        this.coordinates = coordinates;
        this.locationIcon = locationIcon;
    }

    public void display() {
        this.locationIcon.display(this.coordinates);
    }
}
