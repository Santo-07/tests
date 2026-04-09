package org.ies.tierno.examples;

import org.ies.tierno.execises.Product;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FlatMapExapmle {
    public static void main(String[] args) {
        List<Product> products = List.of(
                new Product(1, "tornillo", Set.of("Ferretería", "Tornillo")),
                new Product(2, "tuerca", Set.of("Ferretería", "Tuerca")),
                new Product(3, "lápiz", Set.of("Papelería"))
        );

        var tags = products
                .stream()
                .flatMap(p -> p.getTags().stream())
                .collect(Collectors.toSet());

        System.out.println(tags);

    }
}
