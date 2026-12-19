package devtalles.patrones.estructurales.f.flyweight;

import devtalles.patrones.estructurales.f.flyweight.devtalles.Coordinates;
import devtalles.patrones.estructurales.f.flyweight.devtalles.LocationFlyweight;
import devtalles.patrones.estructurales.f.flyweight.devtalles.MapLocation;

import java.util.List;

/**
 * ! Patrón Flyweight
 * Es un patrón de diseño estructural que nos permite usar objetos compartidos
 * para soportar eficientemente grandes cantidades de objetos.
 * <p>
 * * Es útil cuando necesitamos una gran cantidad de objetos y queremos reducir
 * * la cantidad de memoria que utilizan.
 * <p>
 * https://refactoring.guru/es/design-patterns/flyweight
 */

public class Main {
    public static void main(String[] args) {
        LocationFlyweight locationFlyweight = new LocationFlyweight();

        List<MapLocation> locations = List.of(
                new MapLocation(new Coordinates(10, 34), locationFlyweight.getLocationIcon("hostpital")),
                new MapLocation(new Coordinates(5, 4), locationFlyweight.getLocationIcon("hostpital")),
                new MapLocation(new Coordinates(45, 400), locationFlyweight.getLocationIcon("hostpital")),
                new MapLocation(new Coordinates(30, 57), locationFlyweight.getLocationIcon("hostpital")),
                new MapLocation(new Coordinates(10, 34), locationFlyweight.getLocationIcon("escuela")),
                new MapLocation(new Coordinates(5, 4), locationFlyweight.getLocationIcon("escuela")),
                new MapLocation(new Coordinates(45, 400), locationFlyweight.getLocationIcon("escuela")),
                new MapLocation(new Coordinates(30, 57), locationFlyweight.getLocationIcon("escuela"))
        );

        locations.stream().forEach(MapLocation::display);
    }
}
