package org.example;

import java.time.LocalDate;
import java.util.ArrayList;

public class Deportista {
    private String nombre;
    private LocalDate fecha_nacimiento;
    private int medallas;
    private Equipo equipo;
    private ArrayList<String> modalidades;
    private static int cantidad_medallas =0;


    public Deportista(String nombre,LocalDate fecha_nacimiento, int medallas ) {
        this.nombre = nombre;
        this.fecha_nacimiento = fecha_nacimiento;
        this.medallas = 0;
        this.equipo = null;
        this.modalidades = new ArrayList<>();

    }

    public void verModalidades() {
        for (int i =0; i<modalidades.size(); i++){
            String modalidades_1 = modalidades.get(i);
            System.out.print(modalidades_1);
        }
    }
    public void agregardeportista (String nombre,LocalDate fecha_nacimiento, int medallas) {
        Deportista deportista_new = new Deportista(nombre, fecha_nacimiento, medallas);

    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFecha_nacimiento() {
        return fecha_nacimiento;
    }

    public int getMedallas() {
        return medallas;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public ArrayList<String> getModalidades() {
        return modalidades;
    }

    @Override
    public String toString() {
        return "Deportista{" +
                "nombre='" + nombre + '\'' +
                ", fecha_nacimiento=" + fecha_nacimiento +
                ", medallas=" + medallas +
                ", equipo=" + equipo +
                ", modalidades=" + modalidades +
                '}';
    }
}