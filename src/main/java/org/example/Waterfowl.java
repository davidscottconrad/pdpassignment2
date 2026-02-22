package org.example;

import java.util.List;

/**
 * Waterfowl such as ducks, swans, and geese.
 */
public class Waterfowl extends WaterBird {

    public Waterfowl(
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