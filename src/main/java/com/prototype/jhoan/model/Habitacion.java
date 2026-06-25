package com.prototype.jhoan.model;
import java.util.ArrayList;
import java.util.List;

import lombok.Data;


@Data
public class Habitacion implements HabitacionPrototype {

    private String numero;
    private String tipo;          
    private double precioPorNoche;
    private int capacidadPersonas;
    private List<String> amenidades;
    private String estado;   

    // Constructor completo
    public Habitacion(String numero, String tipo, double precioPorNoche,
                      int capacidadPersonas, List<String> amenidades, String estado) {
        this.numero = numero;
        this.tipo = tipo;
        this.precioPorNoche = precioPorNoche;
        this.capacidadPersonas = capacidadPersonas;
        this.amenidades = new ArrayList<>(amenidades); 
        this.estado = estado;
    }

   
    @Override
    public HabitacionPrototype clonar() {
        return new Habitacion(
                this.numero,
                this.tipo,
                this.precioPorNoche,
                this.capacidadPersonas,
                new ArrayList<>(this.amenidades), 
                this.estado
        );
    }


    @Override
    public String toString() {
        return "Habitacion{" +
                "numero='" + numero + '\'' +
                ", tipo='" + tipo + '\'' +
                ", precioPorNoche=" + precioPorNoche +
                ", capacidadPersonas=" + capacidadPersonas +
                ", amenidades=" + amenidades +
                ", estado='" + estado + '\'' +
                '}';
    }
}
