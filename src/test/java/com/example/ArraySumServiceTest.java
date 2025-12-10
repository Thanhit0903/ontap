package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArraySumServiceTest {
    private ArraySumService service = new ArraySumService();
    @BeforeEach
    public void setUp() {
        service = new ArraySumService();
    }
    @Test
    void TestSumArray_ValidArray() {
        int[] arr = {1, 2, 3, 4, 5};
        int expected = 15;
        int result = service.sumArray(arr);
        assertEquals(expected, result);
    }
    @Test
    void TestSumArray_NullArray() {
        assertThrows(IllegalArgumentException.class, () -> service.sumArray(null));
    }
    @Test
    void TestSumArray_NegativeElements() {
        assertThrows(IllegalArgumentException.class, () -> service.sumArray(new int[]{-1, 2, -3}));
    }
    @Test
    void TestSumArray_ElementsGreaterThan1000() {
        assertThrows(IllegalArgumentException.class, () -> service.sumArray(new int[]{1500, 2000}));
    }
    @Test
    void TestSumArray_EmptyArray() {
        int[] arr = {};
        int expected = 0;
        int result = service.sumArray(arr);
        assertEquals(expected, result);
    }
}