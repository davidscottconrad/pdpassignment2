package org.example;

import java.util.List;

/**
 * Waterfowl such as ducks, swans, and geese.
 */
public class Waterfowl extends WaterBird {

    private int diveDepth;

    public Waterfowl(
            String name,
            String species,
            boolean extinct,
            int numberOfWings,
            List<FoodType> foods,
            String waterBody,
            int diveDepth
    ) {
        super(name, species, extinct, numberOfWings, foods, waterBody);
        if (diveDepth < 0) {
            throw new IllegalArgumentException("Dive depth cannot be negative.");
        }
        this.diveDepth = diveDepth;
    }

    public int getDiveDepth(){
        return this.diveDepth;
    }
}