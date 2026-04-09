package org.ies.tierno.execises;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class Customer {
    private int id;
    private List<Order> orders;
}
