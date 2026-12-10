package com.restaurant.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SequentialOrderIdGeneratorTest {

    @Test
    void nextId_calledTwice_returnsIncreasingIds() {
        SequentialOrderIdGenerator generator = new SequentialOrderIdGenerator();
        assertEquals("ORD-1", generator.nextId());
        assertEquals("ORD-2", generator.nextId());
    }
}
