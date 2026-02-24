package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class ShorebirdTest {

    private Shorebird puffin() {
        return new Shorebird(
                "Pepper",
                "Horned Puffin",
                false,
                2,
                List.of(FoodType.FISH, FoodType.AQUATIC_INVERTEBRATES),
                "Ocean Coast",
                15,
                5
        );
    }

    private Shorebird africanJacana() {
        return new Shorebird(
                "Jack",
                "African Jacana",
                false,
                2,
                List.of(FoodType.INSECTS, FoodType.AQUATIC_INVERTEBRATES, FoodType.SEEDS),
                "Freshwater Lake",
                20,
                4
        );
    }

    private Shorebird greatAuk() {
        return new Shorebird(
                "Augustus",
                "Great Auk",
                true,
                2,
                List.of(FoodType.FISH, FoodType.AQUATIC_INVERTEBRATES,
                        FoodType.INSECTS, FoodType.LARVAE),
                "North Atlantic",
                12,
                6
        );
    }

    // CONSTRUCTOR — VALID CREATION
    @Test
    void testMultipleValidShorebirdsCreation() {
        assertNotNull(puffin());
        assertNotNull(africanJacana());
        assertNotNull(greatAuk());
    }

   // GETTER VALUE VERIFICATION

    @Test
    void testGetName() {
        assertEquals("Pepper", puffin().getName());
        assertEquals("Jack", africanJacana().getName());
        assertEquals("Augustus", greatAuk().getName());
    }

    @Test
    void testGetSpecies() {
        assertEquals("Horned Puffin", puffin().getSpecies());
        assertEquals("African Jacana", africanJacana().getSpecies());
        assertEquals("Great Auk", greatAuk().getSpecies());
    }

    @Test
    void testGetNumberOfWings() {
        assertEquals(2, puffin().getNumberOfWings());
        assertEquals(2, africanJacana().getNumberOfWings());
    }

    @Test
    void testIsExtinct() {
        assertFalse(puffin().isExtinct());
        assertFalse(africanJacana().isExtinct());
        assertTrue(greatAuk().isExtinct());
    }

    @Test
    void testGetBeakType() {
        assertEquals("Flat", puffin().getBeakType());
        assertEquals("Flat", africanJacana().getBeakType());
    }

    @Test
    void testGetMigrates() {
        assertTrue(puffin().getMigrates());
        assertTrue(africanJacana().getMigrates());
    }

    @Test
    void testGetWaterBody() {
        assertEquals("Ocean Coast", puffin().getWaterBody());
        assertEquals("Freshwater Lake", africanJacana().getWaterBody());
        assertEquals("North Atlantic", greatAuk().getWaterBody());
    }

    @Test
    void testGetFavoriteFoodContents() {
        assertTrue(puffin().getFavoriteFood().contains(FoodType.FISH));
        assertTrue(africanJacana().getFavoriteFood().contains(FoodType.INSECTS));
    }

    // LEG LENGTH AND BEAK LENGTH TESTS

    @Test
    void testGetLegLength() {
        assertEquals(15, puffin().getLegLength());
        assertEquals(20, africanJacana().getLegLength());
        assertEquals(12, greatAuk().getLegLength());
    }

    @Test
    void testGetBeakLength() {
        assertEquals(5, puffin().getBeakLength());
        assertEquals(4, africanJacana().getBeakLength());
        assertEquals(6, greatAuk().getBeakLength());
    }

    @Test
    void testZeroLegLengthFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Shorebird("Pepper", "Horned Puffin", false, 2,
                        List.of(FoodType.FISH, FoodType.INSECTS), "Ocean", 0, 5)
        );
    }

    @Test
    void testNegativeLegLengthFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Shorebird("Pepper", "Horned Puffin", false, 2,
                        List.of(FoodType.FISH, FoodType.INSECTS), "Ocean", -1, 5)
        );
    }

    @Test
    void testZeroBeakLengthFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Shorebird("Pepper", "Horned Puffin", false, 2,
                        List.of(FoodType.FISH, FoodType.INSECTS), "Ocean", 15, 0)
        );
    }

    @Test
    void testNegativeBeakLengthFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Shorebird("Pepper", "Horned Puffin", false, 2,
                        List.of(FoodType.FISH, FoodType.INSECTS), "Ocean", 15, -1)
        );
    }

   // FOOD LIST BOUNDARY TESTS

    @Test
    void testFoodListExactlyTwo() {
        Shorebird s = new Shorebird("Pepper", "Horned Puffin", false, 2,
                List.of(FoodType.FISH, FoodType.INSECTS), "Ocean", 15, 5);
        assertEquals(2, s.getFavoriteFood().size());
    }

    @Test
    void testFoodListExactlyThree() {
        Shorebird s = new Shorebird("Pepper", "Horned Puffin", false, 2,
                List.of(FoodType.FISH, FoodType.INSECTS, FoodType.EGGS), "Ocean", 15, 5);
        assertEquals(3, s.getFavoriteFood().size());
    }

    @Test
    void testFoodListExactlyFour() {
        Shorebird s = new Shorebird("Pepper", "Horned Puffin", false, 2,
                List.of(FoodType.FISH, FoodType.INSECTS, FoodType.EGGS, FoodType.LARVAE), "Ocean", 15, 5);
        assertEquals(4, s.getFavoriteFood().size());
    }

    @Test
    void testFoodListTooSmallFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Shorebird("Pepper", "Horned Puffin", false, 2,
                        List.of(FoodType.FISH), "Ocean", 15, 5)
        );
    }

    @Test
    void testFoodListTooLargeFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Shorebird("Pepper", "Horned Puffin", false, 2,
                        List.of(FoodType.FISH, FoodType.INSECTS, FoodType.EGGS,
                                FoodType.LARVAE, FoodType.SEEDS), "Ocean", 15, 5)
        );
    }

   // CONSTRUCTOR FAILURE TESTS

    @Test
    void testNullNameFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Shorebird(null, "Horned Puffin", false, 2,
                        List.of(FoodType.FISH, FoodType.INSECTS), "Ocean", 15, 5)
        );
    }

    @Test
    void testEmptyNameFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Shorebird("", "Horned Puffin", false, 2,
                        List.of(FoodType.FISH, FoodType.INSECTS), "Ocean", 15, 5)
        );
    }

    @Test
    void testNullSpeciesFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Shorebird("Pepper", null, false, 2,
                        List.of(FoodType.FISH, FoodType.INSECTS), "Ocean", 15, 5)
        );
    }

    @Test
    void testEmptySpeciesFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Shorebird("Pepper", "", false, 2,
                        List.of(FoodType.FISH, FoodType.INSECTS), "Ocean", 15, 5)
        );
    }

    @Test
    void testNullWaterBodyFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Shorebird("Pepper", "Horned Puffin", false, 2,
                        List.of(FoodType.FISH, FoodType.INSECTS), null, 15, 5)
        );
    }

    @Test
    void testEmptyWaterBodyFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Shorebird("Pepper", "Horned Puffin", false, 2,
                        List.of(FoodType.FISH, FoodType.INSECTS), "", 15, 5)
        );
    }

    @Test
    void testNullFoodListFails() {
        assertThrows(NullPointerException.class, () ->
                new Shorebird("Pepper", "Horned Puffin", false, 2, null, "Ocean", 15, 5)
        );
    }

    @Test
    void testNegativeWingsFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Shorebird("Pepper", "Horned Puffin", false, -1,
                        List.of(FoodType.FISH, FoodType.INSECTS), "Ocean", 15, 5)
        );
    }

   // INHERITANCE TEST

    @Test
    void testBirdReferenceAccessesInheritedGetters() {
        Bird b = puffin();

        assertEquals("Horned Puffin", b.getSpecies());
        assertEquals("Flat", b.getBeakType());
        assertFalse(b.isExtinct());
        assertTrue(b.getMigrates());
        assertEquals(2, b.getNumberOfWings());
    }
}