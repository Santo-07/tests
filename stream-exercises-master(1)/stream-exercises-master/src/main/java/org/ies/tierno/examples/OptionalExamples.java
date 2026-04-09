package org.ies.tierno.examples;

import org.ies.tierno.execises.Customer;
import org.ies.tierno.execises.Order;

import java.util.Optional;

public class OptionalExamples {

    public static Optional<Order> findOrder(Optional<Customer> customerOpt, int orderId) {
        return customerOpt.flatMap((customer) ->
                customer.getOrders()
                        .stream()
                        .filter(order -> order.getId() == orderId)
                        .findFirst()
        );
    }


    public static Optional<Integer> getMessageLength(Optional<String> optionalMessage) {
        // El método get es mejor no utilizarlo nunca
        return optionalMessage.map(message -> message.length());
    }

    public static void main(String[] args) {
        // Devuelve un Optional<Integer> que contiene el valor 4
        Optional<Integer> lengthOpt1 = getMessageLength(Optional.of("Hola"))
                .filter(length -> length > 3);
        System.out.println(lengthOpt1);

        // Devuelve un Optional<Integer> vacío, porque optionalEmptyMessage está vacío
        Optional<Integer> lengthOpt2 = getMessageLength(Optional.empty());
        System.out.println(lengthOpt2);
    }

}
