package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class WaterfowlTest {

    private Waterfowl duck() {
        return new Waterfowl(
                "Mallard Duck",        // name
                "Duck",                // species
                false,
                2,
                List.of(FoodType.SEEDS, FoodType.AQUATIC_INVERTEBRATES),
                "Freshwater Lake",
                10
        );
    }

    @Test
    void testValidCreation() {
        assertNotNull(duck());
    }

    @Test
    void testWaterBodyField() {
        assertEquals("Freshwater Lake", duck().getWaterBody());
    }

    @Test
    void testInheritedFields() {
        Waterfowl d = duck();

        assertEquals("Mallard Duck", d.getName());
        assertEquals("Duck", d.getSpecies());
        assertEquals(2, d.getNumberOfWings());
        assertFalse(d.isExtinct());
    }

    @Test
    void testNullWaterBodyFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Waterfowl(
                        "Duck",
                        "Duck",
                        false,
                        2,
                        List.of(FoodType.SEEDS, FoodType.FISH),
                        null,
                        10
                )
        );
    }

    @Test
    void testValidDiveDepth() {
        assertEquals(10, duck().getDiveDepth());
    }

    @Test
    void testNegativeDiveDepthFails() {
        assertThrows(IllegalArgumentException.class, () ->
                new Waterfowl(
                        "Mallard Duck",
                        "Duck",
                        false,
                        2,
                        List.of(FoodType.SEEDS, FoodType.AQUATIC_INVERTEBRATES),
                        "Freshwater Lake",
                        -1
                )
        );
    }
}