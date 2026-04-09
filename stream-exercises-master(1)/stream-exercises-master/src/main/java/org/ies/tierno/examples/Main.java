package org.ies.tierno.examples;

import java.util.List;

public class Main {

    public static int sum(int n1, int n2) {
        return n1 + n2;
    }

    public static void main(String[] args) {
        List<String> names = List.of("Juan", "María", "Carlos");

//        List<String> jNames = new ArrayList<>();
//        for (var name: names) {
//            if(name.startsWith("J")) {
//                jNames.add(name);
//            }
//        }
//        System.out.println(jNames)

        names
                .stream()
                .filter((name) -> name.startsWith("J"))
                .forEach(name -> System.out.println(name));

    }
}