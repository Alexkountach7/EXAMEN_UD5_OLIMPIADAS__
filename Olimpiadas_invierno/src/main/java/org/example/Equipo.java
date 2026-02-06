package org.example;

import java.time.LocalDate;
import java.util.ArrayList;

public class Equipo {
    private String pais;
    private ArrayList<Deportista> listadeportista;


    public Equipo() {
        this.pais = pais;
        this.listadeportista = new ArrayList<>();
    }

    public void agregardeportista (String nombre,LocalDate fecha_nacimiento, int medallas) {
        Deportista deportista_new = new Deportista(nombre, fecha_nacimiento, medallas);

    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public ArrayList<Deportista> getListadeportista() {
        return listadeportista;
    }

    @Override
    public String toString() {
        return "Equipo{" +
                "pais='" + pais + '\'' +
                ", listadeportista=" + listadeportista +
                '}';
    }
}