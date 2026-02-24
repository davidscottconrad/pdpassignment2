package org.example;

import java.util.List;

/**
 * Shorebirds that live along coastlines.
 */
public class Shorebird extends WaterBird {

    private int legLength;
    private int beakLength;

    public Shorebird(
            String name,
            String species,
            boolean extinct,
            int numberOfWings,
            List<FoodType> foods,
            String waterBody,
            int legLength,
            int beakLength
    ) {
        super(name, species, extinct, numberOfWings, foods, waterBody);
        if (legLength <= 0) {
            throw new IllegalArgumentException("Leg length must be greater than 0.");
        }
        if (beakLength <= 0) {
            throw new IllegalArgumentException("Beak length must be greater than 0.");
        }
        this.legLength = legLength;
        this.beakLength = beakLength;
    }

    public int getLegLength() {
        return legLength;
    }

    public int getBeakLength() {
        return beakLength;
    }
}