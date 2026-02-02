package org.example;

import java.util.ArrayList;

public class CifradoMauri {
   // El algoritmo consiste en un cifrado mediante clave.
    // Este trata sobre que habrá una clave, luego un texto;
    // cada letra de la clave indica la letra por la que empieza la palabra.
    // Es decir, si en este caso la palabra es 'patata', la primera 'P' nos indica que hay que buscar la primera palabra en el texto que empiece por 'P',
    // y luego 'A', y así sucesivamente.

   // Si se buscara un nivel más alto de complejidad, la clave iría avanzando indicando su posición y letra.
   // Es decir, por ejemplo, con el ejemplo de 'patata' sería:
   // la primera palabra que empiece con 'P', la segunda que empiece por 'A' y la tercera que empiece por 'T'
   // asi sucesivamente.

    public static String cifrar(String clave) {
        StringBuilder resultado = new StringBuilder();
        String textoCifrado = "elegi raton cilantro fuerza humano cortina pedir ordenador mochila futbol ayuda reja mision suelo tengo cascos silencio pata algo pilar serpiente botella susto tremendamente ser rio luz montaña pajaro aterrador ";
        String[] listaCifrado = textoCifrado.split(" ");
        ArrayList<String> mensajeDescifrado = new ArrayList<>();

        int ref=0;

        for (int i = 0; i < listaCifrado.length; i++) {
            if (ref<clave.length()) {
                if (clave.charAt(ref)==listaCifrado[i].charAt(0)) {
                    mensajeDescifrado.add(listaCifrado[i]);
                    ref++;
                }
            }
        }
        String mensaje=mensajeDescifrado.toString();
        return mensaje;
    }
    public static void main(String[] args) {
        String clave = "patata";
        System.out.println(cifrar(clave));
    }
}