package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Represents a generic bird in the conservatory.
 * Uses FoodType enum for favorite food.
 */
public abstract class Bird {

    private final String name;
    private final List<FoodType> favoriteFood; // 2–4 items
    private final int numberOfWings;
    private final boolean extinct;
    private final String beakType;
    private final boolean migrates;
    private final String species;

    protected Bird(
            String name,
            List<FoodType> favoriteFood,
            int numberOfWings,
            boolean extinct,
            String beakType,
            boolean migrates,
            String species
    ) {
        this.name = requireNonBlank(name);
        this.favoriteFood = validateFoods(favoriteFood);

        if (numberOfWings < 0) {
            throw new IllegalArgumentException("Number of wings cannot be negative");
        }
        this.numberOfWings = numberOfWings;

        this.extinct = extinct;
        this.beakType = requireNonBlank(beakType);
        this.migrates = migrates;
        this.species = requireNonBlank(species);
    }

    // ========================
    // GETTERS (match UML names)
    // ========================

    public String getName() {
        return name;
    }

    /** UML calls this getFavoriteFood() */
    public List<FoodType> getFavoriteFood() {
        return new ArrayList<>(favoriteFood); // defensive copy
    }

    public int getNumberOfWings() {
        return numberOfWings;
    }

    public boolean isExtinct() {
        return extinct;
    }

    public String getBeakType() {
        return beakType;
    }

    /** UML calls this getMigrates() */
    public boolean getMigrates() {
        return migrates;
    }

    public String getSpecies() {
        return species;
    }

    // ========================
    // VALIDATION HELPERS
    // ========================

    private static List<FoodType> validateFoods(List<FoodType> foods) {
        Objects.requireNonNull(foods, "favoriteFood cannot be null");

        if (foods.size() < 2 || foods.size() > 4) {
            throw new IllegalArgumentException("Must provide 2–4 foods");
        }

        // Optional: prevent null entries
        if (foods.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("favoriteFood cannot contain null");
        }

        return Collections.unmodifiableList(new ArrayList<>(foods));
    }

    private static String requireNonBlank(String s) {
        if (s == null || s.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid string");
        }
        return s.trim();
    }

    @Override
    public String toString() {
        return name + " (" + species + ")";
    }
}