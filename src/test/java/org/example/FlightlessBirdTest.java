package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class FlightlessBirdTest {

    private FlightlessBird kiwi() {
        return new FlightlessBird(
                "Kiki",
                "Kiwi",
                false,
                0,
                List.of(FoodType.INSECTS, FoodType.LARVAE)
        );
    }

    private FlightlessBird emu() {
        return new FlightlessBird(
                "Eddie",
                "Emu",
                false,
                0,
                List.of(FoodType.INSECTS, FoodType.SEEDS, FoodType.VEGETATION)
        );
    }

    private FlightlessBird moa() {
        return new FlightlessBird(
                "Maurice",
                "Moa",
                true,
                0,
                List.of(FoodType.VEGETATION, FoodType.SEEDS, FoodType.BERRIES, FoodType.NUTS)
        );
    }

    // =====================================================
    // CONSTRUCTOR — VALID CREATION
    // =====================================================

    @Test
    void testMultipleValidFlightlessBirdsCreation() {
        assertNotNull(kiwi());
        assertNotNull(emu());
        assertNotNull(moa());
    }

    // =====================================================
    // GETTER VALUE VERIFICATION (Point 2)
    // =====================================================

    @Test
    void testGetName() {
        assertEquals("Kiki", kiwi().getName());
        assertEquals("Eddie", emu().getName());
        assertEquals("Maurice", moa().getName());
    }

    @Test
    void testGetSpecies() {
        assertEquals("Kiwi", kiwi().getSpecies());
        assertEquals("Emu", emu().getSpecies());
        assertEquals("Moa", moa().getSpecies());
    }

    @Test
    void testGetNumberOfWings() {
        assertEquals(0, kiwi().getNumberOfWings());
        assertEquals(0, emu().getNumberOfWings());
        assertEquals(0, moa().getNumberOfWings());
    }

    @Test
    void testIsExtinct() {
        assertFalse(kiwi().isExtinct());
        assertFalse(emu().isExtinct());
        assertTrue(moa().isExtinct());
    }

    @Test
    void testGetBeakType() {
        assertEquals("Short", kiwi().getBeakType());
        assertEquals("Short", emu().getBeakType());
        assertEquals("Short", moa().getBeakType());
    }

    @Test
    void testGetMigrates() {
        assertFalse(kiwi().getMigrates());
        assertFalse(emu().getMigrates());
        assertFalse(moa().getMigrates());
    }

    @Test
    void testGetFavoriteFoodContents() {
        assertTrue(kiwi().getFavoriteFood().contains(FoodType.LARVAE));
        assertTrue(emu().getFavoriteFood().contains(FoodType.VEGETATION));
        assertTrue(moa().getFavoriteFood().contains(FoodType.NUTS));
    }

    // =====================================================
    // FOOD LIST BOUNDARY TESTS (Point 3)
    // =====================================================

    @Test
    void testFoodListExactlyTwo() {
        FlightlessBird b = new FlightlessBird("Kiki", "Kiwi", false, 0,
                List.of(FoodType.INSECTS, FoodType.LARVAE));
        assertEquals(2, b.getFavoriteFood().size());
    }

    @Test
    void testFoodListExactlyThree() {
        FlightlessBird b = new FlightlessBird("Kiki", "Kiwi", false, 0,
                List.of(FoodType.INSECTS, FoodType.LARVAE, FoodType.SEEDS));
        assertEquals(3, b.getFavoriteFood().size());
    }

    @Test
    void testFoodListExactlyFour() {
        FlightlessBird b = new FlightlessBird("Kiki", "Kiwi", false, 0,
                List.of(FoodType.INSECTS, FoodType.LARVAE, FoodType.SEEDS, FoodType.BERRIES));
        assertEquals(4, b.getFavoriteFood().size());
    }

    @Test
    void testFoodListTooSmallFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new FlightlessBird("Kiki", "Kiwi", false, 0,
                        List.of(FoodType.INSECTS))
        );
    }

    @Test
    void testFoodListTooLargeFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new FlightlessBird("Kiki", "Kiwi", false, 0,
                        List.of(FoodType.INSECTS, FoodType.LARVAE, FoodType.SEEDS,
                                FoodType.BERRIES, FoodType.NUTS))
        );
    }

    // =====================================================
    // CONSTRUCTOR FAILURE TESTS (Point 4 & 5)
    // =====================================================

    @Test
    void testNullNameFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new FlightlessBird(null, "Kiwi", false, 0,
                        List.of(FoodType.INSECTS, FoodType.LARVAE))
        );
    }

    @Test
    void testEmptyNameFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new FlightlessBird("", "Kiwi", false, 0,
                        List.of(FoodType.INSECTS, FoodType.LARVAE))
        );
    }

    @Test
    void testNullSpeciesFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new FlightlessBird("Kiki", null, false, 0,
                        List.of(FoodType.INSECTS, FoodType.LARVAE))
        );
    }

    @Test
    void testEmptySpeciesFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new FlightlessBird("Kiki", "", false, 0,
                        List.of(FoodType.INSECTS, FoodType.LARVAE))
        );
    }

    @Test
    void testNullFoodListFails() {
        assertThrows(NullPointerException.class, () ->
                new FlightlessBird("Kiki", "Kiwi", false, 0, null)
        );
    }

    @Test
    void testNegativeWingsFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new FlightlessBird("Kiki", "Kiwi", false, -1,
                        List.of(FoodType.INSECTS, FoodType.LARVAE))
        );
    }

    @Test
    void testMultipleInvalidInputsFail() {
        assertThrows(Exception.class, () ->
                new FlightlessBird(null, null, false, -1, null)
        );
    }

    // =====================================================
    // INHERITANCE TEST (Point 6)
    // =====================================================

    @Test
    void testBirdReferenceAccessesInheritedGetters() {
        Bird b = kiwi();

        assertEquals("Kiwi", b.getSpecies());
        assertEquals("Short", b.getBeakType());
        assertFalse(b.isExtinct());
        assertFalse(b.getMigrates());
        assertEquals(0, b.getNumberOfWings());
    }
}