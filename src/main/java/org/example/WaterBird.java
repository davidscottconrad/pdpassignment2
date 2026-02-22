package org.example;

import java.util.List;

/**
 * Represents birds that live near water.
 */
public abstract class WaterBird extends Bird {

    private static final String BEAK_TYPE = "Flat";
    private static final boolean MIGRATES = true;

    private final String waterBody;

    protected WaterBird(
            String name,
            String species,
            boolean extinct,
            int numberOfWings,
            List<FoodType> foods,
            String waterBody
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

        if (waterBody == null || waterBody.trim().isEmpty()) {
            throw new IllegalArgumentException("Water body required");
        }

        this.waterBody = waterBody.trim();
    }

    public String getWaterBody() {
        return waterBody;
    }
}