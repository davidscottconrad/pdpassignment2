package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class OwlTest {

    private Owl snowyOwl() {
        return new Owl(
                "Hedwig",
                "Snowy Owl",
                false,
                2,
                List.of(FoodType.SMALL_MAMMALS, FoodType.INSECTS)
        );
    }

    private Owl barnOwl() {
        return new Owl(
                "Barnaby",
                "Barn Owl",
                false,
                2,
                List.of(FoodType.SMALL_MAMMALS, FoodType.FISH)
        );
    }

    private Owl greatHornedOwl() {
        return new Owl(
                "Archimedes",
                "Great Horned Owl",
                false,
                2,
                List.of(FoodType.SMALL_MAMMALS, FoodType.OTHER_BIRDS, FoodType.FISH)
        );
    }

    // =====================================================
    // CONSTRUCTOR — VALID CREATION
    // =====================================================

    @Test
    void testMultipleValidOwlsCreation() {
        assertNotNull(snowyOwl());
        assertNotNull(barnOwl());
        assertNotNull(greatHornedOwl());
    }

    // =====================================================
    // GETTER VALUE VERIFICATION (Point 2)
    // =====================================================

    @Test
    void testGetName() {
        assertEquals("Hedwig", snowyOwl().getName());
        assertEquals("Barnaby", barnOwl().getName());
        assertEquals("Archimedes", greatHornedOwl().getName());
    }

    @Test
    void testGetSpecies() {
        assertEquals("Snowy Owl", snowyOwl().getSpecies());
        assertEquals("Barn Owl", barnOwl().getSpecies());
        assertEquals("Great Horned Owl", greatHornedOwl().getSpecies());
    }

    @Test
    void testGetNumberOfWings() {
        assertEquals(2, snowyOwl().getNumberOfWings());
        assertEquals(2, barnOwl().getNumberOfWings());
        assertEquals(2, greatHornedOwl().getNumberOfWings());
    }

    @Test
    void testIsExtinct() {
        assertFalse(snowyOwl().isExtinct());
        assertFalse(barnOwl().isExtinct());
        assertFalse(greatHornedOwl().isExtinct());
    }

    @Test
    void testGetBeakType() {
        assertEquals("Hooked", snowyOwl().getBeakType());
        assertEquals("Hooked", barnOwl().getBeakType());
        assertEquals("Hooked", greatHornedOwl().getBeakType());
    }

    @Test
    void testGetMigrates() {
        assertFalse(snowyOwl().getMigrates());
        assertFalse(barnOwl().getMigrates());
        assertFalse(greatHornedOwl().getMigrates());
    }

    @Test
    void testGetFavoriteFoodContents() {
        assertTrue(snowyOwl().getFavoriteFood().contains(FoodType.INSECTS));
        assertTrue(barnOwl().getFavoriteFood().contains(FoodType.FISH));
        assertTrue(greatHornedOwl().getFavoriteFood().contains(FoodType.OTHER_BIRDS));
    }

    // =====================================================
    // FOOD LIST BOUNDARY TESTS (Point 3)
    // =====================================================

    @Test
    void testFoodListExactlyTwo() {
        Owl o = new Owl("Hedwig", "Snowy Owl", false, 2,
                List.of(FoodType.FISH, FoodType.INSECTS));
        assertEquals(2, o.getFavoriteFood().size());
    }

    @Test
    void testFoodListExactlyThree() {
        Owl o = new Owl("Hedwig", "Snowy Owl", false, 2,
                List.of(FoodType.FISH, FoodType.INSECTS, FoodType.EGGS));
        assertEquals(3, o.getFavoriteFood().size());
    }

    @Test
    void testFoodListExactlyFour() {
        Owl o = new Owl("Hedwig", "Snowy Owl", false, 2,
                List.of(FoodType.FISH, FoodType.INSECTS, FoodType.EGGS, FoodType.SMALL_MAMMALS));
        assertEquals(4, o.getFavoriteFood().size());
    }

    @Test
    void testFoodListTooSmallFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Owl("Hedwig", "Snowy Owl", false, 2,
                        List.of(FoodType.FISH))
        );
    }

    @Test
    void testFoodListTooLargeFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Owl("Hedwig", "Snowy Owl", false, 2,
                        List.of(FoodType.FISH, FoodType.INSECTS, FoodType.OTHER_BIRDS,
                                FoodType.SMALL_MAMMALS, FoodType.EGGS))
        );
    }

    // =====================================================
    // CONSTRUCTOR FAILURE TESTS (Point 4 & 5)
    // =====================================================

    @Test
    void testNullNameFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Owl(null, "Snowy Owl", false, 2,
                        List.of(FoodType.FISH, FoodType.INSECTS))
        );
    }

    @Test
    void testEmptyNameFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Owl("", "Snowy Owl", false, 2,
                        List.of(FoodType.FISH, FoodType.INSECTS))
        );
    }

    @Test
    void testNullSpeciesFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Owl("Hedwig", null, false, 2,
                        List.of(FoodType.FISH, FoodType.INSECTS))
        );
    }

    @Test
    void testEmptySpeciesFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Owl("Hedwig", "", false, 2,
                        List.of(FoodType.FISH, FoodType.INSECTS))
        );
    }

    @Test
    void testNullFoodListFails() {
        assertThrows(NullPointerException.class, () ->
                new Owl("Hedwig", "Snowy Owl", false, 2, null)
        );
    }

    @Test
    void testNegativeWingsFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Owl("Hedwig", "Snowy Owl", false, -2,
                        List.of(FoodType.FISH, FoodType.INSECTS))
        );
    }

    @Test
    void testMultipleInvalidInputsFail() {
        assertThrows(Exception.class, () ->
                new Owl(null, null, false, -1, null)
        );
    }

    // =====================================================
    // INHERITANCE TEST (Point 6)
    // =====================================================

    @Test
    void testBirdReferenceAccessesInheritedGetters() {
        Bird b1 = snowyOwl();
        Bird b2 = barnOwl();

        assertEquals("Snowy Owl", b1.getSpecies());
        assertEquals("Barn Owl", b2.getSpecies());
        assertEquals("Hooked", b1.getBeakType());
        assertFalse(b1.isExtinct());
        assertFalse(b1.getMigrates());
        assertEquals(2, b1.getNumberOfWings());
    }
}