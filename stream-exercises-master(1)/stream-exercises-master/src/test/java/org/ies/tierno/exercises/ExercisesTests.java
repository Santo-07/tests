package org.ies.tierno.exercises;

import org.ies.tierno.execises.Execises;
import org.ies.tierno.execises.Order;
import org.ies.tierno.execises.OrderItem;
import org.ies.tierno.execises.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class ExercisesTests {

    @Test
    public void sum10Test() {
        var numbers = List.of(3, 1, 15);

        var result = Execises.sum10(numbers);

        Assertions.assertEquals(List.of(13, 11, 25), result);
    }

    @Test
    public void mapToEmailsTest() {
        List<Student> students = List.of(
                new Student("1X", "Bob", "Esponja", "bob@esponja.org", 28000),
                new Student("2X", "Peppa", "Pig", "peppa@pig.org", 28001),
                new Student("3X", "George", "Pig", "george@pig.org", 28001)
        );

        var result = Execises.mapToEmails(students);

        Assertions.assertEquals(
                List.of("bob@esponja.org", "peppa@pig.org", "george@pig.org"),
                result
        );

    }

    @Test
    public void filterByZipCodeTest() {

        List<Student> students = List.of(
                new Student("1X", "Bob", "Esponja", "bob@esponja.org", 28000),
                new Student("2X", "Peppa", "Pig", "peppa@pig.org", 28001),
                new Student("3X", "George", "Pig", "george@pig.org", 28001)
        );

        var res = Execises.filterByCode(students, 28001);

        Assertions.assertEquals(
                List.of(
                        new Student("2X", "Peppa", "Pig", "peppa@pig.org", 28001),
                        new Student("3X", "George", "Pig", "george@pig.org", 28001)
                ), res
        );
    }

    @Test
    public void pairNumsTests() {
        List<Integer> nums = List.of(1, 3, 4, 6);

        List<Integer> res = Execises.evenNumbers(nums);

        Assertions.assertEquals(List.of(4, 6), res);
    }

    @Test
    public void getPricesTest() {
        List<Order> orders = List.of(
                new Order(1, LocalDate.now(), 34.2, List.of()),
                new Order(2, LocalDate.now(), 14.2, List.of()),
                new Order(3, LocalDate.now(), 4.2, List.of())
        );

        List<Double> res = Execises.getPrices(orders);

        Assertions.assertEquals(List.of(34.2, 14.2, 4.2), res);
    }

    @Test
    public void getAllOrderItemsTest() {
        List<Order> orders = List.of(
                new Order(1, LocalDate.now(), 34.2, List.of(
                        new OrderItem(1, 1),
                        new OrderItem(2, 2)
                )),
                new Order(2, LocalDate.now(), 14.2, List.of(
                        new OrderItem(3, 1),
                        new OrderItem(2, 2)
                )),
                new Order(3, LocalDate.now(), 4.2, List.of(
                        new OrderItem(1, 1)
                ))
        );

        List<OrderItem> res = Execises.getAllOrderItems(orders);

        Assertions.assertEquals(
                List.of(
                        new OrderItem(1, 1),
                        new OrderItem(2, 2),
                        new OrderItem(3, 1),
                        new OrderItem(2, 2),
                        new OrderItem(1, 1)
                ),
                res
        );
    }

    @Test
    public void firstTest() {
        List<String> words = List.of("Hola", "mundo");

        var res = Execises.first(words);

        Assertions.assertEquals(Optional.of("Hola"), res);
    }

    @Test
    public void firstEmptyTest() {
        List<String> words = List.of();

        var res = Execises.first(words);

        Assertions.assertTrue(res.isEmpty());
    }

    @Test
    public void lastTest() {
        List<String> words = List.of("Hola", "mundo");

        var res = Execises.last(words);

        Assertions.assertEquals(Optional.of("mundo"), res);
    }

    @Test
    public void lastEmptyTest() {
        List<String> words = List.of();

        var res = Execises.last(words);

        Assertions.assertTrue(res.isEmpty());
    }

    @Test
    public void sumTest() {
        List<Double> numbers = List.of(7d, 3.5d, 2d);

        var res = Execises.sum(numbers);

        Assertions.assertEquals(12.5d, res, 0.000001);
    }

    @Test
    public void sumEmptyTest() {
        List<Double> numbers = List.of();

        var res = Execises.sum(numbers);

        Assertions.assertEquals(0d, res, 0.000001);
    }

    @Test
    public void averageTest() {
        List<Double> numbers = List.of(7d, 3d, 2d);

        var res = Execises.average(numbers);

        Assertions.assertTrue(res.isPresent());
        res.ifPresent(average -> Assertions.assertEquals(4, average, 0.000001));
    }

    @Test
    public void averageEmptyTest() {
        List<Double> numbers = List.of();

        var res = Execises.average(numbers);

        Assertions.assertTrue(res.isEmpty());
    }

    @Test
    public void minTest() {
        List<Integer> numbers = List.of(7, 3, 2);

        var res = Execises.min(numbers);

        Assertions.assertTrue(res.isPresent());
        res.ifPresent(min -> Assertions.assertEquals(2, min));
    }

    @Test
    public void minEmptyTest() {
        List<Integer> numbers = List.of();

        var res = Execises.min(numbers);

        Assertions.assertTrue(res.isEmpty());
    }

    @Test
    public void maxTest() {
        List<Integer> numbers = List.of(7, 3, 2);

        var res = Execises.max(numbers);

        Assertions.assertTrue(res.isPresent());
        res.ifPresent(min -> Assertions.assertEquals(7, min));
    }

    @Test
    public void maxEmptyTest() {
        List<Integer> numbers = List.of();

        var res = Execises.max(numbers);

        Assertions.assertTrue(res.isEmpty());
    }

    @Test
    public void juntionTest() {
        List<Double> numbers1 = List.of(7d, 3d, 2d);
        List<Double> numbers2 = List.of(7d, 3d, 5d);

        var res = Execises.junction(numbers1, numbers2);

        Assertions.assertEquals(
                List.of(7d, 3d),
                res
        );
    }

    @Test
    public void juntionEmptyTest() {
        List<Double> numbers1 = List.of(8d, 9d, 2d);
        List<Double> numbers2 = List.of(7d, 3d, 5d);

        var res = Execises.junction(numbers1, numbers2);

        Assertions.assertEquals(
                List.of(),
                res
        );
    }

    @Test
    public void calculateTotalPriceTest() {
        List<Order> orders = List.of(
                new Order(1, LocalDate.now(), 23, List.of()),
                new Order(2, LocalDate.now(), 22, List.of())
        );

        double res = Execises.calculateTotalPrice(orders);

        Assertions.assertEquals(45d, res, 0.000001);
    }

    @Test
    public void calculateTotalPriceEmptyTest() {
        List<Order> orders = List.of();

        double res = Execises.calculateTotalPrice(orders);

        Assertions.assertEquals(0d, res, 0.000001);
    }
}
