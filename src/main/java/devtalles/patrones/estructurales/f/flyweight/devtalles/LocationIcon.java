package devtalles.patrones.estructurales.f.flyweight.devtalles;

public class LocationIcon implements Location {
    private String type; // escuela, parque, hospital
    private String iconImage; // imagen del marcador

    public LocationIcon(String type, String iconImage) {
        this.type = type;
        this.iconImage = iconImage;
    }

    @Override
    public void display(Coordinates coordinates) {
        System.out.println(String.format("Coords: %s en %s, %s con ícono %s", this.type, coordinates.x(), coordinates.y(), this.iconImage));
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getIconImage() {
        return iconImage;
    }

    public void setIconImage(String iconImage) {
        this.iconImage = iconImage;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
