package org.ies.tierno.execises;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Set;

@Data
@AllArgsConstructor
public class Product {
    private int id;
    private String name;
    private Set<String> tags;
}
