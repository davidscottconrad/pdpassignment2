package org.example;

import java.util.*;

/**
 * Represents a conservatory that houses 20 birds.
 */
public class Conservatory {

    private static final int MAX_AVIARIES = 20;
    private final List<Aviary> aviaries = new ArrayList<>();

    public Conservatory() {
        for (int i = 0; i < MAX_AVIARIES; i++) {
            aviaries.add(new Aviary());
        }
    }

    /**
     * put bird in aviary
     */
    public boolean rescueBird(Bird bird) {

        if (bird == null || bird.isExtinct()) return false;

        // Try existing compatible aviary first
        for (Aviary aviary : aviaries) {
            if (!aviary.isEmpty() && aviary.addBird(bird)) {
                return true;
            }
        }

        // Otherwise place into empty aviary
        for (Aviary aviary : aviaries) {
            if (aviary.isEmpty()) {
                return aviary.addBird(bird);
            }
        }

        return false;
    }

    /**
     * Find the aviary index containing the bird species.
     */
    public int findBird(String species) {

        if (species == null) return -1;

        for (int i = 0; i < aviaries.size(); i++) {
            for (Bird b : aviaries.get(i).getBirds()) {
                if (b.getSpecies().equalsIgnoreCase(species)) {
                    return i;
                }
            }
        }

        return -1;
    }

    /**
     * Get sign for a specific aviary.
     */
    public String getAviarySign(int aviaryNumber) {

        if (aviaryNumber < 0 || aviaryNumber >= aviaries.size()) {
            return "Invalid aviary";
        }

        return aviaries.get(aviaryNumber).getSign();
    }

    /**
     * Returns a textual map of all aviaries.
     */
    public String getMap() {

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < aviaries.size(); i++) {
            sb.append("Aviary ").append(i).append(": ");

            List<Bird> birds = aviaries.get(i).getBirds();

            sb.append(birds.isEmpty() ? "Empty" : birds);
            sb.append("\n");
        }

        return sb.toString();
    }

    /**
     * Returns alphabetical index of all birds and their locations.
     */
    public String getIndex() {

        List<String> entries = new ArrayList<>();

        for (int i = 0; i < aviaries.size(); i++) {
            for (Bird b : aviaries.get(i).getBirds()) {
                entries.add(b.getSpecies() + " — Aviary " + i);
            }
        }

        Collections.sort(entries);
        return String.join("\n", entries);
    }

    /**
     * Calculates total food requirements by type.
     */
    public Map<FoodType, Integer> getFoodInventory() {

        Map<FoodType, Integer> inventory = new EnumMap<>(FoodType.class);

        for (Aviary aviary : aviaries) {
            for (Bird b : aviary.getBirds()) {
                for (FoodType food : b.getFavoriteFood()) { // FIXED
                    inventory.put(food,
                            inventory.getOrDefault(food, 0) + 1);
                }
            }
        }

        return inventory;
    }

    public boolean placeInAviary(Bird bird, int aviaryIndex) {
        if (bird == null || bird.isExtinct()) return false;
        if (aviaryIndex < 0 || aviaryIndex >= aviaries.size()) return false;

        return aviaries.get(aviaryIndex).addBird(bird); // uses compatibility rules
    }

}