package org.example;

import java.util.List;

public class Parrot extends Bird {

    private static final String BEAK_TYPE = "Curved";
    private static final boolean MIGRATES = true;

    private final int numberOfWords;
    private final String favoriteSaying;

    public Parrot(
            String name,
            String species,
            boolean extinct,
            int numberOfWings,
            List<FoodType> foods,
            int numberOfWords,
            String favoriteSaying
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

        if (favoriteSaying == null) {
            throw new IllegalArgumentException("Favorite saying cannot be null");
        }

        if (numberOfWords < 0) {
            throw new IllegalArgumentException("Vocabulary size must be >= 0");
        }

        this.numberOfWords = numberOfWords;
        this.favoriteSaying = favoriteSaying;
    }

    public int getNumberOfWords() {
        return numberOfWords;
    }

    public String getFavoriteSaying() {
        return favoriteSaying;
    }
}