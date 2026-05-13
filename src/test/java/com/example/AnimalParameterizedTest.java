package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

public class AnimalParameterizedTest {

    private final Animal animal = new Animal();

    @ParameterizedTest
    @CsvSource({
            "Травоядное, 'Трава;Различные растения'",
            "Хищник, 'Животные;Птицы;Рыба'"
    })
    void getFoodShouldReturnCorrectFood(String animalKind, String expected) throws Exception {
        List<String> result = animal.getFood(animalKind);
        Assertions.assertEquals(List.of(expected.split(";")), result);
    }

    @ParameterizedTest
    @CsvSource({
            "Кот"
    })
    void getFoodShouldThrowExceptionForInvalidKind(String animalKind) {
        Assertions.assertThrows(Exception.class, () -> animal.getFood(animalKind));
    }
}
