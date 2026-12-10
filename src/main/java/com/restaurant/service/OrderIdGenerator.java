package com.restaurant.service;

/**
 * Creates ids for new orders. It is an interface so tests can
 * get predictable ids instead of random ones.
 */
public interface OrderIdGenerator {

    String nextId();
}
