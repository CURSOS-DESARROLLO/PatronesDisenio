package devtalles.patrones.estructurales.f.flyweight.devtalles;

import java.util.HashMap;
import java.util.Map;

public class LocationFlyweight {
    private Map<String, LocationIcon> icons;

    public LocationFlyweight() {
        this.icons = new HashMap<String, LocationIcon>();
    }

    public LocationIcon getLocationIcon(String type) {
        if (!this.icons.containsKey(type)) {
            System.out.println(String.format("Icon %s no encontrado... creando...", type));
            LocationIcon icon = new LocationIcon(type, String.format("imagen_de_%s.png", type.toLowerCase()));
            this.icons.put(type, icon);
        }

        return this.icons.get(type);
    }
}
