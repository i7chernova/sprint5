package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

@ExtendWith(MockitoExtension.class)
class LionTest {

    @Mock
    Feline feline;

    @Test
    void testLionMaleHasMane() throws Exception {
        Lion lion = new Lion("Самец", feline);
        assertTrue(lion.doesHaveMane());
    }

    @Test
    void testLionFemaleHasNoMane() throws Exception {
        Lion lion = new Lion("Самка", feline);
        assertFalse(lion.doesHaveMane());
    }

        @Test
    void testLionInvalidSexThrowsException() {
        Executable executable = () -> new Lion("Пол", feline);
        assertThrows(Exception.class, executable);
    }

    @Test
    void testGetKittens() throws Exception {
        when(feline.getKittens()).thenReturn(1);
        Lion lion = new Lion("Самец", feline);
        int kittens = lion.getKittens();
        assertEquals(1, kittens);
        verify(feline, times(1)).getKittens();
    }

    @Test
    void testGetFood() throws Exception {
        List<String> food = List.of("Животные", "Птицы", "Рыба");
        Feline feline1 = new Feline();
        Lion lion = new Lion("Самка", feline1);
        List<String> actualFood = lion.getFood();
        assertEquals(food, actualFood);
    }
}