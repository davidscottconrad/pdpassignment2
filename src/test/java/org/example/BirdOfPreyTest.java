package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class BirdOfPreyTest {

    private BirdOfPrey baldEagle() {
        return new BirdOfPrey(
                "Eddie",
                "Bald Eagle",
                false,
                2,
                List.of(FoodType.FISH, FoodType.SMALL_MAMMALS),
                2.2
        );
    }

    private BirdOfPrey redTailedHawk() {
        return new BirdOfPrey(
                "Rex",
                "Red-Tailed Hawk",
                false,
                2,
                List.of(FoodType.SMALL_MAMMALS, FoodType.INSECTS, FoodType.OTHER_BIRDS),
                4
        );
    }

    private BirdOfPrey osprey() {
        return new BirdOfPrey(
                "Oscar",
                "Osprey",
                false,
                2,
                List.of(FoodType.FISH, FoodType.SMALL_MAMMALS,
                        FoodType.OTHER_BIRDS, FoodType.AQUATIC_INVERTEBRATES),
                5
        );
    }

    // =====================================================
    // CONSTRUCTOR — VALID CREATION
    // =====================================================

    @Test
    void testMultipleValidBirdsOfPreyCreation() {
        assertNotNull(baldEagle());
        assertNotNull(redTailedHawk());
        assertNotNull(osprey());
    }

    // =====================================================
    // GETTER VALUE VERIFICATION (Point 2)
    // =====================================================

    @Test
    void testGetName() {
        assertEquals("Eddie", baldEagle().getName());
        assertEquals("Rex", redTailedHawk().getName());
        assertEquals("Oscar", osprey().getName());
    }

    @Test
    void testGetSpecies() {
        assertEquals("Bald Eagle", baldEagle().getSpecies());
        assertEquals("Red-Tailed Hawk", redTailedHawk().getSpecies());
        assertEquals("Osprey", osprey().getSpecies());
    }

    @Test
    void testGetNumberOfWings() {
        assertEquals(2, baldEagle().getNumberOfWings());
        assertEquals(2, redTailedHawk().getNumberOfWings());
        assertEquals(2, osprey().getNumberOfWings());
    }

    @Test
    void testIsExtinct() {
        assertFalse(baldEagle().isExtinct());
        assertFalse(redTailedHawk().isExtinct());
        assertFalse(osprey().isExtinct());
    }

    @Test
    void testGetBeakType() {
        assertEquals("Hooked", baldEagle().getBeakType());
        assertEquals("Hooked", redTailedHawk().getBeakType());
        assertEquals("Hooked", osprey().getBeakType());
    }

    @Test
    void testGetMigrates() {
        assertFalse(baldEagle().getMigrates());
        assertFalse(redTailedHawk().getMigrates());
        assertFalse(osprey().getMigrates());
    }

    @Test
    void testGetFavoriteFoodContents() {
        assertTrue(baldEagle().getFavoriteFood().contains(FoodType.FISH));
        assertTrue(redTailedHawk().getFavoriteFood().contains(FoodType.INSECTS));
        assertTrue(osprey().getFavoriteFood().contains(FoodType.AQUATIC_INVERTEBRATES));
    }

    // =====================================================
    // FOOD LIST BOUNDARY TESTS (Point 3)
    // =====================================================

    @Test
    void testFoodListExactlyTwo() {
        BirdOfPrey b = new BirdOfPrey("Eddie", "Bald Eagle", false, 2,
                List.of(FoodType.FISH, FoodType.SMALL_MAMMALS),1.2);
        assertEquals(2, b.getFavoriteFood().size());
    }

    @Test
    void testFoodListExactlyThree() {
        BirdOfPrey b = new BirdOfPrey("Eddie", "Bald Eagle", false, 2,
                List.of(FoodType.FISH, FoodType.SMALL_MAMMALS, FoodType.OTHER_BIRDS),1.2);
        assertEquals(3, b.getFavoriteFood().size());
    }

    @Test
    void testFoodListExactlyFour() {
        BirdOfPrey b = new BirdOfPrey("Eddie", "Bald Eagle", false, 2,
                List.of(FoodType.FISH, FoodType.SMALL_MAMMALS,
                        FoodType.OTHER_BIRDS, FoodType.INSECTS),1.4);
        assertEquals(4, b.getFavoriteFood().size());
    }

    @Test
    void testFoodListTooSmallFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new BirdOfPrey("Eddie", "Bald Eagle", false, 2,
                        List.of(FoodType.FISH),1.5)
        );
    }

    @Test
    void testFoodListTooLargeFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new BirdOfPrey("Eddie", "Bald Eagle", false, 2,
                        List.of(FoodType.FISH, FoodType.SMALL_MAMMALS, FoodType.OTHER_BIRDS,
                                FoodType.INSECTS, FoodType.EGGS),1.7)
        );
    }

    // =====================================================
    // CONSTRUCTOR FAILURE TESTS (Point 4 & 5)
    // =====================================================

    @Test
    void testNullNameFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new BirdOfPrey(null, "Bald Eagle", false, 2,
                        List.of(FoodType.FISH, FoodType.SMALL_MAMMALS),7)
        );
    }

    @Test
    void testEmptyNameFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new BirdOfPrey("", "Bald Eagle", false, 2,
                        List.of(FoodType.FISH, FoodType.SMALL_MAMMALS),8)
        );
    }

    @Test
    void testNullSpeciesFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new BirdOfPrey("Eddie", null, false, 2,
                        List.of(FoodType.FISH, FoodType.SMALL_MAMMALS),3.5)
        );
    }

    @Test
    void testEmptySpeciesFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new BirdOfPrey("Eddie", "", false, 2,
                        List.of(FoodType.FISH, FoodType.SMALL_MAMMALS),2.5)
        );
    }

    @Test
    void testNullFoodListFails() {
        assertThrows(NullPointerException.class, () ->
                new BirdOfPrey("Eddie", "Bald Eagle", false, 2, null,2)
        );
    }

    @Test
    void testNegativeWingsFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new BirdOfPrey("Eddie", "Bald Eagle", false, -1,
                        List.of(FoodType.FISH, FoodType.SMALL_MAMMALS),2)
        );
    }

    @Test
    void testTalonFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new BirdOfPrey("Eddie", "Bald Eagle", false, -1,
                        List.of(FoodType.FISH, FoodType.SMALL_MAMMALS),-2)
        );
        assertThrows(IllegalArgumentException.class, () ->
                new BirdOfPrey("Eddie", "Bald Eagle", false, -1,
                        List.of(FoodType.FISH, FoodType.SMALL_MAMMALS),0)

        );
        assertThrows(IllegalArgumentException.class, () ->
                new BirdOfPrey("Eddie", "Bald Eagle", false, -1,
                        List.of(FoodType.FISH, FoodType.SMALL_MAMMALS),41)

        );

    }

    @Test
    void testMultipleInvalidInputsFail() {
        assertThrows(Exception.class, () ->
                new BirdOfPrey(null, null, false, -1, null,-1)
        );
    }

    // =====================================================
    // INHERITANCE TEST (Point 6)
    // =====================================================

    @Test
    void testBirdReferenceAccessesInheritedGetters() {
        Bird b = baldEagle();

        assertEquals("Bald Eagle", b.getSpecies());
        assertEquals("Hooked", b.getBeakType());
        assertFalse(b.isExtinct());
        assertFalse(b.getMigrates());
        assertEquals(2, b.getNumberOfWings());
    }
}