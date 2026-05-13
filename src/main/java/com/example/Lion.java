package com.example;

import java.util.List;

public class Lion {

    private final Predator predator; // поле, в котором объект Lion хранит ссылку на зависимость Feline
    boolean hasMane;

    public Lion(Predator predator, String sex) throws Exception { // объект передан в конструктор
        this.predator = predator;

        if ("Самец".equals(sex)) {
            hasMane = true;
        } else if ("Самка".equals(sex)) {
            hasMane = false;
        } else {
            throw new Exception("Используйте допустимые значения пола животного - самей или самка");
        }
    }

    public int getKittens() throws Exception{
        return predator.getKittens();
    }

    public boolean doesHaveMane() {
        return hasMane;
    }

    public List<String> getFood() throws Exception {
        return predator.eatMeat();
    }
}
