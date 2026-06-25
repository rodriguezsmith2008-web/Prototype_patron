package com.prototype.jhoan.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.prototype.jhoan.model.Habitacion;
import com.prototype.jhoan.model.RegistroPrototipos;
import com.prototype.jhoan.service.HotelService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api/hotel")
public class HotelController {

    
    private HotelService hotelService;

    @GetMapping("/habitaciones")
    public ResponseEntity<List<Habitacion>> listarHabitaciones() {
        hotelService.inicializarHabitaciones();
        return ResponseEntity.ok(hotelService.listarHabitaciones());
    }

   
    @PostMapping("/habitaciones/crear")
    public ResponseEntity<Map<String, Object>> crearHabitacion(@RequestParam String tipo) {
        try {
            Habitacion nueva = hotelService.crearHabitacion(tipo);

            Map<String, Object> respuesta = new HashMap<>();
            respuesta.put("mensaje", "Habitación creada usando el patrón Prototype (clon de plantilla " + tipo + ")");
            respuesta.put("habitacion", nueva);

            return ResponseEntity.ok(respuesta);
        } catch (IllegalArgumentException e) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", e.getMessage());
            error.put("tiposDisponibles", List.of("SIMPLE", "DOBLE", "SUITE"));
            return ResponseEntity.badRequest().body(error);
        }
    }

   
    @GetMapping("/prototipos")
    public ResponseEntity<Map<String, Object>> verPrototipos() {
        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("descripcion", "Estas son las plantillas base del patrón Prototype. Cada habitación nueva es un clon de una de estas.");
        respuesta.put("prototipos", RegistroPrototipos.getTodosLosPrototipos());
        return ResponseEntity.ok(respuesta);
    }

   
    @GetMapping("/demo")
    public ResponseEntity<Map<String, Object>> demostrarPatron() {
        Habitacion h1 = hotelService.crearHabitacion("DOBLE");
        Habitacion h2 = hotelService.crearHabitacion("DOBLE");

        h2.setEstado("OCUPADA");
        h2.setPrecioPorNoche(270000.0);

        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("explicacion",
                "Se clonaron 2 habitaciones DOBLE desde el mismo prototipo. " +
                "Modificamos el estado y precio de la segunda. " +
                "La primera NO fue afectada, lo que demuestra que son objetos independientes (deep copy).");
        respuesta.put("habitacion1_sinModificar", h1);
        respuesta.put("habitacion2_modificada", h2);
        respuesta.put("sonElMismoObjeto", h1 == h2);

        return ResponseEntity.ok(respuesta);
    }
}
