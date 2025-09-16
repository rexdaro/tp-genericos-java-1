package com.ejemplo.genericos;

public class TestCaja {
    public static void main(String[] args) {
        // Caja de String
        Caja<String> cajaDeTexto = new Caja<>();
        cajaDeTexto.guardar("Hola Mundo");
        System.out.println("Contenido de cajaDeTexto: " + cajaDeTexto.obtener());

        // Caja de Integer
        Caja<Integer> cajaDeNumero = new Caja<>();
        cajaDeNumero.guardar(123);
        System.out.println("Contenido de cajaDeNumero: " + cajaDeNumero.obtener());
    }
}
