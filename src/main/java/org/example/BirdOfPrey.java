package org.example;

import java.util.List;

public class BirdOfPrey extends Bird {

    private static final String BEAK_TYPE = "Hooked";
    private static final boolean MIGRATES = false;
    private final double talonSize;

    public BirdOfPrey(
            String name,
            String species,
            boolean extinct,
            int numberOfWings,
            List<FoodType> foods,
            double talonSize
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
        if (talonSize <= 0 || talonSize > 40){
            throw new IllegalArgumentException("Talon Size cannot be less than or equal to 0 or greater than 40");

        }
        this.talonSize = talonSize;
    }

    public double getTalonSize(){
        return this.talonSize;
    }
}