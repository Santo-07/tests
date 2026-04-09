package org.ies.tierno.examples;

import java.util.List;

public class SortedExample {
    public static void main(String[] args) {
        List<String> names = List.of("Juanaaaaa", "María", "Carlos");
        // Ordenará los String en orden alfabético
        names
                .stream()
                // Expresamos el comparador con una Lambda (String, String) -> Integer
                .sorted((name1, name2) -> Integer.compare(name1.length(), name2.length()))
                // Ahora ejecutamos una operación terminal para que muestre todos los elementos del stream resultante
                .forEach(nombre -> System.out.println(nombre));
    }
}
