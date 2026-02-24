package org.example;

import java.util.List;
import java.util.Map;

/**
 * Driver class demonstrating the bird conservatory system.
 */
public class Main {

    public static void main(String[] args) {

        Conservatory conservatory = new Conservatory();

        // Owl
        Bird owl = new Owl(
                "Snowy Owl",
                "Owl",
                false,
                2,
                List.of(FoodType.SMALL_MAMMALS, FoodType.INSECTS)
        );

        // Parrot
        Bird parrot = new Parrot(
                "African Grey",
                "Parrot",
                false,
                2,
                List.of(FoodType.FRUIT, FoodType.NUTS, FoodType.SEEDS),
                100,
                "Hello!"
        );

        // Bird of Prey
        Bird eagle = new BirdOfPrey(
                "Bald Eagle",
                "Eagle",
                false,
                2,
                List.of(FoodType.FISH, FoodType.SMALL_MAMMALS),4
        );

        // Bird of Prey
        Bird eagle3 = new BirdOfPrey(
                "Bald Eagle",
                "Eagle",
                false,
                2,
                List.of(FoodType.FISH, FoodType.SMALL_MAMMALS),4
        );

        // Bird of Prey
        Bird eagle2 = new BirdOfPrey(
                "Bald Eagle",
                "Eagle",
                false,
                2,
                List.of(FoodType.FISH, FoodType.SMALL_MAMMALS),4
        );

        // Bird of Prey
        Bird eagle4 = new BirdOfPrey(
                "Bald Eagle",
                "Eagle",
                false,
                2,
                List.of(FoodType.FISH, FoodType.SMALL_MAMMALS),4.2
        );

        // Flightless Bird
        Bird kiwi = new FlightlessBird(
                "Kiwi",
                "Kiwi",
                false,
                0,
                List.of(FoodType.INSECTS, FoodType.LARVAE),
                false,
                20
        );

        // Waterfowl
        Bird duck = new Waterfowl(
                "Mallard Duck",
                "Duck",
                false,
                2,
                List.of(FoodType.SEEDS, FoodType.AQUATIC_INVERTEBRATES),
                "Freshwater Lake",
                10
        );

        // Shorebird
        Bird puffin = new Shorebird(
                "Horned Puffin",
                "Puffin",
                false,
                2,
                List.of(FoodType.FISH, FoodType.AQUATIC_INVERTEBRATES),
                "Ocean Coast",
                15,
                5
        );

        Bird dodo = new Pigeon(
                "Dodo",
                "Dodo",
                true,
                2,
                List.of("White", "Gray"),
                false,
                "None",
                List.of(FoodType.SEEDS, FoodType.NUTS)

        );

        Bird grayPigion = new Pigeon(
                "Jim",
                "Gray Pigeon",
                false,
                2,
                List.of("White", "Gray"),
                false,
                "None",
                List.of(FoodType.SEEDS, FoodType.NUTS)

        );

        // Rescue birds
        conservatory.rescueBird(owl);
        conservatory.rescueBird(parrot);
        conservatory.rescueBird(eagle);
        conservatory.rescueBird(kiwi);
        conservatory.rescueBird(duck);
        conservatory.rescueBird(puffin);
        conservatory.rescueBird(eagle3);
        conservatory.rescueBird(eagle2);
        conservatory.rescueBird(eagle2);
        conservatory.rescueBird(eagle2);
        conservatory.rescueBird(eagle2);
        System.out.println("DODO -----------------");
        System.out.println("DODO -----------------");
        System.out.println("DODO -----------------");
        System.out.println("DODO -----------------");
        conservatory.rescueBird(dodo);
        conservatory.rescueBird(grayPigion);
        conservatory.rescueBird(grayPigion);
        conservatory.rescueBird(grayPigion);
        conservatory.rescueBird(grayPigion);
        conservatory.rescueBird(grayPigion);
        conservatory.rescueBird(grayPigion);
        conservatory.placeInAviary(eagle, 6);
        conservatory.placeInAviary(eagle2, 6);
        conservatory.placeInAviary(eagle3, 6);
        conservatory.placeInAviary(grayPigion, 6);


        // Lookup (by species)
        System.out.println("Owl is in Aviary: "
                + conservatory.findBird("Owl"));

        //  Signs for first few aviaries
        System.out.println("\n--- Aviary Signs ---");
        for (int i = 0; i < 6; i++) {
            System.out.println("Aviary " + i + ":");
            System.out.println(conservatory.getAviarySign(i));
            System.out.println();
        }

        //  Map of aviaries
        System.out.println("--- Conservatory Map ---");
        System.out.println(conservatory.getMap());

        // Alphabetical index
        System.out.println("--- Bird Index ---");
        System.out.println(conservatory.getIndex());

        //  Food inventory
        Map<FoodType, Integer> inventory = conservatory.getFoodInventory();

        System.out.println("--- Food Inventory ---");
        for (Map.Entry<FoodType, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}