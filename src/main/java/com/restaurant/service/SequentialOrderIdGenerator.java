package com.restaurant.service;

/** Produces ORD-1, ORD-2, ORD-3 ... */
public class SequentialOrderIdGenerator implements OrderIdGenerator {

    private int counter = 0;

    @Override
    public String nextId() {
        counter++;
        return "ORD-" + counter;
    }
}
