package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mockito;


public class LionParameterizedTest {

    @ParameterizedTest
    @CsvSource({
            "Самец,true",
            "Самка,false"
    })
    void lionShouldHaveCorrectManeBySex(String sex, boolean expected) throws Exception { // Убраны стабы
        Predator predator = Mockito.mock(Predator.class);

        Lion lion = new Lion(predator, sex);

        Assertions.assertEquals(expected, lion.doesHaveMane());
    }
}
