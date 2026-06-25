package com.prototype.jhoan.service;


import org.springframework.stereotype.Service;

import com.prototype.jhoan.model.Habitacion;
import com.prototype.jhoan.model.RegistroPrototipos;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;


@Service
public class HotelService {

    private final List<Habitacion> habitacionesRegistradas = new ArrayList<>();
    private final AtomicInteger contador = new AtomicInteger(100);


    public Habitacion crearHabitacion(String tipo) {
        Habitacion nueva = RegistroPrototipos.obtenerClon(tipo);

        nueva.setNumero("H-" + contador.incrementAndGet());

        habitacionesRegistradas.add(nueva);

        return nueva;
    }

    
    public Habitacion crearHabitacionPersonalizada(String tipo, String numero, String estado) {
        Habitacion nueva = RegistroPrototipos.obtenerClon(tipo);

        nueva.setNumero(numero);
        nueva.setEstado(estado);

        habitacionesRegistradas.add(nueva);
        return nueva;
    }

    public List<Habitacion> listarHabitaciones() {
        return habitacionesRegistradas;
    }

    public void inicializarHabitaciones() {
        if (habitacionesRegistradas.isEmpty()) {
            // Crear habitaciones clonando prototipos
            crearHabitacionPersonalizada("SIMPLE", "101", "DISPONIBLE");
            crearHabitacionPersonalizada("SIMPLE", "102", "OCUPADA");
            crearHabitacionPersonalizada("DOBLE",  "201", "DISPONIBLE");
            crearHabitacionPersonalizada("DOBLE",  "202", "MANTENIMIENTO");
            crearHabitacionPersonalizada("SUITE",  "301", "DISPONIBLE");
        }
    }
}
