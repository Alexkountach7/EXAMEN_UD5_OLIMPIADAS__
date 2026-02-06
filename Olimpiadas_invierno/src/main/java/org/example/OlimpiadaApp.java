package org.example;

import java.time.LocalDate;

public class OlimpiadaApp {
    static void main() {
        Deportista deportista1 = new Deportista("alex", LocalDate.of(2000,3,15), 2);
        Deportista deportista2 = new Deportista("fer", LocalDate.of(1995,3, 14), 5);
        Deportista deportista3 = new Deportista("carlos", LocalDate.of(1994,3, 10), 8);
        Deportista deportista4 = new Deportista("fer", LocalDate.of(1995,3, 14), 4);
        Deportista deportista5 = new Deportista("luis", LocalDate.of(1990,3, 8), 7);


    }
}
