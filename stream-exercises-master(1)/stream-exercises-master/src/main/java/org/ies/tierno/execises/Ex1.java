package org.ies.tierno.execises;

import java.util.Arrays;
import java.util.List;

public class Ex1 {
    public static void main(String[] args) {
        List<String> numbers = List.of("Bob", "Peppa", "George");

        numbers
                .stream()
                .forEach(System.out::println);

    }
}
