package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mockito;

import java.util.List;

public class LionParameterizedTest {

    @ParameterizedTest
    @CsvSource({
            "Самец,true",
            "Самка,false"
    })
    void lionShouldHaveCorrectManeBySex(String sex, boolean expected) throws Exception {
        Predator predator = Mockito.mock(Predator.class);
        Mockito.when(predator.getKittens()).thenReturn(2);
        Mockito.when(predator.eatMeat()).thenReturn(List.of("Животные", "Птицы", "Рыба"));

        Lion lion = new Lion(predator, sex);

        Assertions.assertEquals(expected, lion.doesHaveMane());
    }
}
