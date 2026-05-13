package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class FelineTest {

    private final Feline feline = new Feline();

    @Test
    void eatMeatShouldReturnPredatorFood() throws Exception {
        Assertions.assertEquals(List.of("Животные", "Птицы", "Рыба"), feline.eatMeat());
    }

    @Test
    void getFoodShouldReturnPredatorFood() throws Exception {
        Assertions.assertEquals(List.of("Животные", "Птицы", "Рыба"), feline.getFood("Хищник"));
    }

    @Test
    void getFoodShouldThrowExceptionForUnknownKind() {
        Assertions.assertThrows(Exception.class, () -> feline.getFood("Котик"));
    }

    @Test
    void getFamilyShouldReturnCatsFamily() {
        Assertions.assertEquals("Кошачьи", feline.getFamily());
    }

    @Test
    void getKittensWithoutParameterShouldReturnOne() {
        Assertions.assertEquals(1, feline.getKittens());
    }

    @Test
    void getKittensWithParameterShouldReturnSameValue() {
        Assertions.assertEquals(5, feline.getKittens(5));
    }
}
