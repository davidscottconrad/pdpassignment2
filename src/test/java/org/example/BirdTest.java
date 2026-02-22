package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class BirdTest {

    /**
     * Concrete test implementation of abstract Bird
     */
    private static class TestBird extends Bird {
        TestBird(
                String name,
                List<FoodType> favoriteFood,
                int wings,
                boolean extinct,
                String beakType,
                boolean migrates,
                String species
        ) {
            super(name, favoriteFood, wings, extinct,
                    beakType, migrates, species);
        }
    }

    private Bird createValidBird() {
        return new TestBird(
                "Mallard",
                List.of(FoodType.FISH, FoodType.INSECTS),
                2,
                false,
                "Flat",
                true,
                "Duck"
        );
    }

    @Test
    void testValidCreation() {
        Bird b = createValidBird();
        assertNotNull(b);
    }

    @Test
    void testGetters() {
        Bird b = createValidBird();

        assertEquals("Mallard", b.getName());
        assertEquals("Duck", b.getSpecies());
        assertEquals(2, b.getNumberOfWings());
        assertFalse(b.isExtinct());
        assertEquals("Flat", b.getBeakType());
        assertTrue(b.getMigrates());
        assertEquals(
                List.of(FoodType.FISH, FoodType.INSECTS),
                b.getFavoriteFood()
        );
    }

    @Test
    void testToString() {
        Bird b = createValidBird();
        assertEquals("Mallard (Duck)", b.toString());
    }

    // ===== VALIDATION TESTS =====

    @Test
    void testNegativeWingsThrows() {
        assertThrows(IllegalArgumentException.class, () ->
                new TestBird("Bird",
                        List.of(FoodType.FISH, FoodType.INSECTS),
                        -1,
                        false,
                        "Flat",
                        true,
                        "Duck")
        );
    }

    @Test
    void testTooFewFoodsThrows() {
        assertThrows(IllegalArgumentException.class, () ->
                new TestBird("Bird",
                        List.of(FoodType.FISH),
                        2,
                        false,
                        "Flat",
                        true,
                        "Duck")
        );
    }

    @Test
    void testTooManyFoodsThrows() {
        assertThrows(IllegalArgumentException.class, () ->
                new TestBird("Bird",
                        List.of(
                                FoodType.FISH,
                                FoodType.INSECTS,
                                FoodType.SEEDS,
                                FoodType.FRUIT,
                                FoodType.NUTS
                        ),
                        2,
                        false,
                        "Flat",
                        true,
                        "Duck")
        );
    }

    @Test
    void testNullFoodListThrows() {
        assertThrows(NullPointerException.class, () ->
                new TestBird("Bird",
                        null,
                        2,
                        false,
                        "Flat",
                        true,
                        "Duck")
        );
    }

    @Test
    void testBlankNameThrows() {
        assertThrows(IllegalArgumentException.class, () ->
                new TestBird(" ",
                        List.of(FoodType.FISH, FoodType.INSECTS),
                        2,
                        false,
                        "Flat",
                        true,
                        "Duck")
        );
    }

    // ===== DEFENSIVE COPY TEST =====

    @Test
    void testFavoriteFoodDefensiveCopy() {
        Bird b = createValidBird();

        List<FoodType> foods = b.getFavoriteFood();
        foods.clear();

        // original list should remain unchanged
        assertEquals(2, b.getFavoriteFood().size());
    }
}