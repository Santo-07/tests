package org.ies.tierno.examples;

import java.util.List;

public class MapExample {
    public static void main(String[] args) {
        // En este caso tenemos una List para el que la A es String
        List<String> names = List.of("Juan", "María", "Carlos");
        // El mapeo genera un Stream<Integer> que luego es recolectado en una List<Ingeger>
        List<Integer> nameLengths = names
                .stream()
                // Transformamos cada nombre en el número de caracteres que lo componen
                // La lambda que se aplica es String -> Integer
                // Este map devuelve un Stream<Integer>
                .map(nombre -> nombre.length())
                // Ahora ejecutamos una operación terminal para que muestre todos los elementos del stream resultante
                .toList();

        System.out.println(nameLengths);
    }
}
