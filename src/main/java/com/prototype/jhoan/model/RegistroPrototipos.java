package com.prototype.jhoan.model;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class RegistroPrototipos {

    private static final Map<String, Habitacion> prototipos = new HashMap<>();

    // Inicializar las plantillas al cargar la clase
    static {
        // Plantilla: Habitación Simple
        prototipos.put("SIMPLE", new Habitacion(
                "000",
                "SIMPLE",
                150000.0,
                1,
                Arrays.asList("TV", "Baño privado", "Aire acondicionado", "WiFi"),
                "DISPONIBLE"
        ));

        // Plantilla: Habitación Doble
        prototipos.put("DOBLE", new Habitacion(
                "000",
                "DOBLE",
                250000.0,
                2,
                Arrays.asList("TV", "Baño privado", "Aire acondicionado", "WiFi", "Minibar", "Jacuzzi"),
                "DISPONIBLE"
        ));

        // Plantilla: Suite
        prototipos.put("SUITE", new Habitacion(
                "000",
                "SUITE",
                500000.0,
                4,
                Arrays.asList("TV 4K", "Baño privado", "Aire acondicionado", "WiFi",
                        "Minibar", "Jacuzzi", "Sala de estar", "Vista panorámica", "Butler service"),
                "DISPONIBLE"
        ));
    }


    public static Habitacion obtenerClon(String tipo) {
        Habitacion prototipo = prototipos.get(tipo.toUpperCase());
        if (prototipo == null) {
            throw new IllegalArgumentException("Tipo de habitación no registrado: " + tipo);
        }
        return (Habitacion) prototipo.clonar();
    }

    public static Map<String, Habitacion> getTodosLosPrototipos() {
        return prototipos;
    }
}
