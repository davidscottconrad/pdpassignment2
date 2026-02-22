package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class AviaryTest {

    // ---- Test bird subclasses ----

    /**
     * Simple concrete Bird for testing.
     */
    private static class TestBird extends Bird {
        TestBird(String name, String species) {
            super(
                    name,
                    List.of(FoodType.FISH, FoodType.INSECTS),
                    2,
                    false,
                    "Flat",
                    true,
                    species
            );
        }
    }

    /**
     * Flightless bird test implementation.
     */
    private static class TestFlightlessBird extends FlightlessBird {
        TestFlightlessBird() {
            super(
                    "Emu",     // name
                    "Emu",     // species
                    false,
                    0,
                    List.of(FoodType.SEEDS, FoodType.VEGETATION)
            );
        }
    }

    /**
     * Bird of prey test implementation.
     */
    private static class TestBirdOfPrey extends BirdOfPrey {
        TestBirdOfPrey() {
            super(
                    "Eagle",   // name
                    "Eagle",   // species
                    false,
                    2,
                    List.of(FoodType.SMALL_MAMMALS, FoodType.OTHER_BIRDS)
            );
        }
    }

    // ---- BASIC TESTS ----

    @Test
    void testEmptyAviary() {
        Aviary a = new Aviary();
        assertTrue(a.isEmpty());
    }

    @Test
    void testAddValidBird() {
        Aviary a = new Aviary();
        assertTrue(a.addBird(new TestBird("Duck", "Duck")));
        assertFalse(a.isEmpty());
    }

    @Test
    void testRejectNullBird() {
        Aviary a = new Aviary();
        assertFalse(a.addBird(null));
    }

    @Test
    void testRejectExtinctBird() {

        Bird extinct = new Bird(
                "Dodo",
                List.of(FoodType.FRUIT, FoodType.SEEDS),
                2,
                true,
                "Short",
                false,
                "Dodo"
        ) {};

        Aviary a = new Aviary();
        assertFalse(a.addBird(extinct));
    }

    // ---- CAPACITY TEST ----

    @Test
    void testCapacityLimit() {

        Aviary a = new Aviary();

        for (int i = 0; i < 5; i++) {
            assertTrue(a.addBird(new TestBird("Bird" + i, "Duck")));
        }

        // Sixth bird should fail
        assertFalse(a.addBird(new TestBird("Extra", "Duck")));
    }

    // ---- COMPATIBILITY RULES ----

    @Test
    void testFlightlessBirdsCannotMix() {

        Aviary a = new Aviary();

        assertTrue(a.addBird(new TestFlightlessBird()));

        // Different type should be rejected
        assertFalse(a.addBird(new TestBird("Duck", "Duck")));
    }

    @Test
    void testBirdsOfPreyCannotMix() {

        Aviary a = new Aviary();

        assertTrue(a.addBird(new TestBirdOfPrey()));

        // Different type should be rejected
        assertFalse(a.addBird(new TestBird("Duck", "Duck")));
    }

    // ---- SIGN TEST ----

    @Test
    void testEmptySign() {
        Aviary a = new Aviary();
        assertEquals("Empty Aviary", a.getSign());
    }

    @Test
    void testNonEmptySign() {

        Aviary a = new Aviary();
        a.addBird(new TestBird("Mallard", "Duck"));

        String sign = a.getSign();

        assertTrue(sign.contains("Mallard"));
        assertTrue(sign.contains("Duck"));
        assertTrue(sign.contains("Beak Type: Flat"));
        assertTrue(sign.contains("Wings: 2"));
        assertTrue(sign.contains("Migrates: Yes"));
        assertTrue(sign.contains("Favorite Foods:"));
        assertTrue(sign.contains("Number of birds: 1"));
    }

    @Test
    void testSignListsMultipleBirds() {

        Aviary a = new Aviary();
        a.addBird(new TestBird("Bird1", "Duck"));
        a.addBird(new TestBird("Bird2", "Duck"));

        String sign = a.getSign();

        assertTrue(sign.contains("Bird1"));
        assertTrue(sign.contains("Bird2"));
        assertTrue(sign.contains("Number of birds: 2"));
    }

    // ---- DEFENSIVE COPY ----

    @Test
    void testGetBirdsDefensiveCopy() {

        Aviary a = new Aviary();
        a.addBird(new TestBird("Duck", "Duck"));

        var list = a.getBirds();
        list.clear();

        // Original should remain unchanged
        assertEquals(1, a.getBirds().size());
    }
}