package org.example;

import java.util.List;

/**
 * Represents birds of prey such as hawks and eagles.
 */
public class BirdOfPrey extends Bird {

    private static final String BEAK_TYPE = "Hooked";
    private static final boolean MIGRATES = false;

    public BirdOfPrey(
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