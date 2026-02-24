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
                List.of(FoodType.INSECTS, FoodType.LARVAE),
                false,
                4
        );
    }

    private FlightlessBird emu() {
        return new FlightlessBird(
                "Eddie",
                "Emu",
                false,
                0,
                List.of(FoodType.INSECTS, FoodType.SEEDS, FoodType.VEGETATION),
                false,
                150
        );
    }

    private FlightlessBird moa() {
        return new FlightlessBird(
                "Maurice",
                "Moa",
                true,
                0,
                List.of(FoodType.VEGETATION, FoodType.SEEDS, FoodType.BERRIES, FoodType.NUTS),
                false,
                100
        );
    }

    private FlightlessBird penguin(){
        return new FlightlessBird("terry",
                "penguin",
                false,
                0,
                List.of(FoodType.FISH,FoodType.AQUATIC_INVERTEBRATES),
                true,
                100
        );
    }

    //valid constructor
    @Test
    void testMultipleValidFlightlessBirdsCreation() {
        assertNotNull(kiwi());
        assertNotNull(emu());
        assertNotNull(moa());
    }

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
    void testFlippersTrue(){
        assertEquals(true,penguin().getHasFlippers());
        assertEquals(false,emu().getHasFlippers());

    }

    @Test
    void testWeight(){
        assertEquals(100,penguin().getWeight());
        assertEquals(150,emu().getWeight());
    }

    @Test
    void testWeightZeroOrNegativeFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new FlightlessBird("Tiny", "Kiwi", false, 0,
                        List.of(FoodType.INSECTS, FoodType.LARVAE),
                        false,
                        0)   // invalid: <= 0
        );

        assertThrows(IllegalArgumentException.class, () ->
                new FlightlessBird("Tiny", "Kiwi", false, 0,
                        List.of(FoodType.INSECTS, FoodType.LARVAE),
                        false,
                        -5)  // invalid: negative
        );
    }

    @Test
    void testWeightTooLargeFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new FlightlessBird("Giant", "Emu", false, 0,
                        List.of(FoodType.INSECTS, FoodType.LARVAE),
                        false,
                        10001)  // invalid: > 10000
        );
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
                List.of(FoodType.INSECTS, FoodType.LARVAE),false,20);
        assertEquals(2, b.getFavoriteFood().size());
    }

    @Test
    void testFoodListExactlyThree() {
        FlightlessBird b = new FlightlessBird("Kiki", "Kiwi", false, 0,
                List.of(FoodType.INSECTS, FoodType.LARVAE, FoodType.SEEDS),false,20);
        assertEquals(3, b.getFavoriteFood().size());
    }

    @Test
    void testFoodListExactlyFour() {
        FlightlessBird b = new FlightlessBird("Kiki", "Kiwi", false, 0,
                List.of(FoodType.INSECTS, FoodType.LARVAE, FoodType.SEEDS, FoodType.BERRIES),false,20);
        assertEquals(4, b.getFavoriteFood().size());
    }

    @Test
    void testFoodListTooSmallFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new FlightlessBird("Kiki", "Kiwi", false, 0,
                        List.of(FoodType.INSECTS),false,20)
        );
    }

    @Test
    void testFoodListTooLargeFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new FlightlessBird("Kiki", "Kiwi", false, 0,
                        List.of(FoodType.INSECTS, FoodType.LARVAE, FoodType.SEEDS,
                                FoodType.BERRIES, FoodType.NUTS),false,20)
        );
    }

    // =====================================================
    // CONSTRUCTOR FAILURE TESTS (Point 4 & 5)
    // =====================================================

    @Test
    void testNullNameFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new FlightlessBird(null, "Kiwi", false, 0,
                        List.of(FoodType.INSECTS, FoodType.LARVAE),false,20)
        );
    }

    @Test
    void testEmptyNameFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new FlightlessBird("", "Kiwi", false, 0,
                        List.of(FoodType.INSECTS, FoodType.LARVAE),false,20)
        );
    }

    @Test
    void testNullSpeciesFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new FlightlessBird("Kiki", null, false, 0,
                        List.of(FoodType.INSECTS, FoodType.LARVAE),false,20)
        );
    }

    @Test
    void testEmptySpeciesFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new FlightlessBird("Kiki", "", false, 0,
                        List.of(FoodType.INSECTS, FoodType.LARVAE),false,10)
        );
    }

    @Test
    void testNullFoodListFails() {
        assertThrows(NullPointerException.class, () ->
                new FlightlessBird("Kiki", "Kiwi", false, 0, null,false,10)
        );
    }

    @Test
    void testNegativeWingsFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new FlightlessBird("Kiki", "Kiwi", false, -1,
                        List.of(FoodType.INSECTS, FoodType.LARVAE),false,20)
        );
    }

    @Test
    void testMultipleInvalidInputsFail() {
        assertThrows(Exception.class, () ->
                new FlightlessBird(null, null, false, -1, null,false,20)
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