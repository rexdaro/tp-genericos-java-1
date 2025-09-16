package com.ejemplo.genericos;

import java.util.ArrayList;
import java.util.List;

public class SinGenericos {
    public static void main(String[] args) {
        List lista = new ArrayList();  // Sin genéricos
        lista.add("Texto");
        lista.add(123); // Mezcla de tipos

        for (Object obj : lista) {
            System.out.println("Elemento: " + obj);
        }
    }
}
