package org.example;

import java.util.List;

public class FlightlessBird extends Bird {

    private static final String BEAK_TYPE = "Short";
    private static final boolean MIGRATES = false;
    private final boolean hasFlippers;
    private final int Weight;
    public FlightlessBird(
            String name,
            String species,
            boolean extinct,
            int numberOfWings,
            List<FoodType> foods,
            boolean hasFlippers,
            int weight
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
        this.hasFlippers = hasFlippers;
        if (weight <= 0){
            throw new IllegalArgumentException("Weight cannot be less than or equal to 0");
        }
        if (weight > 10000){
            throw new IllegalArgumentException("Weight cannot be more than 10000");
        }
        Weight = weight;
    }

    public boolean getHasFlippers() {
        return this.hasFlippers;
    }

    public int getWeight(){
        return this.Weight;
    }

}