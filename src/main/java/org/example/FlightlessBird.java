package org.example;

import java.util.List;

/**
 * Represents birds that cannot fly.
 */
public class FlightlessBird extends Bird {

    private static final String BEAK_TYPE = "Short";
    private static final boolean MIGRATES = false;

    public FlightlessBird(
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