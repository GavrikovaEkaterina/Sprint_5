package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

@ExtendWith(MockitoExtension.class)
public class LionTest {

    @Mock
    private Predator predator;

    @Test
    void maleLionShouldHaveMane() throws Exception {
        Lion lion = new Lion(predator, "Самец");

        Assertions.assertTrue(lion.doesHaveMane());
    }

    @Test
    void lionShouldReturnKittensCount() throws Exception {
        Mockito.when(predator.getKittens()).thenReturn(2);

        Lion lion = new Lion(predator, "Самец");

        Assertions.assertEquals(2, lion.getKittens());
    }

    @Test
    void lionShouldReturnFood() throws Exception {
        Mockito.when(predator.eatMeat()).thenReturn(List.of("Животные", "Птицы", "Рыба"));

        Lion lion = new Lion(predator, "Самец");

        Assertions.assertEquals(List.of("Животные", "Птицы", "Рыба"), lion.getFood());
    }

    @Test
    void femaleLionShouldNotHaveMane() throws Exception {
        Lion lion = new Lion(predator, "Самка");

        Assertions.assertFalse(lion.doesHaveMane());
    }

    @Test
    void invalidSexShouldThrowException() {
        Assertions.assertThrows(Exception.class, () -> new Lion(predator, "Кот"));
    }
}
