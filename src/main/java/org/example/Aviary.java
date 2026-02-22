package org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a single aviary in the conservatory.
 * An aviary can house up to 5 birds, subject to compatibility rules.
 */
public class Aviary {

    private static final int MAX_BIRDS = 5;
    private final List<Bird> birds = new ArrayList<>();

    /**
     * Attempts to add a bird to this aviary.
     *
     * Rules:
     * - Cannot add null or extinct birds
     * - Cannot exceed capacity
     * - Certain bird types cannot mix with others
     *
     * @param bird the bird to add
     * @return true if added successfully, false otherwise
     */
    public boolean addBird(Bird bird) {

        if (bird == null || bird.isExtinct()) return false;
        if (birds.size() >= MAX_BIRDS) return false;

        // Empty aviary accepts any bird
        if (birds.isEmpty()) {
            return birds.add(bird);
        }

        Bird first = birds.get(0);

        // Enforce non-mixing rules
        if (!areCompatible(first, bird)) {
            return false;
        }

        return birds.add(bird);
    }

    /**
     * Determines whether two birds can share an aviary.
     */
    private boolean areCompatible(Bird a, Bird b) {

        if (a instanceof FlightlessBird || b instanceof FlightlessBird) {
            return a instanceof FlightlessBird && b instanceof FlightlessBird;
        }

        if (a instanceof BirdOfPrey || b instanceof BirdOfPrey) {
            return a instanceof BirdOfPrey && b instanceof BirdOfPrey;
        }

        if (a instanceof Waterfowl || b instanceof Waterfowl) {
            return a instanceof Waterfowl && b instanceof Waterfowl;
        }

        return true;
    }

    /**
     * Returns a copy of the birds in this aviary.
     */
    public List<Bird> getBirds() {
        return new ArrayList<>(birds);
    }

    /**
     * @return true if this aviary has no birds
     */
    public boolean isEmpty() {
        return birds.isEmpty();
    }

    /**
     * Returns a descriptive sign for guests that lists each bird housed in this aviary
     * along with its defining characteristics and any interesting information.
     *
     * @return a formatted string describing all birds in this aviary
     */
    public String getSign() {

        if (birds.isEmpty()) {
            return "Empty Aviary";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("=== Aviary Sign ===\n");
        sb.append("Number of birds: ").append(birds.size()).append("\n");

        for (Bird b : birds) {
            sb.append("\n");
            sb.append("Name: ").append(b.getName()).append("\n");
            sb.append("Species: ").append(b.getSpecies()).append("\n");
            sb.append("Wings: ").append(b.getNumberOfWings()).append("\n");
            sb.append("Beak Type: ").append(b.getBeakType()).append("\n");
            sb.append("Migrates: ").append(b.getMigrates() ? "Yes" : "No").append("\n");
            sb.append("Extinct: ").append(b.isExtinct() ? "Yes" : "No").append("\n");
            sb.append("Favorite Foods: ").append(b.getFavoriteFood()).append("\n");

            // Parrot-specific info
            if (b instanceof Parrot) {
                Parrot p = (Parrot) b;
                sb.append("Vocabulary Size: ").append(p.getVocabularySize()).append(" words\n");
                sb.append("Favorite Saying: \"").append(p.getFavoriteSaying()).append("\"\n");
            }

            // Water bird-specific info (Shorebird, Waterfowl)
            if (b instanceof WaterBird) {
                WaterBird wb = (WaterBird) b;
                sb.append("Water Body: ").append(wb.getWaterBody()).append("\n");
            }

            // Pigeon-specific info
            if (b instanceof Pigeon) {
                Pigeon pg = (Pigeon) b;
                sb.append("Domesticated: ").append(pg.isDomesticated() ? "Yes" : "No").append("\n");
                sb.append("Plumage Colors: ").append(pg.getPlumageColors()).append("\n");
                sb.append("Trained Behavior: ").append(pg.getTrainedBehavior()).append("\n");
            }
        }

        return sb.toString().trim();
    }

    @Override
    public String toString() {
        return birds.toString();
    }
}