package org.ies.tierno.execises;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Execises {


    public static List<Integer> sum10(List<Integer> numbers) {
        return numbers
                .stream()
                .map(number -> number + 10)
                .toList();
    }

    public static List<String> mapToEmails(List<Student> students) {
        return students
                .stream()
                .map(student -> student.getEmail())
                .toList();
    }


    public static List<Student> filterByCode(List<Student> students, int zipCode) {
        return students.stream()
                .filter(student -> student.getZipCode() == zipCode)
                .toList();
    }

    public static List<Integer> evenNumbers(List<Integer> nums) {
        return nums.stream()
                .filter(number -> number % 2 == 0)
                .toList();
    }

    public static List<Double> getPrices(List<Order> orders) {
        return orders.stream()
                .map(order -> order.getPrice())
                .toList();
    }

    public static List<OrderItem> getAllOrderItems(List<Order> orders) {
        return orders.stream()
                .flatMap(order -> order.getOrderItems().stream())
                .toList();
    }

    public static Optional<String> first(List<String> words) {
        return words.stream()
                .findFirst();
    }

    public static Optional<String> last(List<String> words) {
        if (words.size() == 0) {
            return Optional.empty();
        }
        return words.stream()
                .skip(words.size() - 1)
                .findFirst();
    }

    public static Double sum(List<Double> numbers) {
        return numbers.stream()
                .reduce(0d, (n1, n2) -> n1 + n2);
    }

    public static Optional<Double> average(List<Double> numbers) {
        return numbers.stream()
                .reduce((n1, n2) -> n1 + n2)
                .map(sum -> sum / numbers.size());
    }

    public static Optional<Integer> min(List<Integer> numbers) {
//        return numbers.stream()
//                .reduce((n1, n2) -> {
//                            if (n1 > n2) {
//                                return n2;
//                            } else {
//                                return n1;
//                            }
//                        }
//                );
        return numbers.stream()
                .min(Integer::compareTo);
    }

    public static Optional<Integer> max(List<Integer> numbers) {
//        return numbers.stream()
//                .reduce((n1, n2) -> {
//                            if (n1 < n2) {
//                                return n2;
//                            } else {
//                                return n1;
//                            }
//                        }
//                );
        return numbers.stream()
                .max(Integer::compareTo);
    }

    public static Optional<Order> cheapestOrder(List<Order> numbers) {
        return numbers.stream()
                .min(Comparator.comparing(Order::getPrice));
    }

    public static List<Double> junction(List<Double> numbers1, List<Double> numbers2) {
        return numbers1.stream()
                .filter(number -> numbers2.contains(number))
                .toList();
    }

    public static Double calculateTotalPrice(List<Order> orders) {
        return orders.stream()
                .map(order -> order.getPrice())
                .reduce(0d, (p1, p2) -> p1 + p2);
    }
}
