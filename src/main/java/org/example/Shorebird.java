package org.example;

import java.util.List;

/**
 * Shorebirds that live along coastlines.
 */
public class Shorebird extends WaterBird {

    public Shorebird(
            String name,
            String species,
            boolean extinct,
            int numberOfWings,
            List<FoodType> foods,
            String waterBody
    ) {
        super(name, species, extinct, numberOfWings, foods, waterBody);
    }
}