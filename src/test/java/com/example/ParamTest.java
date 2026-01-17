package com.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class ParamTest {

    Feline feline = new Feline();

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 3, 5, 10})
    void testGetKittensWithParameter(int kittensCount) {
        assertEquals(kittensCount, feline.getKittens(kittensCount));
    }
}
