package org.example;

import java.util.List;

/**
 * Represents parrots with vocabulary ability.
 */
public class Parrot extends Bird {

    private static final String BEAK_TYPE = "Curved";
    private static final boolean MIGRATES = true;

    private final int vocabularySize;
    private final String favoriteSaying;

    public Parrot(
            String name,
            String species,
            boolean extinct,
            int numberOfWings,
            List<FoodType> foods,
            int vocabularySize,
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

        if (vocabularySize < 0) {
            throw new IllegalArgumentException("Vocabulary size must be >= 0");
        }

        this.vocabularySize = vocabularySize;
        this.favoriteSaying = favoriteSaying;
    }

    public int getVocabularySize() {
        return vocabularySize;
    }

    public String getFavoriteSaying() {
        return favoriteSaying;
    }
}