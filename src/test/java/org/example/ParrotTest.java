package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class ParrotTest {

    private Parrot parrot() {
        return new Parrot(
                "African Grey",     // name
                "Parrot",           // species
                false,
                2,
                List.of(FoodType.FRUIT, FoodType.NUTS),
                100,
                "Hello!"
        );
    }

    @Test
    void testValidCreation() {
        assertNotNull(parrot());
    }

    @Test
    void testInheritedFields() {

        Parrot p = parrot();

        assertEquals("African Grey", p.getName());
        assertEquals("Parrot", p.getSpecies());
        assertFalse(p.isExtinct());
        assertEquals(2, p.getNumberOfWings());
    }

    @Test
    void testParrotSpecificFields() {

        Parrot p = parrot();

        assertEquals(100, p.getVocabularySize());
        assertEquals("Hello!", p.getFavoriteSaying());
    }

    @Test
    void testNegativeVocabularyFails() {

        assertThrows(IllegalArgumentException.class, () ->
                new Parrot(
                        "African Grey",
                        "Parrot",
                        false,
                        2,
                        List.of(FoodType.FRUIT, FoodType.NUTS),
                        -1,
                        "Hi"
                )
        );
    }

    @Test
    void testNullSayingFails() {

        assertThrows(IllegalArgumentException.class, () ->
                new Parrot(
                        "African Grey",
                        "Parrot",
                        false,
                        2,
                        List.of(FoodType.FRUIT, FoodType.NUTS),
                        10,
                        null
                )
        );
    }
}