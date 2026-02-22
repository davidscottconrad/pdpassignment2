package org.example;

import java.util.List;

/**
 * Represents owls.
 */
public class Owl extends Bird {

    private static final String BEAK_TYPE = "Hooked";
    private static final boolean MIGRATES = false;

    public Owl(
            String name,
            String species,
            boolean extinct,
            int numberOfWings,
            List<FoodType> foods
    ) {
        super(
                name,
                foods,
                numberOfWings,
                extinct,
                BEAK_TYPE,
                MIGRATES,
                species
        );
    }
}