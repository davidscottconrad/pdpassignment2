package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class PigeonTest {

    private Pigeon icePigeon() {
        return new Pigeon(
                "Frost",
                "Ice Pigeon",
                false,
                2,
                List.of("White", "Gray"),
                true,
                "Homing",
                List.of(FoodType.SEEDS, FoodType.BERRIES)
        );
    }

    private Pigeon dutchBeautyHomer() {
        return new Pigeon(
                "Dutch",
                "Dutch Beauty Homer",
                false,
                2,
                List.of("Brown", "White", "Black"),
                true,
                "Racing",
                List.of(FoodType.SEEDS, FoodType.VEGETATION, FoodType.BERRIES)
        );
    }

    private Pigeon egyptianSwiftPigeon() {
        return new Pigeon(
                "Cairo",
                "Egyptian Swift Pigeon",
                false,
                2,
                List.of("Gray", "White"),
                false,
                "Aerial display",
                List.of(FoodType.SEEDS, FoodType.NUTS, FoodType.BERRIES, FoodType.VEGETATION)
        );
    }

    // =====================================================
    // CONSTRUCTOR — VALID CREATION
    // =====================================================

    @Test
    void testMultipleValidPigeonsCreation() {
        assertNotNull(icePigeon());
        assertNotNull(dutchBeautyHomer());
        assertNotNull(egyptianSwiftPigeon());
    }

    // =====================================================
    // GETTER VALUE VERIFICATION (Point 2)
    // =====================================================

    @Test
    void testGetName() {
        assertEquals("Frost", icePigeon().getName());
        assertEquals("Dutch", dutchBeautyHomer().getName());
        assertEquals("Cairo", egyptianSwiftPigeon().getName());
    }

    @Test
    void testGetSpecies() {
        assertEquals("Ice Pigeon", icePigeon().getSpecies());
        assertEquals("Dutch Beauty Homer", dutchBeautyHomer().getSpecies());
        assertEquals("Egyptian Swift Pigeon", egyptianSwiftPigeon().getSpecies());
    }

    @Test
    void testGetNumberOfWings() {
        assertEquals(2, icePigeon().getNumberOfWings());
        assertEquals(2, dutchBeautyHomer().getNumberOfWings());
        assertEquals(2, egyptianSwiftPigeon().getNumberOfWings());
    }

    @Test
    void testIsExtinct() {
        assertFalse(icePigeon().isExtinct());
        assertFalse(dutchBeautyHomer().isExtinct());
        assertFalse(egyptianSwiftPigeon().isExtinct());
    }

    @Test
    void testGetBeakType() {
        assertEquals("Short", icePigeon().getBeakType());
        assertEquals("Short", dutchBeautyHomer().getBeakType());
        assertEquals("Short", egyptianSwiftPigeon().getBeakType());
    }

    @Test
    void testGetMigrates() {
        assertFalse(icePigeon().getMigrates());
        assertFalse(dutchBeautyHomer().getMigrates());
        assertFalse(egyptianSwiftPigeon().getMigrates());
    }

    @Test
    void testIsDomesticated() {
        assertTrue(icePigeon().isDomesticated());
        assertTrue(dutchBeautyHomer().isDomesticated());
        assertFalse(egyptianSwiftPigeon().isDomesticated());
    }

    @Test
    void testGetPlumageColors() {
        assertTrue(icePigeon().getPlumageColors().contains("White"));
        assertTrue(dutchBeautyHomer().getPlumageColors().contains("Brown"));
        assertEquals(2, egyptianSwiftPigeon().getPlumageColors().size());
    }

    @Test
    void testGetTrainedBehavior() {
        assertEquals("Homing", icePigeon().getTrainedBehavior());
        assertEquals("Racing", dutchBeautyHomer().getTrainedBehavior());
        assertEquals("Aerial display", egyptianSwiftPigeon().getTrainedBehavior());
    }

    @Test
    void testGetFavoriteFoodContents() {
        assertTrue(icePigeon().getFavoriteFood().contains(FoodType.SEEDS));
        assertTrue(dutchBeautyHomer().getFavoriteFood().contains(FoodType.VEGETATION));
        assertTrue(egyptianSwiftPigeon().getFavoriteFood().contains(FoodType.NUTS));
    }

    // =====================================================
    // FOOD LIST BOUNDARY TESTS (Point 3)
    // =====================================================

    @Test
    void testFoodListExactlyTwo() {
        Pigeon p = new Pigeon("Frost", "Ice Pigeon", false, 2,
                List.of("White"), true, "Homing",
                List.of(FoodType.SEEDS, FoodType.BERRIES));
        assertEquals(2, p.getFavoriteFood().size());
    }

    @Test
    void testFoodListExactlyThree() {
        Pigeon p = new Pigeon("Frost", "Ice Pigeon", false, 2,
                List.of("White"), true, "Homing",
                List.of(FoodType.SEEDS, FoodType.BERRIES, FoodType.NUTS));
        assertEquals(3, p.getFavoriteFood().size());
    }

    @Test
    void testFoodListExactlyFour() {
        Pigeon p = new Pigeon("Frost", "Ice Pigeon", false, 2,
                List.of("White"), true, "Homing",
                List.of(FoodType.SEEDS, FoodType.BERRIES, FoodType.NUTS, FoodType.VEGETATION));
        assertEquals(4, p.getFavoriteFood().size());
    }

    @Test
    void testFoodListTooSmallFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Pigeon("Frost", "Ice Pigeon", false, 2,
                        List.of("White"), true, "Homing",
                        List.of(FoodType.SEEDS))
        );
    }

    @Test
    void testFoodListTooLargeFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Pigeon("Frost", "Ice Pigeon", false, 2,
                        List.of("White"), true, "Homing",
                        List.of(FoodType.SEEDS, FoodType.BERRIES, FoodType.NUTS,
                                FoodType.VEGETATION, FoodType.INSECTS))
        );
    }

    // =====================================================
    // CONSTRUCTOR FAILURE TESTS (Point 4 & 5)
    // =====================================================

    @Test
    void testNullNameFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Pigeon(null, "Ice Pigeon", false, 2,
                        List.of("White"), true, "Homing",
                        List.of(FoodType.SEEDS, FoodType.BERRIES))
        );
    }

    @Test
    void testEmptyNameFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Pigeon("", "Ice Pigeon", false, 2,
                        List.of("White"), true, "Homing",
                        List.of(FoodType.SEEDS, FoodType.BERRIES))
        );
    }

    @Test
    void testNullSpeciesFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Pigeon("Frost", null, false, 2,
                        List.of("White"), true, "Homing",
                        List.of(FoodType.SEEDS, FoodType.BERRIES))
        );
    }

    @Test
    void testEmptySpeciesFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Pigeon("Frost", "", false, 2,
                        List.of("White"), true, "Homing",
                        List.of(FoodType.SEEDS, FoodType.BERRIES))
        );
    }

    @Test
    void testNullPlumageColorsFails() {
        assertThrows(NullPointerException.class, () ->
                new Pigeon("Frost", "Ice Pigeon", false, 2,
                        null, true, "Homing",
                        List.of(FoodType.SEEDS, FoodType.BERRIES))
        );
    }

    @Test
    void testEmptyPlumageColorsFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Pigeon("Frost", "Ice Pigeon", false, 2,
                        List.of(), true, "Homing",
                        List.of(FoodType.SEEDS, FoodType.BERRIES))
        );
    }

    @Test
    void testBlankTrainedBehaviorFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Pigeon("Frost", "Ice Pigeon", false, 2,
                        List.of("White"), true, "",
                        List.of(FoodType.SEEDS, FoodType.BERRIES))
        );
    }

    @Test
    void testNullFoodListFails() {
        assertThrows(NullPointerException.class, () ->
                new Pigeon("Frost", "Ice Pigeon", false, 2,
                        List.of("White"), true, "Homing", null)
        );
    }

    @Test
    void testNegativeWingsFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Pigeon("Frost", "Ice Pigeon", false, -1,
                        List.of("White"), true, "Homing",
                        List.of(FoodType.SEEDS, FoodType.BERRIES))
        );
    }

    @Test
    void testMultipleInvalidInputsFail() {
        assertThrows(Exception.class, () ->
                new Pigeon(null, null, false, -1, null, true, "", null)
        );
    }

    // =====================================================
    // INHERITANCE TEST (Point 6)
    // =====================================================

    @Test
    void testBirdReferenceAccessesInheritedGetters() {
        Bird b = icePigeon();

        assertEquals("Ice Pigeon", b.getSpecies());
        assertEquals("Short", b.getBeakType());
        assertFalse(b.isExtinct());
        assertFalse(b.getMigrates());
        assertEquals(2, b.getNumberOfWings());
    }
}