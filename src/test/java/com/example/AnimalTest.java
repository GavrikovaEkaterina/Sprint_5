package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class AnimalTest {

    @Test
    void getFamilyShouldReturnCorrectFamily() {
        Assertions.assertEquals(
                "Существует несколько семейств: заячьи, беличьи, мышиные, кошачьи, псовые, медвежьи, куньи",
                new Animal().getFamily()
        );
    }

    @Test
    void getFoodShouldReturnHerbivoreFood() throws Exception {
        Assertions.assertEquals(
                List.of("Трава", "Различные растения"),
                new Animal().getFood("Травоядное")
        );
    }
}
