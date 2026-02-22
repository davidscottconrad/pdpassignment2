package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Map;

public class ConservatoryTest {

    private static class TestBird extends Bird {
        TestBird(String name, String species) {
            super(name,
                    List.of(FoodType.FISH, FoodType.INSECTS),
                    2,
                    false,
                    "Flat",
                    true,
                    species);
        }
    }

    @Test
    void testRescueBird() {

        Conservatory c = new Conservatory();
        Bird b = new TestBird("Mallard", "Duck");

        assertTrue(c.rescueBird(b));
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

        Conservatory c = new Conservatory();

        assertFalse(c.rescueBird(extinct));
    }

    @Test
    void testFindBird() {

        Conservatory c = new Conservatory();
        c.rescueBird(new TestBird("Mallard", "Duck"));

        int index = c.findBird("Duck");

        assertTrue(index >= 0);
    }

    @Test
    void testFindBirdNotPresent() {

        Conservatory c = new Conservatory();

        assertEquals(-1, c.findBird("Phoenix"));
    }

    @Test
    void testGetAviarySign() {

        Conservatory c = new Conservatory();
        c.rescueBird(new TestBird("Mallard", "Duck"));

        String sign = c.getAviarySign(0);

        assertNotNull(sign);
    }

    @Test
    void testInvalidAviarySign() {

        Conservatory c = new Conservatory();

        assertEquals("Invalid aviary", c.getAviarySign(100));
    }

    @Test
    void testMapContainsAviaries() {

        Conservatory c = new Conservatory();

        String map = c.getMap();

        assertTrue(map.contains("Aviary 0"));
        assertTrue(map.contains("Aviary 19"));
    }

    @Test
    void testIndexAlphabetical() {

        Conservatory c = new Conservatory();

        c.rescueBird(new TestBird("Bird1", "Zebra Finch"));
        c.rescueBird(new TestBird("Bird2", "Albatross"));

        String index = c.getIndex();

        assertTrue(index.indexOf("Albatross")
                < index.indexOf("Zebra Finch"));
    }

    @Test
    void testFoodInventory() {

        Conservatory c = new Conservatory();

        c.rescueBird(new TestBird("Bird1", "Duck"));
        c.rescueBird(new TestBird("Bird2", "Goose"));

        Map<FoodType, Integer> inventory = c.getFoodInventory();

        assertEquals(2, inventory.get(FoodType.FISH));
        assertEquals(2, inventory.get(FoodType.INSECTS));
    }
}