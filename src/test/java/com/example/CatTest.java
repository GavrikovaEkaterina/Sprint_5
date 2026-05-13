package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class CatTest {

    @Test
    void getSoundShouldReturnMeow() {
        Cat cat = new Cat(new Feline());
        Assertions.assertEquals("Мяу", cat.getSound());
    }

    @Test
    void getFoodShouldReturnPredatorFood() throws Exception {
        Cat cat = new Cat(new Feline());
        Assertions.assertEquals(List.of("Животные", "Птицы", "Рыба"), cat.getFood());
    }
}
