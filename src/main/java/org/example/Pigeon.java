package org.example;

import java.util.List;
import java.util.Objects;

/**
 * Represents pigeons (doves), known for feeding their young "bird milk"
 * similar to mammal milk. Tracks domestication status, plumage colors,
 * and any trained behaviors.
 */
public class Pigeon extends Bird {

    private static final String BEAK_TYPE = "Short";
    private static final boolean MIGRATES = false;

    private final boolean domesticated;
    private final List<String> plumageColors;
    private final String trainedBehavior;

    public Pigeon(
            String name,
            String species,
            boolean extinct,
            int numberOfWings,
            List<String> plumageColors,
            boolean domesticated,
            String trainedBehavior,
            List<FoodType> foods
    ) {
        super(name, foods, numberOfWings, extinct, BEAK_TYPE, MIGRATES, species);

        Objects.requireNonNull(plumageColors, "Plumage colors cannot be null");
        if (plumageColors.isEmpty()) {
            throw new IllegalArgumentException("Must provide at least one plumage color");
        }
        if (trainedBehavior == null || trainedBehavior.trim().isEmpty()) {
            throw new IllegalArgumentException("Trained behavior cannot be blank");
        }

        this.domesticated = domesticated;
        this.plumageColors = List.copyOf(plumageColors);
        this.trainedBehavior = trainedBehavior.trim();
    }

    public boolean isDomesticated() {
        return domesticated;
    }

    public List<String> getPlumageColors() {
        return plumageColors;
    }

    public String getTrainedBehavior() {
        return trainedBehavior;
    }
}