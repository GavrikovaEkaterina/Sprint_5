package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.params.provider.Arguments.arguments;

public class AnimalParameterizedTest {

    private final Animal animal = new Animal();

    static Stream<org.junit.jupiter.params.provider.Arguments> foodData() {
        return Stream.of(
                arguments("Травоядное", List.of("Трава", "Различные растения")),
                arguments("Хищник", List.of("Животные", "Птицы", "Рыба"))
        );
    }

    @ParameterizedTest
    @MethodSource("foodData")
    void getFoodShouldReturnCorrectFood(String animalKind, List<String> expected) throws Exception {
        List<String> result = animal.getFood(animalKind);
        Assertions.assertEquals(expected, result);
    }

    @ParameterizedTest
    @MethodSource("invalidKinds")
    void getFoodShouldThrowExceptionForInvalidKind(String animalKind) {
        Assertions.assertThrows(Exception.class, () -> animal.getFood(animalKind));
    }

    static Stream<String> invalidKinds() {
        return Stream.of("Кот");
    }
}
