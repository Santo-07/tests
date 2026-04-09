package org.ies.tierno.examples;

import java.util.List;

public class LimitExample {
    public static void main(String[] args) {
        List<String> names = List.of("Juanaaaaa", "María", "Carlos");
        // Ordenará los String en orden alfabético
        names
                .stream()
                // Expresamos el comparador con una Lambda (String, String) -> Integer
                .skip(1)
                .limit(2)
                .forEach(System.out::println);
    }
}
